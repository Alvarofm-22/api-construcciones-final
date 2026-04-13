package com.api.reclamos.service;

import com.api.reclamos.models.LibroReclamaciones;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(
        name = "email.enabled",
        havingValue = "true"
)
@Slf4j
public class NotificacionService {

    private final EmailService emailService;
    private final PdfService pdfService;

    // 📧 Email fijo de la empresa
    private static final String EMAIL_EMPRESA = "admin@aeyr.com.pe";

    public NotificacionService(EmailService emailService,
                               PdfService pdfService) {
        this.emailService = emailService;
        this.pdfService = pdfService;
    }

    public void enviarConstancia(LibroReclamaciones reclamo) {

        try {
            byte[] pdf = pdfService.generarConstancia(reclamo);

            // 1. CLIENTE → Constancia PDF
            emailService.enviarConAdjunto(
                    reclamo.getEmail(),
                    "Constancia de Registro – Libro de Reclamaciones | AE&R CG SAC",
                    """
                    Estimado/a %s,

                    Le informamos que su reclamo ha sido registrado correctamente en nuestro
                    Libro de Reclamaciones, conforme a lo establecido por el Código de Protección
                    y Defensa del Consumidor.

                    Datos del registro:
                    • Número de Reclamo: %s
                    • Fecha de Registro: %s

                    Adjuntamos a este correo su constancia oficial en formato PDF.

                    Atentamente,
                    Área de Atención al Cliente
                    AE&R CG SAC
                    """.formatted(
                            reclamo.getNombre(),
                            reclamo.getNumeroReclamo(),
                            reclamo.getFechaRegistro()
                    ),
                    pdf
            );

            // 2. EMPRESA → Alerta interna
            emailService.enviarSimple(
                    EMAIL_EMPRESA,
                    "📌 Nuevo Reclamo Registrado – " + reclamo.getNumeroReclamo(),
                    """
                    Se ha registrado un nuevo reclamo en el sistema de Libro de Reclamaciones.

                    Datos del cliente:
                    • Nombre: %s
                    • Documento: %s
                    • Correo: %s

                    Datos del reclamo:
                    • Tipo: %s
                    • Monto reclamado: %.2f
                    • Número de reclamo: %s
                    • Fecha y hora: %s

                    Por favor, ingrese al panel administrativo para su atención oportuna.

                    Sistema de Gestión de Reclamos
                    AE&R CG SAC
                    """.formatted(
                            reclamo.getNombre(),
                            reclamo.getDocumento(),
                            reclamo.getEmail(),
                            reclamo.getTipo(),
                            reclamo.getMontoReclamado(),
                            reclamo.getNumeroReclamo(),
                            reclamo.getFechaRegistro()
                    )
            );

            log.info("Correos enviados correctamente | Reclamo ID={}", reclamo.getId());

        } catch (Exception e) {
            log.error(
                    "Error al enviar notificaciones | Reclamo ID={} | {}",
                    reclamo.getId(),
                    e.getMessage(),
                    e
            );
        }
    }
}
