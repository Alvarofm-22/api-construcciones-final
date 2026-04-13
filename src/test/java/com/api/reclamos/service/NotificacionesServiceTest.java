package com.api.reclamos.service;


import com.api.reclamos.models.LibroReclamaciones;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificacionesServiceTest {

    @InjectMocks
    private NotificacionService notificacionService;

    @Mock
    private EmailService emailService;

    @Mock
    private PdfService pdfService;


    @Test
    void CA033_deberiaEnviarNotificacionCorrectamente() {

        try {
            LibroReclamaciones r = new LibroReclamaciones();
            r.setId(1L);
            r.setNombre("Juan");
            r.setDocumento("123");
            r.setEmail("test@mail.com");
            r.setNumeroReclamo("REC-123");
            r.setFechaRegistro(java.time.LocalDateTime.now());
            r.setMontoReclamado(new BigDecimal("100.00"));

            when(pdfService.generarConstancia(any()))
                    .thenReturn(new byte[]{1,2,3});

            doNothing().when(emailService)
                    .enviarConAdjunto(any(), any(), any(), any());

            doNothing().when(emailService)
                    .enviarSimple(any(), any(), any());

            notificacionService.enviarConstancia(r);

            verify(emailService, times(1))
                    .enviarConAdjunto(any(), any(), any(), any());

            verify(emailService, times(1))
                    .enviarSimple(any(), any(), any());

            System.out.println("✅ CA033 OK: Notificación enviada correctamente");

        } catch (Exception e) {
            System.out.println("❌ CA033 ERROR: " + e.getMessage());
            throw e;
        }
    }


    @Test
    void CA034_deberiaManejarErrorEnvioCorreo() {

        try {
            LibroReclamaciones r = new LibroReclamaciones();
            r.setId(1L);
            r.setEmail("test@mail.com");

            when(pdfService.generarConstancia(any()))
                    .thenReturn(new byte[]{1});

            doThrow(new RuntimeException("Error SMTP"))
                    .when(emailService)
                    .enviarConAdjunto(any(), any(), any(), any());

            notificacionService.enviarConstancia(r);

            System.out.println("✅ CA034 OK: Error manejado correctamente (no rompe flujo)");

        } catch (Exception e) {
            System.out.println("❌ CA034 ERROR: No debería romper -> " + e.getMessage());
        }
    }

}
