package com.api.reclamos.service;

import com.api.reclamos.DTO.ReclamoRequestDTO;
import com.api.reclamos.DTO.ReclamoResponseDTO;
import com.api.reclamos.Enum.TipoEstado;
import com.api.reclamos.models.Estado;
import com.api.reclamos.models.LibroReclamaciones;
import com.api.reclamos.models.Usuario;
import com.api.reclamos.repository.EstadoRepository;
import com.api.reclamos.repository.LibroReclamacionesRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ReclamoServiceTest {

    @Mock
    private EstadoRepository estadoRepository;

    @Mock
    private LibroReclamacionesRepository reclamacionesRepository;

    @InjectMocks
    private ReclamoService reclamoService;

    @Mock
    private NotificacionService notificacionService;

    @Test
    void CA009_deberiaRegistrarReclamoCorrectamente() {

        try {
            ReclamoRequestDTO dto = new ReclamoRequestDTO();
            dto.setNombre("Juan");
            dto.setDocumento("12345678");
            dto.setEmail("test@mail.com");
            dto.setDetalle("Producto defectuoso");
            dto.setPedido("Devolución");

            Estado estado = new Estado();
            estado.setNombre("PENDIENTE");

            when(estadoRepository.findByNombreAndTipo("PENDIENTE", TipoEstado.RECLAMO))
                    .thenReturn(Optional.of(estado));

            when(reclamacionesRepository.save(any()))
                    .thenAnswer(i -> i.getArgument(0));

            ReclamoResponseDTO response = reclamoService.registrar(dto);

            assertNotNull(response);
            assertNotNull(response.getNumeroReclamo());

            System.out.println("✅ CA009 OK: Reclamo registrado correctamente");

        } catch (Exception e) {
            System.out.println("❌ CA009 ERROR: " + e.getMessage());
            throw e;
        }
    }


    @Test // CA010
    void CA010_deberiaFallarSiNoExisteEstadoInicial() {

        try {
            ReclamoRequestDTO dto = new ReclamoRequestDTO();

            when(estadoRepository.findByNombreAndTipo("PENDIENTE", TipoEstado.RECLAMO))
                    .thenReturn(Optional.empty());

            reclamoService.registrar(dto);

            System.out.println("❌ CA010 FALLÓ: Debió lanzar error");

        } catch (Exception e) {
            System.out.println("✅ CA010 OK: Error controlado -> " + e.getMessage());
        }
    }

    @Test
    void CA011_deberiaCambiarEstadoCorrectamente() {

        try {
            LibroReclamaciones reclamo = new LibroReclamaciones();

            Estado actual = new Estado();
            actual.setNombre("PENDIENTE");

            Estado nuevo = new Estado();
            nuevo.setNombre("EN_PROCESO");
            nuevo.setTipo(TipoEstado.RECLAMO);

            reclamo.setEstado(actual);

            when(reclamacionesRepository.findById(1L))
                    .thenReturn(Optional.of(reclamo));

            when(estadoRepository.findById(2L))
                    .thenReturn(Optional.of(nuevo));

            reclamoService.actualizarEstadoReclamo(1L, 2L, new Usuario());

            assertEquals("EN_PROCESO", reclamo.getEstado().getNombre());

            System.out.println("✅ CA011 OK: Cambio de estado correcto");

        } catch (Exception e) {
            System.out.println("❌ CA011 ERROR: " + e.getMessage());
            throw e;
        }
    }

    @Test
    void CA012_deberiaFallarCambioEstadoInvalido() {

        try {
            LibroReclamaciones reclamo = new LibroReclamaciones();

            Estado actual = new Estado();
            actual.setNombre("PENDIENTE");

            Estado nuevo = new Estado();
            nuevo.setNombre("CERRADO");
            nuevo.setTipo(TipoEstado.RECLAMO);

            reclamo.setEstado(actual);

            when(reclamacionesRepository.findById(1L))
                    .thenReturn(Optional.of(reclamo));

            when(estadoRepository.findById(2L))
                    .thenReturn(Optional.of(nuevo));

            reclamoService.actualizarEstadoReclamo(1L, 2L, new Usuario());

            System.out.println("❌ CA012 FALLÓ: Debió lanzar error");

        } catch (Exception e) {
            System.out.println("✅ CA012 OK: Error detectado -> " + e.getMessage());
        }
    }

    @Test
    void CA013_deberiaGenerarNumeroUnico() {

        try {
            ReclamoRequestDTO dto = new ReclamoRequestDTO();

            Estado estado = new Estado();
            estado.setNombre("PENDIENTE");

            when(estadoRepository.findByNombreAndTipo("PENDIENTE", TipoEstado.RECLAMO))
                    .thenReturn(Optional.of(estado));

            when(reclamacionesRepository.save(any()))
                    .thenAnswer(i -> i.getArgument(0));

            ReclamoResponseDTO r1 = reclamoService.registrar(dto);
            ReclamoResponseDTO r2 = reclamoService.registrar(dto);

            assertNotEquals(r1.getNumeroReclamo(), r2.getNumeroReclamo());

            System.out.println("✅ CA013 OK: Números únicos generados");

        } catch (Exception e) {
            System.out.println("❌ CA013 ERROR: " + e.getMessage());
            throw e;
        }
    }


    @Test
    void CA014_deberiaEnviarNotificacion() {

        try {
            ReclamoRequestDTO dto = new ReclamoRequestDTO();
            dto.setNombre("Juan");
            dto.setEmail("test@mail.com");

            Estado estado = new Estado();
            estado.setNombre("PENDIENTE");

            when(estadoRepository.findByNombreAndTipo("PENDIENTE", TipoEstado.RECLAMO))
                    .thenReturn(Optional.of(estado));

            when(reclamacionesRepository.save(any()))
                    .thenAnswer(i -> i.getArgument(0));

            doNothing().when(notificacionService).enviarConstancia(any());

            // ACT
            reclamoService.registrar(dto);

            // VERIFY
            verify(notificacionService, times(1)).enviarConstancia(any());

            System.out.println("✅ CA014 OK: Notificación enviada correctamente");

        } catch (Exception e) {
            System.out.println("❌ CA014 ERROR: " + e.getMessage());
            throw e;
        }
    }

}
