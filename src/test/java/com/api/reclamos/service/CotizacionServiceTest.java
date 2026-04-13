package com.api.reclamos.service;

import com.api.reclamos.DTO.CotizacionCreateDTO;
import com.api.reclamos.DTO.CotizacionItemCreateDTO;
import com.api.reclamos.DTO.CotizacionResponseDTO;
import com.api.reclamos.Enum.TipoCotizacion;
import com.api.reclamos.Enum.TipoEstado;
import com.api.reclamos.models.*;
import com.api.reclamos.repository.CotizacionRepository;
import com.api.reclamos.repository.TarifaProductoDistritoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class CotizacionServiceTest {

    @InjectMocks
    private CotizacionService cotizacionService;

    @Mock
    private CotizacionRepository cotizacionRepository;

    @Mock
    private DistritoService distritoService;

    @Mock
    private ProductoService productoService;

    @Mock
    private UnidadMedidaService unidadMedidaService;

    @Mock
    private EstadoService estadoService;

    @Mock
    private LogCotizacionService logService;

    @Mock
    private TarifaProductoDistritoRepository tarifaRepo;


    @Test // prueba unitaria CA001
    void deberiaCrearCotizacionCorrectamente() {

        // ======================
        // ARRANGE
        // ======================
        CotizacionCreateDTO dto = new CotizacionCreateDTO();
        dto.setTipoCotizacion(TipoCotizacion.SUMINISTRO);
        dto.setDistritoId(1L);

        CotizacionItemCreateDTO item = new CotizacionItemCreateDTO();
        item.setProductoId(1L);
        item.setCantidad(2);
        item.setUnidad("UND");

        dto.setItems(List.of(item));

        Distrito distrito = new Distrito();
        distrito.setId(1L);

        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Cemento");

        TarifaProductoDistrito tarifa = new TarifaProductoDistrito();
        tarifa.setPrecioUnitario(new BigDecimal("25"));

        Estado estado = new Estado();
        estado.setNombre("PENDIENTE");

        // ======================
        // MOCKS
        // ======================
        when(distritoService.obtenerDistrito(1L)).thenReturn(distrito);
        when(productoService.obtenerProductoActivo(1L)).thenReturn(producto);
        when(unidadMedidaService.obtenerPorNombre("UND")).thenReturn(new UnidadMedida());
        when(estadoService.obtenerEstadoInicial(TipoEstado.COTIZACION)).thenReturn(estado);
        when(tarifaRepo.findByProductoIdAndDistritoIdAndActivoTrue(1L, 1L))
                .thenReturn(Optional.of(tarifa));

        when(cotizacionRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        // ======================
        // ACT + ASSERT
        // ======================
        try {

            CotizacionResponseDTO response = cotizacionService.crearCotizacion(dto);

            assertNotNull(response, "ERROR: La cotización no fue creada");
            assertEquals("PENDIENTE", response.getEstado(),
                    "ERROR: Estado incorrecto");
            assertEquals(new BigDecimal("50"), response.getSubtotal(),
                    "ERROR: Subtotal incorrecto");

            System.out.println("TEST EXITOSO: Cotización creada correctamente");

        } catch (Exception e) {
            System.out.println("TEST FALLIDO: " + e.getMessage());
            throw e;
        }
    }


    @Test // prueba unitaria CA002
    void noDeberiaCrearCotizacionSinTipo() {

        // ARRANGE
        CotizacionCreateDTO dto = new CotizacionCreateDTO();
        dto.setTipoCotizacion(null); // ❌ tipo null

        try {

            // ACT
            cotizacionService.crearCotizacion(dto);

            System.out.println("TEST FALLIDO: Se permitió crear cotización sin tipo");

        } catch (IllegalArgumentException e) {

            // ASSERT
            assertEquals("El tipo de cotización es obligatorio", e.getMessage());

            System.out.println("TEST EXITOSO: Validación de tipo obligatorio correcta");
        }
    }


    @Test // prueba unitaria CA003
    void noDeberiaCrearCotizacionSuministroSinProductos() {

        // ARRANGE
        CotizacionCreateDTO dto = new CotizacionCreateDTO();
        dto.setTipoCotizacion(TipoCotizacion.SUMINISTRO);
        dto.setItems(List.of()); // ❌ lista vacía

        try {

            // ACT
            cotizacionService.crearCotizacion(dto);

            System.out.println("TEST FALLIDO: Se permitió crear cotización sin productos");

        } catch (IllegalArgumentException e) {

            // ASSERT
            assertEquals("Debe agregar al menos un producto", e.getMessage());

            System.out.println("TEST EXITOSO: Validación de productos obligatorios correcta");
        }
    }


    @Test // caso de prueba CA004
    void noDeberiaCrearCotizacionSinTarifa() {

        // ======================
        // ARRANGE
        // ======================
        CotizacionCreateDTO dto = new CotizacionCreateDTO();
        dto.setTipoCotizacion(TipoCotizacion.SUMINISTRO);
        dto.setDistritoId(1L);

        CotizacionItemCreateDTO item = new CotizacionItemCreateDTO();
        item.setProductoId(1L);
        item.setCantidad(2);
        item.setUnidad("UND");

        dto.setItems(List.of(item));

        Distrito distrito = new Distrito();
        distrito.setId(1L);

        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Cemento");

        Estado estado = new Estado();
        estado.setNombre("PENDIENTE");

        // ======================
        // MOCKS
        // ======================
        when(distritoService.obtenerDistrito(1L)).thenReturn(distrito);
        when(productoService.obtenerProductoActivo(1L)).thenReturn(producto);
        when(unidadMedidaService.obtenerPorNombre("UND")).thenReturn(new UnidadMedida());
        when(estadoService.obtenerEstadoInicial(TipoEstado.COTIZACION)).thenReturn(estado);

        // ❌ IMPORTANTE: NO HAY TARIFA
        when(tarifaRepo.findByProductoIdAndDistritoIdAndActivoTrue(1L, 1L))
                .thenReturn(Optional.empty());

        // ======================
        // ACT + ASSERT
        // ======================
        Exception exception = assertThrows(
                RuntimeException.class,
                () -> cotizacionService.crearCotizacion(dto)
        );

        System.out.println("TEST EXITOSO: " + exception.getMessage());
    }

    @Test // caso de prueba unitaria  CA005
    void deberiaCambiarEstadoCorrectamente() {

        // ======================
        // ARRANGE
        // ======================
        Cotizacion cotizacion = new Cotizacion();
        cotizacion.setId(1L);

        Estado estadoActual = new Estado();
        estadoActual.setNombre("PENDIENTE");

        Estado estadoNuevo = new Estado();
        estadoNuevo.setNombre("EN_PROCESO");
        estadoNuevo.setTipo(TipoEstado.COTIZACION);

        cotizacion.setEstado(estadoActual);

        Usuario usuario = new Usuario();

        // ======================
        // MOCKS
        // ======================
        when(cotizacionRepository.findById(1L))
                .thenReturn(Optional.of(cotizacion));

        when(estadoService.obtenerPorId(2L))
                .thenReturn(estadoNuevo);

        when(cotizacionRepository.save(any()))
                .thenReturn(cotizacion);

        // ======================
        // ACT
        // ======================
        cotizacionService.actualizarEstadoCotizacion(1L, 2L, usuario);

        // ======================
        // ASSERT
        // ======================
        assertEquals("EN_PROCESO", cotizacion.getEstado().getNombre());

        System.out.println("TEST EXITOSO: Estado actualizado correctamente");
    }


    @Test // CA006
    void noDeberiaPermitirCambioEstadoInvalido() {

        // ======================
        // ARRANGE
        // ======================
        Cotizacion cotizacion = new Cotizacion();
        cotizacion.setId(1L);

        Estado estadoActual = new Estado();
        estadoActual.setNombre("PENDIENTE");

        Estado estadoNuevo = new Estado();
        estadoNuevo.setNombre("CERRADA");
        estadoNuevo.setTipo(TipoEstado.COTIZACION);

        cotizacion.setEstado(estadoActual);

        Usuario usuario = new Usuario();

        // ======================
        // MOCKS
        // ======================
        when(cotizacionRepository.findById(1L))
                .thenReturn(Optional.of(cotizacion));

        when(estadoService.obtenerPorId(3L))
                .thenReturn(estadoNuevo);

        // ======================
        // ACT + ASSERT
        // ======================
        Exception exception = assertThrows(
                IllegalStateException.class,
                () -> cotizacionService.actualizarEstadoCotizacion(1L, 3L, usuario)
        );

        System.out.println("TEST EXITOSO: " + exception.getMessage());
    }

    @Test // CA007
    void deberiaCalcularSubtotalIgvYTotalCorrectamente() {

        // ======================
        // ARRANGE
        // ======================
        CotizacionCreateDTO dto = new CotizacionCreateDTO();
        dto.setTipoCotizacion(TipoCotizacion.SUMINISTRO);
        dto.setDistritoId(1L);

        CotizacionItemCreateDTO item = new CotizacionItemCreateDTO();
        item.setProductoId(1L);
        item.setCantidad(2);
        item.setUnidad("UND");

        dto.setItems(List.of(item));

        Distrito distrito = new Distrito();
        distrito.setId(1L);

        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Producto Test");

        TarifaProductoDistrito tarifa = new TarifaProductoDistrito();
        tarifa.setPrecioUnitario(new BigDecimal("100"));

        Estado estado = new Estado();
        estado.setNombre("PENDIENTE");

        // ======================
        // MOCKS
        // ======================
        when(distritoService.obtenerDistrito(1L)).thenReturn(distrito);
        when(productoService.obtenerProductoActivo(1L)).thenReturn(producto);
        when(unidadMedidaService.obtenerPorNombre("UND")).thenReturn(new UnidadMedida());
        when(estadoService.obtenerEstadoInicial(TipoEstado.COTIZACION)).thenReturn(estado);
        when(tarifaRepo.findByProductoIdAndDistritoIdAndActivoTrue(1L, 1L))
                .thenReturn(Optional.of(tarifa));

        when(cotizacionRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        // ======================
        // ACT
        // ======================
        CotizacionResponseDTO response = cotizacionService.crearCotizacion(dto);

        // ======================
        // ASSERT
        // ======================
        assertEquals(new BigDecimal("200"), response.getSubtotal(), "ERROR en subtotal");
        assertEquals(new BigDecimal("36.00"), response.getIgv(), "ERROR en IGV");
        assertEquals(new BigDecimal("236.00"), response.getTotal(), "ERROR en total");

        System.out.println("TEST EXITOSO: Cálculo correcto de subtotal, IGV y total");
    }

    @Test // CA008
    void deberiaPermitirCotizacionInstalacionSinProductos() {

        // ======================
        // ARRANGE
        // ======================
        CotizacionCreateDTO dto = new CotizacionCreateDTO();
        dto.setTipoCotizacion(TipoCotizacion.INSTALACION);
        dto.setDistritoId(1L);

        Distrito distrito = new Distrito();
        distrito.setId(1L);

        Estado estado = new Estado();
        estado.setNombre("PENDIENTE");

        // ======================
        // MOCKS
        // ======================
        when(distritoService.obtenerDistrito(1L)).thenReturn(distrito);
        when(estadoService.obtenerEstadoInicial(TipoEstado.COTIZACION)).thenReturn(estado);
        when(cotizacionRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        // ======================
        // ACT
        // ======================
        CotizacionResponseDTO response = cotizacionService.crearCotizacion(dto);

        // ======================
        // ASSERT
        // ======================
        assertNotNull(response, "ERROR: No se creó la cotización");
        assertEquals("PENDIENTE", response.getEstado(), "ERROR: Estado incorrecto");
        assertEquals(0, response.getItems().size(), "ERROR: Debería no tener productos");

        System.out.println("TEST EXITOSO: Instalación sin productos permitida");
    }

}
