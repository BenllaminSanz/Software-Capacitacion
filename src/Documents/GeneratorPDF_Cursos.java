package Documents;

import Funtions.DateTools;
import Funtions.QueryFuctions;
import Querys.Conexion;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GeneratorPDF_Cursos extends Conexion {

    private static final Conexion conn = new Conexion();

    public static boolean Lista_Asistentes(String idHistorial) {
        String Curso = QueryFuctions.CapturaCondicionalAnidado(
                "historial_curso", "curso", "idCurso", "idcurso",
                "nombre_curso", "idHistorial_curso", idHistorial);
        String Objetivo = QueryFuctions.CapturaCondicionalAnidado(
                "historial_curso", "curso", "idCurso", "idcurso",
                "objetivo_curso", "idHistorial_curso", idHistorial);
        String Duracion = QueryFuctions.CapturaCondicional("historial_curso", "duracion_curso",
                "idHistorial_curso", idHistorial);
        Document doc = new Document();
        
        try {
            PdfWriter.getInstance(doc,
                    new FileOutputStream("//sum-yec-san/Publico/Capacitacion/Lista Asistentes " + Curso + ".pdf"));
        } catch (DocumentException | FileNotFoundException ex) {
            Logger.getLogger(GeneratorPDF_Cursos.class.getName()).log(Level.SEVERE, null, ex);
        }
        doc.setPageSize(PageSize.LETTER);
        doc.setMargins(20, 20, 20, 20);
        doc.open();

        try {
            com.itextpdf.text.Font font = FontFactory.getFont(FontFactory.HELVETICA, 8);

            // Crear el encabezado
            PdfPTable headerTable = new PdfPTable(1);
            headerTable.setWidthPercentage(100);

            // Agregar la imagen
            Image logo = Image.getInstance(ClassLoader.getSystemResource("Images/Banner Hilos de Yecapixtla.png"));
            logo.scalePercent(50);
            PdfPCell imageCell = new PdfPCell(logo, true);
            imageCell.setBorder(Rectangle.NO_BORDER);
            imageCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerTable.addCell(imageCell);

            PdfPCell nameCell = new PdfPCell(new Phrase("DEPARTAMENTO DE CAPACITACION Y ADIESTRAMIENTO"));
            nameCell.setBorder(Rectangle.NO_BORDER);
            nameCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerTable.addCell(nameCell);
            PdfPCell nameCell1 = new PdfPCell(new Phrase("FORMATO DE PLATICAS"));
            nameCell1.setBorder(Rectangle.NO_BORDER);
            nameCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerTable.addCell(nameCell1);

            doc.add(headerTable);
            doc.add(new Paragraph("\n"));

            PdfPTable dataTable = new PdfPTable(2);
            dataTable.setWidthPercentage(100);

            PdfPCell nameCell2 = new PdfPCell(new Phrase("NOMBRE DE LA PLATICA: " + Curso));
            nameCell2.setColspan(2);
            nameCell2.setBorder(Rectangle.NO_BORDER);
            dataTable.addCell(nameCell2);

            PdfPCell nameCell3 = new PdfPCell(new Phrase("OBJETIVO: "+Objetivo));
            nameCell3.setColspan(2);
            nameCell3.setBorder(Rectangle.NO_BORDER);
            dataTable.addCell(nameCell3);

            PdfPCell nameCell5 = new PdfPCell(new Phrase("FECHA: " + DateTools.FechaActualDoc()));
            nameCell5.setBorder(Rectangle.NO_BORDER);
            dataTable.addCell(nameCell5);

            PdfPCell nameCell6 = new PdfPCell(new Phrase("DURACIÓN: " + Duracion + "hrs"));
            nameCell6.setBorder(Rectangle.NO_BORDER);
            dataTable.addCell(nameCell6);

            doc.add(dataTable);

            float[] relativeWidths = {0.7F, 2F, 1F, 2F, 0.6F};
            PdfPTable tabla = new PdfPTable(relativeWidths);
            tabla.setWidthPercentage(100);

            tabla.addCell(new Phrase("NÚM. NOM", font));
            tabla.addCell(new Phrase("NOMBRE COMPLETO", font));
            tabla.addCell(new Phrase("FIRMA", font));
            tabla.addCell(new Phrase("ÁREA", font));
            tabla.addCell(new Phrase("TURNO", font));
            tabla.getDefaultCell().setFixedHeight(25);

            Connection con = conn.getConnection();
            String sql1 = "SET @id_historial_curso:=?";
            String sql = "SELECT * "
                    + "FROM `sistema_capacitacion`.`view_lista_asistentes_curso`;";

            PreparedStatement ps = con.prepareStatement(sql1);
            ps.setString(1, idHistorial);
            ps.executeUpdate();

            ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                do {
                    tabla.addCell(new Phrase(rs.getString("Folio_Trabajador"), font));
                    tabla.addCell(new Phrase(rs.getString("Nombre_Trabajador"), font));
                    tabla.addCell(new Phrase(""));
                    tabla.addCell(new Phrase(rs.getString("Nombre_Area"), font));
                    tabla.addCell(new Phrase(rs.getString("Nombre_Turno"), font));
                } while (rs.next());
                doc.add(tabla);
            }
            doc.add(new Phrase("\n"));
            doc.add(new Phrase("\n"));
            PdfPTable pieTable = new PdfPTable(1);
            pieTable.setWidthPercentage(50);
            PdfPCell nameCell7 = new PdfPCell(new Phrase("NOMBRE Y FIRMA DEL EXPOSITOR"));
            nameCell7.setBorder(Rectangle.NO_BORDER);
            nameCell7.setHorizontalAlignment(Element.ALIGN_CENTER);
            nameCell7.setBorderWidthTop(1);
            pieTable.addCell(nameCell7);
            doc.add(pieTable);
            doc.close();
            return true;
        } catch (DocumentException | SQLException | IOException ex) {
            Logger.getLogger(GeneratorPDF_Cursos.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
}
