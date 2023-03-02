package Documents;

import Funtions.DateTools;
import Model.Conexion;
import Model.Trabajador;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import javax.swing.JOptionPane;

public class Generator_PDF extends Conexion {

    private static int cont;
    public static Conexion conn = new Conexion();

    public static boolean Nuevos_Trabajadores(Trabajador mod) throws ParseException {
        Document doc = new Document();
        String fecha = String.valueOf(mod.getFecha_Antiguedad());
        String fecha1 = DateTools.StringtoMySQL(fecha);
        String fecha2 = DateTools.StringtoDoc(fecha);

        try {
            PdfWriter.getInstance(doc,
                    new FileOutputStream("\\\\sum-yec-san\\Publico\\Capacitacion\\Benjamin\\Hola" + fecha2 + ".pdf"));
            doc.setPageSize(PageSize.A4.rotate());
            doc.setMargins(50, 50, 50, 50);
            doc.open();

            float[] relativeWidths = {1F, 2F, 0.8F, 1F, 1F, 1F, 1F, 1F, 1F, 1F, 1F};
            PdfPTable tabla = new PdfPTable(relativeWidths);
            tabla.setWidthPercentage(100);
            Font font = new Font();
            font.setSize(9);

            doc.add(new Paragraph("PERSONAL DE NUEVO INGRESO"));
            doc.add(new Paragraph("Fecha: " + fecha1));
            doc.add(new Paragraph("\n"));

            tabla.addCell(new Phrase("NÚM. NOM", font));
            tabla.addCell(new Phrase("NOMBRE COMPLETO", font));
            tabla.addCell(new Phrase("TURNO", font));
            tabla.addCell(new Phrase("NÚM. TELÉFONO", font));
            tabla.addCell(new Phrase("LUNES \n" + DateTools.calcularFechas(1, fecha), font));
            tabla.addCell(new Phrase("MARTES \n" + DateTools.calcularFechas(2, fecha), font));
            tabla.addCell(new Phrase("MIERCOLES \n" + DateTools.calcularFechas(3, fecha), font));
            tabla.addCell(new Phrase("JUEVES \n" + DateTools.calcularFechas(4, fecha), font));
            tabla.addCell(new Phrase("VIERNES \n" + DateTools.calcularFechas(5, fecha), font));
            tabla.addCell(new Phrase("SABADO \n" + DateTools.calcularFechas(6, fecha), font));
            tabla.addCell(new Phrase("DOMINGO \n" + DateTools.calcularFechas(7, fecha), font));

            try {
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://10.102.128.63:3306/sistema_capacitacion", "sc.admin", "root");
                PreparedStatement ps
                        = con.prepareStatement("Select Folio_Trabajador, Nombre_Trabajador, turno.Nombre_Turno "
                                + "from trabajador inner join turno "
                                + "on trabajador.turno_idTurno=turno.idTurno where Fecha_Antiguedad = ?");
                ps.setDate(1, java.sql.Date.valueOf(fecha1));
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    do {
                        tabla.addCell(new Phrase(rs.getString(1), font));
                        tabla.addCell(new Phrase(rs.getString(2), font));
                        tabla.addCell(new Phrase(rs.getString(3), font));
                        tabla.addCell("");
                        tabla.addCell("");
                        tabla.addCell("");
                        tabla.addCell("");
                        tabla.addCell("");
                        tabla.addCell("");
                        tabla.addCell("");
                        tabla.addCell("");
                        cont++;
                    } while (rs.next());
                    doc.add(tabla);
                }
            } catch (SQLException e) {
                System.err.println(e);
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado con: " + cont + " nuevos.");
            return true;
        } catch (DocumentException | FileNotFoundException e) {
            System.err.println(e);
            return false;
        }
    }

    public static boolean LBUGenereal() throws ParseException {
        Document doc = new Document();
        String fecha = DateTools.FechaActualDoc();

        try {
            PdfWriter.getInstance(doc,
                    new FileOutputStream("\\\\sum-yec-san\\Publico\\Capacitacion\\Benjamin\\Hola" + fecha + ".pdf"));
            doc.setPageSize(PageSize.A4);
            doc.setMargins(50, 50, 50, 50);
            doc.open();

            float[] relativeWidths = {0.5F, 2F, 0.5F, 1.5F};
            PdfPTable tabla = new PdfPTable(relativeWidths);
            tabla.setWidthPercentage(100);
            Font font = new Font();
            font.setSize(9);

            doc.add(new Paragraph("LBU Operativo"));
            doc.add(new Paragraph("Fecha: " + fecha));
            doc.add(new Paragraph("\n"));

            tabla.addCell(new Phrase("FOLIO", font));
            tabla.addCell(new Phrase("TRABAJADOR", font));
            tabla.addCell(new Phrase("TURNO", font));
            tabla.addCell(new Phrase("PUESTO", font));

            try {
                Connection con = conn.getConnection();
                PreparedStatement ps
                        = con.prepareStatement("SELECT * FROM view_lbu");
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    do {
                        tabla.addCell(new Phrase(rs.getString(9), font));
                        tabla.addCell(new Phrase(rs.getString(10), font));
                        tabla.addCell(new Phrase(rs.getString(8), font));
                        tabla.addCell(new Phrase(rs.getString(4), font));
                    } while (rs.next());
                    doc.add(tabla);
                }
            } catch (SQLException e) {
                System.err.println(e);
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Generado");
            return true;
        } catch (DocumentException | FileNotFoundException e) {
            System.err.println(e);
            return false;
        }
    }

    public static boolean LBUOperativo() throws ParseException {
        Document doc = new Document();
        String fecha = DateTools.FechaActualDoc();

        try {
            PdfWriter.getInstance(doc,
                    new FileOutputStream("\\\\sum-yec-san\\Publico\\Capacitacion\\Benjamin\\LBU OPERATIVO" + fecha + ".pdf"));
            doc.setPageSize(PageSize.A4);
            doc.setMargins(50, 50, 50, 50);
            doc.open();

            float[] relativeWidths = {1.5F, 1.5F, 0.4F, 0.5F, 3F};
            PdfPTable tabla = new PdfPTable(relativeWidths);
            tabla.setWidthPercentage(100);
            Font font = new Font();
            font.setSize(9);

            doc.add(new Paragraph("LBU Operativo"));
            doc.add(new Paragraph("Fecha: " + fecha));
            doc.add(new Paragraph("\n"));

            tabla.addCell(new Phrase("Area", font));
            tabla.addCell(new Phrase("Puesto", font));
            tabla.addCell(new Phrase("Turno", font));
            tabla.addCell(new Phrase("Folio", font));
            tabla.addCell(new Phrase("Trabajador", font));

            try {
                Connection con = conn.getConnection();
                PreparedStatement ps
                        = con.prepareStatement("SELECT * FROM view_lbu");
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    do {
                        tabla.addCell(new Phrase(rs.getString(2), font));
                        tabla.addCell(new Phrase(rs.getString(4), font));
                        tabla.addCell(new Phrase(rs.getString(8), font));
                        tabla.addCell(new Phrase(rs.getString(9), font));
                        tabla.addCell(new Phrase(rs.getString(10), font));
                    } while (rs.next());
                    doc.add(tabla);
                }
            } catch (SQLException e) {
                System.err.println(e);
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Generado");
            return true;
        } catch (DocumentException | FileNotFoundException e) {
            System.err.println(e);
            return false;
        }
    }
}
