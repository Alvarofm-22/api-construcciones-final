package com.api.reclamos.service;

import com.api.reclamos.DTO.ReclamoRequestDTO;
import com.api.reclamos.DTO.ReclamoResponseDTO;
import com.api.reclamos.Enum.TipoEstado;
import com.api.reclamos.models.Estado;
import com.api.reclamos.models.LibroReclamaciones;
import com.api.reclamos.models.Usuario;
import com.api.reclamos.repository.EstadoRepository;
import com.api.reclamos.repository.LibroReclamacionesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
@Transactional
public class ReclamoService {

    private final LibroReclamacionesRepository reclamacionesRepository;
    private final EstadoRepository estadoRepository;
    private final NotificacionService notificacionService;
    private final LogReclamoService logReclamoService;

    public ReclamoResponseDTO registrar(ReclamoRequestDTO dto) {

        LibroReclamaciones r = new LibroReclamaciones();

        r.setNombre(dto.getNombre());
        r.setTipoDocumento(dto.getTipoDocumento());
        r.setDocumento(dto.getDocumento());
        r.setDomicilio(dto.getDomicilio());
        r.setTelefono(dto.getTelefono());
        r.setEmail(dto.getEmail());
        r.setRepresentante(dto.getRepresentante());

        r.setBienContratado(dto.getBienContratado());
        r.setTipoMoneda(dto.getTipoMoneda());
        r.setMontoReclamado(dto.getMontoReclamado());
        r.setDescripcionBien(dto.getDescripcionBien());

        r.setTipo(dto.getTipo());
        r.setDetalle(dto.getDetalle());
        r.setPedido(dto.getPedido());

        Estado estadoInicial = estadoRepository
                .findByNombreAndTipo("PENDIENTE", TipoEstado.RECLAMO)
                .orElseThrow(() -> new RuntimeException("Estado inicial no configurado"));

        r.setEstado(estadoInicial);
        r.setFechaRegistro(LocalDateTime.now());
        r.setNumeroReclamo(generarNumeroReclamo());

        LibroReclamaciones guardado = reclamacionesRepository.save(r);

        logReclamoService.registrarCreacion(guardado);
        notificacionService.enviarConstancia(guardado);

        return mapToResponse(guardado);
    }

    public void actualizarEstadoReclamo(Long id, Long nuevoEstadoId, Usuario usuario) {

        LibroReclamaciones reclamo = reclamacionesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamo no encontrado"));

        Estado estadoActual = reclamo.getEstado();
        Estado estadoNuevo = estadoRepository.findById(nuevoEstadoId)
                .orElseThrow(() -> new RuntimeException("Estado no encontrado"));

        if (estadoNuevo.getTipo() != TipoEstado.RECLAMO) {
            throw new IllegalStateException("Estado inválido para reclamo");
        }

        if (!esTransicionValida(estadoActual, estadoNuevo)) {
            throw new IllegalStateException(
                    "No se permite cambiar de estado de '" +
                            estadoActual.getNombre() + "' a '" +
                            estadoNuevo.getNombre() + "'"
            );
        }

        reclamo.setEstado(estadoNuevo);
        reclamacionesRepository.save(reclamo);

        logReclamoService.registrarCambioEstado(
                reclamo,
                usuario,
                estadoActual,
                estadoNuevo,
                "Cambio de estado manual"
        );
    }

    private boolean esTransicionValida(Estado actual, Estado nuevo) {

        switch (actual.getNombre()) {

            case "PENDIENTE":
                return List.of("EN_PROCESO", "RECHAZADO")
                        .contains(nuevo.getNombre());

            case "EN_PROCESO":
                return List.of("ATENDIDO", "RECHAZADO")
                        .contains(nuevo.getNombre());

            case "ATENDIDO":
                return List.of("CERRADO")
                        .contains(nuevo.getNombre());

            default:
                return false;
        }
    }

    private String generarNumeroReclamo() {
        String fecha = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        String sede = "LIM";

        String codigo = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 8)
                .toUpperCase();

        return String.format("REC-%s-%s-%s", fecha, sede, codigo);
    }

    private ReclamoResponseDTO mapToResponse(LibroReclamaciones r) {
        ReclamoResponseDTO dto = new ReclamoResponseDTO();

        dto.setId(r.getId());
        dto.setNombre(r.getNombre());
        dto.setTipoDocumento(r.getTipoDocumento());
        dto.setDocumento(r.getDocumento());
        dto.setEmail(r.getEmail());
        dto.setDomicilio(r.getDomicilio());
        dto.setTelefono(r.getTelefono());
        dto.setRepresentante(r.getRepresentante());

        dto.setBienContratado(r.getBienContratado() != null ? r.getBienContratado().name() : null);
        dto.setTipoMoneda(r.getTipoMoneda());
        dto.setMontoReclamado(r.getMontoReclamado());
        dto.setDescripcionBien(r.getDescripcionBien());

        dto.setTipo(r.getTipo());
        dto.setDetalle(r.getDetalle());
        dto.setPedido(r.getPedido());

        dto.setEstado(r.getEstado().getNombre());
        dto.setFechaRegistro(r.getFechaRegistro());
        dto.setNumeroReclamo(r.getNumeroReclamo());

        return dto;
    }

    public List<ReclamoResponseDTO> listar() {
        return reclamacionesRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ReclamoResponseDTO obtenerPorId(Long id) {
        LibroReclamaciones reclamo = reclamacionesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamo no encontrado"));

        return mapToResponse(reclamo);
    }
}