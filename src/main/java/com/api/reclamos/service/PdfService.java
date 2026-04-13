package com.api.reclamos.service;

import com.api.reclamos.models.LibroReclamaciones;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.pdf.draw.LineSeparator;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

@Service
public class PdfService {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // ===== FUENTES =====
    private static final Font TITLE =
            new Font(Font.HELVETICA, 15, Font.BOLD);
    private static final Font SUBTITLE =
            new Font(Font.HELVETICA, 12, Font.BOLD);
    private static final Font NORMAL =
            new Font(Font.HELVETICA, 11);
    private static final Font LABEL =
            new Font(Font.HELVETICA, 11, Font.BOLD);
    private static final Font FOOTER =
            new Font(Font.HELVETICA, 9, Font.ITALIC);

    public byte[] generarConstancia(LibroReclamaciones r) {

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Document doc = new Document(PageSize.A4, 40, 40, 50, 40);
            PdfWriter.getInstance(doc, out);
            doc.open();

            agregarEncabezado(doc);
            agregarDatosGenerales(doc, r);
            agregarDatosConsumidor(doc, r);
            agregarDetalle(doc, "Detalle del Reclamo", r.getDetalle());
            agregarDetalle(doc, "Pedido del Consumidor", r.getPedido());
            agregarPie(doc);

            doc.close();
            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Error al generar PDF de constancia", e);
        }
    }

    // ===== SECCIONES =====

    private void agregarEncabezado(Document doc) throws DocumentException {
        Paragraph header = new Paragraph(
                "LIBRO DE RECLAMACIONES – CONSTANCIA",
                TITLE
        );
        header.setAlignment(Element.ALIGN_CENTER);
        doc.add(header);

        Paragraph empresa = new Paragraph(
                "AE&R CG SAC\nRUC: 20601234567",
                NORMAL
        );
        empresa.setAlignment(Element.ALIGN_CENTER);
        doc.add(empresa);

        espacio(doc);
    }

    private void agregarDatosGenerales(Document doc, LibroReclamaciones r)
            throws DocumentException {

        agregarTituloSeccion(doc, "Datos del Registro");

        PdfPTable table = crearTabla2Cols();
        agregarFila(table, "N° Reclamo:", r.getNumeroReclamo());
        agregarFila(table, "Fecha y hora:",
                r.getFechaRegistro().format(FORMATTER));
        agregarFila(table, "Estado:", String.valueOf(r.getEstado()));

        doc.add(table);
    }

    private void agregarDatosConsumidor(Document doc, LibroReclamaciones r)
            throws DocumentException {

        agregarTituloSeccion(doc, "Datos del Consumidor");

        PdfPTable table = crearTabla2Cols();
        agregarFila(table, "Nombre:", r.getNombre());
        agregarFila(table, "Documento:", r.getDocumento());
        agregarFila(table, "Correo:", r.getEmail());

        doc.add(table);
    }

    private void agregarDetalle(Document doc, String titulo, String texto)
            throws DocumentException {

        agregarTituloSeccion(doc, titulo);

        Paragraph p = new Paragraph(texto, NORMAL);
        p.setSpacingBefore(5);
        p.setSpacingAfter(10);
        doc.add(p);
    }

    private void agregarPie(Document doc) throws DocumentException {
        espacio(doc);

        Paragraph footer = new Paragraph(
                "Este documento constituye constancia oficial conforme al Código de Protección y Defensa del Consumidor.",
                FOOTER
        );
        footer.setAlignment(Element.ALIGN_CENTER);
        doc.add(footer);
    }

    // ===== HELPERS =====

    private void agregarTituloSeccion(Document doc, String titulo)
            throws DocumentException {

        espacio(doc);

        Paragraph p = new Paragraph(titulo, SUBTITLE);
        doc.add(p);
        doc.add(new LineSeparator());
    }

    private PdfPTable crearTabla2Cols() throws DocumentException {
        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setSpacingBefore(5);
        table.setSpacingAfter(10);
        table.setWidths(new float[]{1, 2});
        return table;
    }

    private void agregarFila(PdfPTable tabla, String label, String value) {
        PdfPCell c1 = new PdfPCell(new Phrase(label, LABEL));
        c1.setBorder(Rectangle.NO_BORDER);
        c1.setPadding(5);

        PdfPCell c2 = new PdfPCell(new Phrase(value, NORMAL));
        c2.setBorder(Rectangle.NO_BORDER);
        c2.setPadding(5);

        tabla.addCell(c1);
        tabla.addCell(c2);
    }

    private void espacio(Document doc) throws DocumentException {
        doc.add(new Paragraph(" "));
    }
}
