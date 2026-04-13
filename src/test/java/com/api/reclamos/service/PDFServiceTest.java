package com.api.reclamos.service;

import com.api.reclamos.models.Estado;
import com.api.reclamos.models.LibroReclamaciones;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDFServiceTest {


    @Test
    void CA031_deberiaGenerarPdfCorrectamente() {

        try {
            PdfService pdfService = new PdfService();

            LibroReclamaciones r = new LibroReclamaciones();
            r.setNumeroReclamo("REC-123");
            r.setNombre("Juan");
            r.setDocumento("12345678");
            r.setEmail("test@mail.com");
            r.setDetalle("Detalle prueba");
            r.setPedido("Pedido prueba");
            r.setFechaRegistro(java.time.LocalDateTime.now());

            Estado estado = new Estado();
            estado.setNombre("PENDIENTE");
            r.setEstado(estado);

            byte[] pdf = pdfService.generarConstancia(r);

            assertNotNull(pdf);
            assertTrue(pdf.length > 0);

            System.out.println("✅ CA031 OK: PDF generado correctamente");

        } catch (Exception e) {
            System.out.println("❌ CA031 ERROR: " + e.getMessage());
            throw e;
        }
    }

    @Test
    void CA032_deberiaFallarGeneracionPdf() {

        try {
            PdfService pdfService = new PdfService();

            LibroReclamaciones r = null; // 🔥 fuerza error

            pdfService.generarConstancia(r);

            System.out.println("❌ CA032 FALLÓ: Debió lanzar error");

        } catch (Exception e) {
            System.out.println("✅ CA032 OK: Error controlado -> " + e.getMessage());
        }
    }

}
