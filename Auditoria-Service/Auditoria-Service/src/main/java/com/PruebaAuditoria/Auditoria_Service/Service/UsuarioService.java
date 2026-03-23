package com.PruebaAuditoria.Auditoria_Service.Service;

import com.PruebaAuditoria.Auditoria_Service.DAO.IUsuario;
import com.PruebaAuditoria.Auditoria_Service.JPA.Result;
import com.PruebaAuditoria.Auditoria_Service.JPA.UsuarioJPA;
import com.opencsv.CSVWriter;
import jakarta.persistence.EntityManager;
import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private IUsuario iIUsuario;

    @Autowired
    private EntityManager entityManager;

    public Result GetAll() {
        return iIUsuario.GetAll();
    }

    public Result addusers(UsuarioJPA usuarioJPA) {
        String passwordEncriptado = passwordEncoder.encode(usuarioJPA.getPassword());
        usuarioJPA.setPassword(passwordEncriptado);
        return iIUsuario.AddUsuario(usuarioJPA);
    }

    public Result softDelete(int idUsuario) {
        return iIUsuario.SoftDeleteUsuario(idUsuario);
    }

    public Result update(UsuarioJPA usuarioJPA) {
        return iIUsuario.Update(usuarioJPA);
    }

    public String exportarUsuariosCSV(List<UsuarioJPA> usuarios) throws Exception {

        StringWriter writer = new StringWriter();
        CSVWriter csvWriter = new CSVWriter(writer);
        String[] header = {
            "Nombre",
            "Apellido Paterno",
            "Apellido Materno",
            "Correo",
            "Rol",
            "Estado",
            "Fecha Registro"
        };
        csvWriter.writeNext(header);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        for (UsuarioJPA u : usuarios) {
            String[] data = {
                u.getNombre(),
                u.getApellidoPaterno(),
                u.getApellidoMaterno(),
                u.getCorreo(),
                u.getRoljpa().getNombre(),
                u.getIsActive() == 1 ? "Activo" : "Inactivo",
                sdf.format(u.getFechaRegistro())
            };
            csvWriter.writeNext(data);
        }

        csvWriter.close();
        return writer.toString();
    }

    public List<UsuarioJPA> obtenerUsuarios() {
        return entityManager.createQuery(
                "FROM UsuarioJPA", UsuarioJPA.class)
                .getResultList();
    }

    public byte[] exportarUsuariosPDF(List<UsuarioJPA> usuarios) throws Exception {

        PDDocument document = new PDDocument();
        PDRectangle pageSize = PDRectangle.LETTER.TABLOID;

        float margin = 40;
        float yStart = pageSize.getHeight() - 100;
        float rowHeight = 30;

        float[] columnWidths = {90, 100, 100, 160, 70, 60, 80};
        String[] headers = {
            "Nombre", "Apellido Paterno", "Apellido Materno",
            "Correo", "Rol", "Estado", "Fecha"
        };

        PDFont fontNormal = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        PDFont fontBold = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        int pageNumber = 1;
        PDPage page = new PDPage(pageSize);
        document.addPage(page);

        PDPageContentStream content = new PDPageContentStream(document, page);

        drawHeader(content, pageSize);
        drawTableHeader(content, headers, columnWidths, yStart, rowHeight, margin);

        float yPosition = yStart - rowHeight;
        int index = 0;

        for (UsuarioJPA u : usuarios) {

            if (yPosition < margin + rowHeight) {
                drawFooter(content, pageNumber, pageSize);
                content.close();

                page = new PDPage(pageSize);
                document.addPage(page);
                pageNumber++;

                content = new PDPageContentStream(document, page);
                drawHeader(content, pageSize);
                drawTableHeader(content, headers, columnWidths, yStart, rowHeight, margin);
                yPosition = yStart - rowHeight;
            }

            String[] row = {
                u.getNombre(),
                u.getApellidoPaterno(),
                u.getApellidoMaterno(),
                u.getCorreo(),
                u.getRoljpa().getNombre(),
                u.getIsActive() == 1 ? "Activo" : "Inactivo",
                sdf.format(u.getFechaRegistro())
            };

            drawTableRow(content, row, columnWidths, yPosition, rowHeight, margin, index % 2 == 0, fontNormal);
            yPosition -= rowHeight;
            index++;
        }

        drawFooter(content, pageNumber, pageSize);
        content.close();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        document.save(out);
        document.close();

        return out.toByteArray();
    }

    private void drawHeader(PDPageContentStream content, PDRectangle pageSize) throws Exception {
        content.setNonStrokingColor(new Color(33, 150, 243));
        content.addRect(0, pageSize.getHeight() - 70, pageSize.getWidth(), 70);
        content.fill();

        content.beginText();
        content.setNonStrokingColor(Color.WHITE);
        content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 18);
        content.newLineAtOffset(290, pageSize.getHeight() - 45);
        content.showText("Reporte de Usuarios");
        content.endText();
    }

    private void drawTableHeader(PDPageContentStream content, String[] headers,
            float[] widths, float y, float height, float margin) throws Exception {

        float x = margin;
        content.setNonStrokingColor(new Color(220, 220, 220));
        content.addRect(margin, y - height, sum(widths), height);
        content.fill();

        content.setNonStrokingColor(Color.BLACK);
        content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 10);

        for (int i = 0; i < headers.length; i++) {
            content.beginText();
            content.newLineAtOffset(x + 5, y - 14);
            content.showText(headers[i]);
            content.endText();
            x += widths[i];
        }
    }

    private void drawTableRow(PDPageContentStream content, String[] row,
            float[] widths, float y, float height,
            float margin, boolean alternate, PDFont font) throws Exception {

        float x = margin;

        if (alternate) {
            content.setNonStrokingColor(new Color(245, 245, 245));
            content.addRect(margin, y - height, sum(widths), height);
            content.fill();
        }

        content.setNonStrokingColor(Color.BLACK);
        content.setFont(font, 9);

        for (int i = 0; i < row.length; i++) {
            content.beginText();
            content.newLineAtOffset(x + 5, y - 14);
            content.showText(row[i] != null ? row[i] : "");
            content.endText();
            x += widths[i];
        }
    }

    private void drawFooter(PDPageContentStream content, int pageNumber, PDRectangle pageSize) throws Exception {
        content.beginText();
        content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_OBLIQUE), 9);
        content.newLineAtOffset(pageSize.getWidth() / 2 - 40, 20);
        content.showText("Página " + pageNumber);
        content.endText();
    }

    private float sum(float[] values) {
        float total = 0;
        for (float v : values) {
            total += v;
        }
        return total;
    }

    public Result auditoria() {
        return iIUsuario.GetAuditoria();
    }

}