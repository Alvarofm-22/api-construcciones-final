package com.api.reclamos.service;

import com.api.reclamos.DTO.*;
import com.api.reclamos.Enum.TipoCotizacion;
import com.api.reclamos.Enum.TipoEstado;
import com.api.reclamos.models.*;
import com.api.reclamos.repository.CotizacionRepository;
import com.api.reclamos.repository.TarifaProductoDistritoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
@Transactional
public class CotizacionService {

    private final CotizacionRepository cotizacionRepository;
    private final DistritoService distritoService;
    private final ProductoService productoService;
    private final UnidadMedidaService unidadMedidaService;
    private final EstadoService estadoService;
    private final LogCotizacionService logService;
    private final TarifaProductoDistritoRepository tarifaRepo;

    // =========================
    // CREAR COTIZACIÓN
    // =========================
    public CotizacionResponseDTO crearCotizacion(CotizacionCreateDTO dto){

        // =========================
        // VALIDACIONES
        // =========================
        if (dto.getTipoCotizacion() == null) {
            throw new IllegalArgumentException("El tipo de cotización es obligatorio");
        }

        if (dto.getTipoCotizacion() == TipoCotizacion.SUMINISTRO) {
            if (dto.getItems() == null || dto.getItems().isEmpty()) {
                throw new IllegalArgumentException("Debe agregar al menos un producto");
            }
        }

        if (dto.getTipoCotizacion().name().equals("INSTALACION")) {
            dto.setItems(List.of());
        }

        // =========================
        // CREACIÓN
        // =========================
        Cotizacion cotizacion = new Cotizacion();
        cotizacion.setNumeroCotizacion(generarNumeroCotizacion());
        cotizacion.setTipoDocumento(dto.getTipoDocumento());
        cotizacion.setTipoCotizacion(dto.getTipoCotizacion());
        cotizacion.setRucDni(dto.getRucDni());
        cotizacion.setEmail(dto.getEmail());
        cotizacion.setNombreProyecto(dto.getNombreProyecto());
        cotizacion.setDireccion(dto.getDireccion());

        Distrito distrito = distritoService.obtenerDistrito(dto.getDistritoId());
        cotizacion.setDistrito(distrito);

        // =========================
        // ESTADO INICIAL
        // =========================
        cotizacion.setEstado(
                estadoService.obtenerEstadoInicial(TipoEstado.COTIZACION)
        );

        // =========================
        // DETALLES + PRECIOS
        // =========================
        List<DetalleCotizacion> detalles = new ArrayList<>();

        if (dto.getItems() != null && !dto.getItems().isEmpty()) {
            for (CotizacionItemCreateDTO item : dto.getItems()) {

                Producto producto = productoService.obtenerProductoActivo(item.getProductoId());

                // BUSCAR TARIFA POR DISTRITO
                TarifaProductoDistrito tarifa = tarifaRepo
                        .findByProductoIdAndDistritoIdAndActivoTrue(
                                producto.getId(),
                                distrito.getId()
                        )
                        .orElseThrow(() -> new RuntimeException(
                                "No existe precio para el producto '" +
                                        producto.getNombre() + "' en el distrito seleccionado"
                        ));

                BigDecimal precio = tarifa.getPrecioUnitario();
                BigDecimal subtotal = precio.multiply(BigDecimal.valueOf(item.getCantidad()));

                DetalleCotizacion detalle = new DetalleCotizacion();
                detalle.setCotizacion(cotizacion);
                detalle.setProducto(producto);
                detalle.setCantidad(item.getCantidad());
                detalle.setUnidadMedida(
                        unidadMedidaService.obtenerPorNombre(item.getUnidad())
                );

                // CLAVE PROFESIONAL
                detalle.setPrecioUnitario(precio);
                detalle.setSubtotal(subtotal);

                detalle.setResumenPedidoTexto(
                        producto.getNombre() + " - " +
                                item.getCantidad() + " " +
                                item.getUnidad()
                );

                detalles.add(detalle);
            }
        }

        cotizacion.setItems(detalles);

        // =========================
        // GUARDAR
        // =========================
        Cotizacion guardada = cotizacionRepository.save(cotizacion);

        // =========================
        // LOG
        // =========================
        logService.registrarCreacion(guardada);

        // =========================
        // RESPONSE
        // =========================
        return mapToResponse(guardada);
    }

    // =========================
    // LISTAR
    // =========================
    @Transactional(readOnly = true)
    public List<CotizacionResponseDTO> listarCotizaciones() {
        return cotizacionRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =========================
    // ACTUALIZAR ESTADO
    // =========================
    public void actualizarEstadoCotizacion(Long id, Long nuevoEstadoId, Usuario usuario) {

        Cotizacion cotizacion = cotizacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cotización no encontrada"));

        Estado estadoActual = cotizacion.getEstado();
        Estado estadoNuevo = estadoService.obtenerPorId(nuevoEstadoId);

        if (estadoNuevo.getTipo() != TipoEstado.COTIZACION) {
            throw new IllegalStateException("Estado inválido para cotización");
        }

        if (!esTransicionValida(estadoActual, estadoNuevo)) {
            throw new IllegalStateException(
                    "No se permite cambiar de estado de '" +
                            estadoActual.getNombre() + "' a '" +
                            estadoNuevo.getNombre() + "'"
            );
        }

        cotizacion.setEstado(estadoNuevo);
        cotizacionRepository.save(cotizacion);

        logService.registrarCambioEstado(
                cotizacion,
                usuario,
                estadoActual,
                estadoNuevo,
                "Cambio de estado manual"
        );
    }

    // =========================
    // MAPPER (MEJORADO)
    // =========================
    private CotizacionResponseDTO mapToResponse(Cotizacion cotizacion) {

        List<CotizacionItemResponseDTO> items = cotizacion.getItems().stream()
                .map(det -> new CotizacionItemResponseDTO(
                        det.getProducto().getId(),
                        det.getProducto().getNombre(),
                        det.getCantidad(),
                        det.getUnidadMedida().getNombre(),
                        det.getPrecioUnitario(),
                        det.getSubtotal()
                ))
                .toList();

        // CALCULAR TOTALES
        BigDecimal subtotal = cotizacion.getItems().stream()
                .map(DetalleCotizacion::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal igv = subtotal.multiply(new BigDecimal("0.18"));
        BigDecimal total = subtotal.add(igv);

        return new CotizacionResponseDTO(
                cotizacion.getId(),
                cotizacion.getNumeroCotizacion(),
                cotizacion.getTipoCotizacion().name(),
                cotizacion.getTipoDocumento(),
                cotizacion.getRucDni(),
                cotizacion.getEmail(),
                cotizacion.getNombreProyecto(),
                cotizacion.getDireccion(),
                cotizacion.getDistrito().getId(),
                cotizacion.getDistrito().getNombre(),
                cotizacion.getEstado().getNombre(),
                subtotal,
                igv,
                total,
                items
        );
    }

    // =========================
    // VALIDADOR DE ESTADOS
    // =========================
    private boolean esTransicionValida(Estado actual, Estado nuevo) {

        switch (actual.getNombre()) {

            case "PENDIENTE":
                return List.of("EN_PROCESO", "RECHAZADA")
                        .contains(nuevo.getNombre());

            case "EN_PROCESO":
                return List.of("ENVIADA", "RECHAZADA")
                        .contains(nuevo.getNombre());

            case "ENVIADA":
                return List.of("APROBADA", "RECHAZADA")
                        .contains(nuevo.getNombre());

            case "APROBADA":
                return List.of("CERRADA")
                        .contains(nuevo.getNombre());

            default:
                return false;
        }
    }

    @Transactional(readOnly = true)
    public CotizacionResponseDTO obtenerPorId(Long id) {
        Cotizacion cotizacion = cotizacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cotización no encontrada"));

        return mapToResponse(cotizacion);
    }

    @Transactional(readOnly = true)
    public CotizacionResponseDTO obtenerPorNumero(String numero) {
        Cotizacion cotizacion = cotizacionRepository
                .findByNumeroCotizacionIgnoreCase(numero)
                .orElseThrow(() -> new RuntimeException("Cotización no encontrada"));

        return mapToResponse(cotizacion);
    }

    private String generarNumeroCotizacion() {
        String fecha = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        String sede = "LIM";

        String codigo = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 8)
                .toUpperCase();

        return String.format("COT-%s-%s-%s", fecha, sede, codigo);
    }
}