package com.api.reclamos.service;
import com.api.reclamos.models.Cotizacion;
import com.api.reclamos.models.Estado;
import com.api.reclamos.models.Usuario;
import com.api.reclamos.repository.LogCotizacionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LogCotizacionServiceTest {

    @InjectMocks
    private LogCotizacionService logService;

    @Mock
    private LogCotizacionRepository logRepository;

    @Test
    void CA035_deberiaRegistrarCreacionCotizacion() {

        try {
            Cotizacion cotizacion = new Cotizacion();

            when(logRepository.save(any()))
                    .thenAnswer(i -> i.getArgument(0));

            logService.registrarCreacion(cotizacion);

            verify(logRepository, times(1)).save(any());

            System.out.println("✅ CA035 OK: Log de creación de cotización registrado");

        } catch (Exception e) {
            System.out.println("❌ CA035 ERROR: " + e.getMessage());
            throw e;
        }
    }

    @Test
    void CA036_deberiaRegistrarCambioEstadoCotizacion() {

        try {
            Cotizacion cotizacion = new Cotizacion();

            Estado anterior = new Estado();
            anterior.setNombre("PENDIENTE");

            Estado nuevo = new Estado();
            nuevo.setNombre("EN_PROCESO");

            Usuario usuario = new Usuario();

            when(logRepository.save(any()))
                    .thenAnswer(i -> i.getArgument(0));

            logService.registrarCambioEstado(
                    cotizacion,
                    usuario,
                    anterior,
                    nuevo,
                    "Cambio prueba"
            );

            verify(logRepository, times(1)).save(any());

            System.out.println("✅ CA036 OK: Log de cambio de estado registrado");

        } catch (Exception e) {
            System.out.println("❌ CA036 ERROR: " + e.getMessage());
            throw e;
        }
    }
}
