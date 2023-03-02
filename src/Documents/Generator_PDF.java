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
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import javax.swing.JOptionPane;

public class Generator_PDF extends Conexion {

    private static int cont;
    private static final Conexion conn = new Conexion();

    public static boolean Nuevos_Trabajadores(Trabajador mod) throws ParseException {
        Document doc = new Document();
        String fecha = String.valueOf(mod.getFecha_Antiguedad());
        String fecha1 = DateTools.StringtoMySQL(fecha);
        String fecha2 = DateTools.StringtoDoc(fecha);

        try {
            PdfWriter.getInstance(doc,
                    new FileOutputStream("//sum-yec-san/Publico/Capacitacion/Benjamin/ListaPersonalNuevo" + fecha2 + ".pdf"));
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
                Connection con = conn.getConnection();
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

    public static boolean LBUGeneral() throws ParseException {
        Document doc = new Document();
        try {
            PdfWriter.getInstance(doc, new FileOutputStream("C://Users//jesanchez//Desktop//hola.pdf"));
            doc.setPageSize(PageSize.A4);
            doc.setMargins(50, 50, 50, 50);
            doc.open();

            float[] relativeWidths = {1F, 1F};
            Font font = new Font();
            font.setSize(9);

            try {
                Connection con = conn.getConnection();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM view_lbu ORDER BY idArea, idPuesto");
                ResultSet rs = ps.executeQuery();

                String areaAnterior = null;
                boolean primeraTabla = true;

                while (rs.next()) {
                    String areaActual = rs.getString(2);
                    String puestoActual = rs.getString(4);
                    String folioActual = rs.getString(9);

                    if (areaAnterior == null || !areaActual.equals(areaAnterior)) {
                        if (!primeraTabla) {
                            doc.newPage();
                        }
                        doc.add(new Paragraph("Area: " + areaActual);
                        primeraTabla = false;
                        PdfPTable tabla = new PdfPTable(relativeWidths);
                        tabla.setWidthPercentage(100);
                        tabla.addCell(new Phrase("Puesto", font));
                        tabla.addCell(new Phrase("Folio", font));
                        doc.add(tabla);
                    }

                    PdfPTable tabla = new PdfPTable(relativeWidths);
                    tabla.setWidthPercentage(100);
                    tabla.addCell(new Phrase(puestoActual, font));
                    tabla.addCell(new Phrase(folioActual, font));
                    doc.add(tabla);

                    areaAnterior = areaActual;
                }
            } catch (SQLException e) {
                System.err.println(e);
                return false;
            }

            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado");
            return true;
        } catch (DocumentException | FileNotFoundException e) {
            System.err.println(e);
            return false;
        }
    }

    public static boolean LBUOperativo() {
        return true;
    }
}
