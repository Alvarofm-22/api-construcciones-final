package com.api.reclamos.service;

import com.api.reclamos.models.Estado;
import com.api.reclamos.models.LibroReclamaciones;
import com.api.reclamos.models.Usuario;
import com.api.reclamos.repository.LogReclamacionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LogReclamoServiceTest {

    @InjectMocks
    private LogReclamoService logService;

    @Mock
    private LogReclamacionRepository logRepository;

    @Test
    void CA037_deberiaRegistrarCreacionReclamo() {

        try {
            LibroReclamaciones reclamo = new LibroReclamaciones();

            Estado estado = new Estado();
            estado.setNombre("PENDIENTE");
            reclamo.setEstado(estado);

            when(logRepository.save(any()))
                    .thenAnswer(i -> i.getArgument(0));

            logService.registrarCreacion(reclamo);

            verify(logRepository, times(1)).save(any());

            System.out.println("✅ CA037 OK: Log de creación de reclamo registrado");

        } catch (Exception e) {
            System.out.println("❌ CA037 ERROR: " + e.getMessage());
            throw e;
        }
    }


    @Test
    void CA038_deberiaRegistrarCambioEstadoReclamo() {

        try {
            LibroReclamaciones reclamo = new LibroReclamaciones();

            Estado anterior = new Estado();
            anterior.setNombre("PENDIENTE");

            Estado nuevo = new Estado();
            nuevo.setNombre("EN_PROCESO");

            Usuario usuario = new Usuario();

            when(logRepository.save(any()))
                    .thenAnswer(i -> i.getArgument(0));

            logService.registrarCambioEstado(
                    reclamo,
                    usuario,
                    anterior,
                    nuevo,
                    "Cambio prueba"
            );

            verify(logRepository, times(1)).save(any());

            System.out.println("✅ CA038 OK: Log de cambio de estado de reclamo registrado");

        } catch (Exception e) {
            System.out.println("❌ CA038 ERROR: " + e.getMessage());
            throw e;
        }
    }


}