package Documents;

import Funtions.DateTools;
import Model.Conexion;
import Model.LBU;
import Model.Trabajador;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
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

    public static boolean LBUGeneral() throws ParseException, SQLException {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        Connection con = conn.getConnection();

        try {
            PdfWriter.getInstance(doc, new FileOutputStream("//sum-yec-san/Publico/Capacitacion/Benjamin/LBU_Operativo" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.A4.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM area");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                doc.add(new Paragraph("LBU Operativo"));
                doc.add(new Paragraph("Área: " + rs.getString("Nombre_Area")));
                doc.add(new Paragraph("Fecha: " + FechaS));
                doc.add(new Paragraph("\n"));

                PdfPTable tablaT = new PdfPTable(new float[]{0.5F, 0.5F, 0.5F, 0.5F, 0.5F});
                tablaT.setWidthPercentage(100);

                tablaT.addCell(new Phrase("A", font));
                tablaT.addCell(new Phrase("B", font));
                tablaT.addCell(new Phrase("C", font));
                tablaT.addCell(new Phrase("D", font));
                tablaT.addCell(new Phrase("LV", font));

                PreparedStatement ps1 = con.prepareStatement("SELECT * FROM view_lbu_puesto where Area = '" + rs.getString("Nombre_Area") + "'");
                ResultSet rs1 = ps1.executeQuery();

                while (rs1.next()) {
                    PdfPTable tablaPuesto = tablaPuesto(font, rs1);
                    PdfPTable tablaA = tablaTrabajador(font, "A");

                    ResultSet rsA = datosTrabajador("A", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsA.next()) {
                        tablaA.addCell(new Phrase(rsA.getString("Folio_Trabajador"), font));
                        tablaA.addCell(new Phrase(rsA.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaB = tablaTrabajador(font, "B");
                    ResultSet rsB = datosTrabajador("B", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsB.next()) {
                        tablaB.addCell(new Phrase(rsB.getString("Folio_Trabajador"), font));
                        tablaB.addCell(new Phrase(rsB.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaC = tablaTrabajador(font, "C");
                    ResultSet rsC = datosTrabajador("C", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsC.next()) {
                        tablaC.addCell(new Phrase(rsC.getString("Folio_Trabajador"), font));
                        tablaC.addCell(new Phrase(rsC.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaD = tablaTrabajador(font, "D");
                    ResultSet rsD = datosTrabajador("D", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsD.next()) {
                        tablaD.addCell(new Phrase(rsD.getString("Folio_Trabajador"), font));
                        tablaD.addCell(new Phrase(rsD.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaLV = tablaTrabajador(font, "LV");
                    ResultSet rsLV = datosTrabajador("LV", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsLV.next()) {
                        tablaLV.addCell(new Phrase(rsLV.getString("Folio_Trabajador"), font));
                        tablaLV.addCell(new Phrase(rsLV.getString("Nombre_Trabajador"), font));
                    }

                    doc.add(tablaPuesto);
                    if (tablaA.getRows().size() > 2) {
                        doc.add(tablaA);
                    }
                    if (tablaB.getRows().size() > 2) {
                        doc.add(tablaB);
                    }
                    if (tablaC.getRows().size() > 2) {
                        doc.add(tablaC);
                    }
                    if (tablaD.getRows().size() > 2) {
                        doc.add(tablaD);
                    }
                    if (tablaLV.getRows().size() > 2) {
                        doc.add(tablaLV);
                    }
                }
                doc.newPage();
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado");
            return true;
        } catch (DocumentException | FileNotFoundException e) {
            System.err.println(e);
            return false;
        }
    }

    public static boolean LBUOperativoArea(LBU mod) throws SQLException {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        Connection con = conn.getConnection();

        try {
            PdfWriter.getInstance(doc, new FileOutputStream(
                    "//sum-yec-san/Publico/Capacitacion/Benjamin/LBU_Operativo_" + mod.getNombre_Area() + "_" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.A4.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM area where Nombre_Area = ?");
            ps.setString(1, mod.getNombre_Area());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                doc.add(new Paragraph("LBU Operativo"));
                doc.add(new Paragraph("Área: " + rs.getString("Nombre_Area")));
                doc.add(new Paragraph("Fecha: " + FechaS));
                doc.add(new Paragraph("\n"));

                PdfPTable tablaT = new PdfPTable(new float[]{0.5F, 0.5F, 0.5F, 0.5F, 0.5F});
                tablaT.setWidthPercentage(100);

                tablaT.addCell(new Phrase("A", font));
                tablaT.addCell(new Phrase("B", font));
                tablaT.addCell(new Phrase("C", font));
                tablaT.addCell(new Phrase("D", font));
                tablaT.addCell(new Phrase("LV", font));

                PreparedStatement ps1 = con.prepareStatement("SELECT * FROM view_lbu_puesto where Area = '" + mod.getNombre_Area() + "'");
                ResultSet rs1 = ps1.executeQuery();

                while (rs1.next()) {
                    PdfPTable tablaPuesto = tablaPuesto(font, rs1);
                    PdfPTable tablaA = tablaTrabajador(font, "A");

                    ResultSet rsA = datosTrabajador("A", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsA.next()) {
                        tablaA.addCell(new Phrase(rsA.getString("Folio_Trabajador"), font));
                        tablaA.addCell(new Phrase(rsA.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaB = tablaTrabajador(font, "B");
                    ResultSet rsB = datosTrabajador("B", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsB.next()) {
                        tablaB.addCell(new Phrase(rsB.getString("Folio_Trabajador"), font));
                        tablaB.addCell(new Phrase(rsB.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaC = tablaTrabajador(font, "C");
                    ResultSet rsC = datosTrabajador("C", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsC.next()) {
                        tablaC.addCell(new Phrase(rsC.getString("Folio_Trabajador"), font));
                        tablaC.addCell(new Phrase(rsC.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaD = tablaTrabajador(font, "D");
                    ResultSet rsD = datosTrabajador("D", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsD.next()) {
                        tablaD.addCell(new Phrase(rsD.getString("Folio_Trabajador"), font));
                        tablaD.addCell(new Phrase(rsD.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaLV = tablaTrabajador(font, "LV");
                    ResultSet rsLV = datosTrabajador("LV", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsLV.next()) {
                        tablaLV.addCell(new Phrase(rsLV.getString("Folio_Trabajador"), font));
                        tablaLV.addCell(new Phrase(rsLV.getString("Nombre_Trabajador"), font));
                    }

                    doc.add(tablaPuesto);
                    if (tablaA.getRows().size() > 2) {
                        doc.add(tablaA);
                    }
                    if (tablaB.getRows().size() > 2) {
                        doc.add(tablaB);
                    }
                    if (tablaC.getRows().size() > 2) {
                        doc.add(tablaC);
                    }
                    if (tablaD.getRows().size() > 2) {
                        doc.add(tablaD);
                    }
                    if (tablaLV.getRows().size() > 2) {
                        doc.add(tablaLV);
                    }
                }
                doc.newPage();
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado");
            return true;
        } catch (DocumentException | FileNotFoundException e) {
            System.err.println(e);
            return false;
        }
    }

    public static boolean LBUOperativoPuesto(LBU mod) throws SQLException {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        Connection con = conn.getConnection();

        try {
            PdfWriter.getInstance(doc, new FileOutputStream(
                    "//sum-yec-san/Publico/Capacitacion/Benjamin/LBU_Operativo_"
                    + mod.getNombre_Area() + "_" + mod.getNombre_Puesto() + "_" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.A4.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM area where Nombre_Area = ?");
            ps.setString(1, mod.getNombre_Area());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                doc.add(new Paragraph("LBU Operativo"));
                doc.add(new Paragraph("Área: " + rs.getString("Nombre_Area")));
                doc.add(new Paragraph("Fecha: " + FechaS));
                doc.add(new Paragraph("\n"));

                PdfPTable tablaT = new PdfPTable(new float[]{0.5F, 0.5F, 0.5F, 0.5F, 0.5F});
                tablaT.setWidthPercentage(100);

                tablaT.addCell(new Phrase("A", font));
                tablaT.addCell(new Phrase("B", font));
                tablaT.addCell(new Phrase("C", font));
                tablaT.addCell(new Phrase("D", font));
                tablaT.addCell(new Phrase("LV", font));

                PreparedStatement ps1 = con.prepareStatement("SELECT * FROM view_lbu_puesto where Area = ? and Nombre_Puesto = ?");
                ps1.setString(1, mod.getNombre_Area());
                ps1.setString(2, mod.getNombre_Puesto());
                ResultSet rs1 = ps1.executeQuery();

                while (rs1.next()) {
                    PdfPTable tablaPuesto = tablaPuesto(font, rs1);
                    PdfPTable tablaA = tablaTrabajador(font, "A");

                    ResultSet rsA = datosTrabajador("A", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsA.next()) {
                        tablaA.addCell(new Phrase(rsA.getString("Folio_Trabajador"), font));
                        tablaA.addCell(new Phrase(rsA.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaB = tablaTrabajador(font, "B");
                    ResultSet rsB = datosTrabajador("B", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsB.next()) {
                        tablaB.addCell(new Phrase(rsB.getString("Folio_Trabajador"), font));
                        tablaB.addCell(new Phrase(rsB.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaC = tablaTrabajador(font, "C");
                    ResultSet rsC = datosTrabajador("C", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsC.next()) {
                        tablaC.addCell(new Phrase(rsC.getString("Folio_Trabajador"), font));
                        tablaC.addCell(new Phrase(rsC.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaD = tablaTrabajador(font, "D");
                    ResultSet rsD = datosTrabajador("D", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsD.next()) {
                        tablaD.addCell(new Phrase(rsD.getString("Folio_Trabajador"), font));
                        tablaD.addCell(new Phrase(rsD.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaLV = tablaTrabajador(font, "LV");
                    ResultSet rsLV = datosTrabajador("LV", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsLV.next()) {
                        tablaLV.addCell(new Phrase(rsLV.getString("Folio_Trabajador"), font));
                        tablaLV.addCell(new Phrase(rsLV.getString("Nombre_Trabajador"), font));
                    }

                    doc.add(tablaPuesto);
                    if (tablaA.getRows().size() > 2) {
                        doc.add(tablaA);
                    }
                    if (tablaB.getRows().size() > 2) {
                        doc.add(tablaB);
                    }
                    if (tablaC.getRows().size() > 2) {
                        doc.add(tablaC);
                    }
                    if (tablaD.getRows().size() > 2) {
                        doc.add(tablaD);
                    }
                    if (tablaLV.getRows().size() > 2) {
                        doc.add(tablaLV);
                    }
                }
                doc.newPage();
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado");
            return true;
        } catch (DocumentException | FileNotFoundException e) {
            System.err.println(e);
            return false;
        }
    }

    public static boolean LBUOperativoTurno(LBU mod) throws SQLException {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        Connection con = conn.getConnection();

        try {
            PdfWriter.getInstance(doc, new FileOutputStream(
                    "//sum-yec-san/Publico/Capacitacion/Benjamin/LBU_Operativo_"
                    + mod.getNombre_Area() + "_" + mod.getNombre_Turno() + "_" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.A4.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM area where Nombre_Area = ?");
            ps.setString(1, mod.getNombre_Area());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                doc.add(new Paragraph("LBU Operativo"));
                doc.add(new Paragraph("Área: " + rs.getString("Nombre_Area")));
                doc.add(new Paragraph("Fecha: " + FechaS));
                doc.add(new Paragraph("\n"));

                PdfPTable tablaT = new PdfPTable(new float[]{0.5F, 0.5F, 0.5F, 0.5F, 0.5F});
                tablaT.setWidthPercentage(100);

                tablaT.addCell(new Phrase("A", font));
                tablaT.addCell(new Phrase("B", font));
                tablaT.addCell(new Phrase("C", font));
                tablaT.addCell(new Phrase("D", font));
                tablaT.addCell(new Phrase("LV", font));

                PreparedStatement ps1 = con.prepareStatement("SELECT * FROM view_lbu_puesto where Area = ?");
                ps1.setString(1, mod.getNombre_Area());

                ResultSet rs1 = ps1.executeQuery();

                while (rs1.next()) {
                    PdfPTable tablaPuesto = tablaPuesto(font, rs1);
                    PdfPTable tablaA = tablaTrabajador(font, "A");

                    ResultSet rsA = datosTrabajador("A", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsA.next()) {
                        tablaA.addCell(new Phrase(rsA.getString("Folio_Trabajador"), font));
                        tablaA.addCell(new Phrase(rsA.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaB = tablaTrabajador(font, "B");
                    ResultSet rsB = datosTrabajador("B", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsB.next()) {
                        tablaB.addCell(new Phrase(rsB.getString("Folio_Trabajador"), font));
                        tablaB.addCell(new Phrase(rsB.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaC = tablaTrabajador(font, "C");
                    ResultSet rsC = datosTrabajador("C", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsC.next()) {
                        tablaC.addCell(new Phrase(rsC.getString("Folio_Trabajador"), font));
                        tablaC.addCell(new Phrase(rsC.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaD = tablaTrabajador(font, "D");
                    ResultSet rsD = datosTrabajador("D", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsD.next()) {
                        tablaD.addCell(new Phrase(rsD.getString("Folio_Trabajador"), font));
                        tablaD.addCell(new Phrase(rsD.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaLV = tablaTrabajador(font, "LV");
                    ResultSet rsLV = datosTrabajador("LV", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsLV.next()) {
                        tablaLV.addCell(new Phrase(rsLV.getString("Folio_Trabajador"), font));
                        tablaLV.addCell(new Phrase(rsLV.getString("Nombre_Trabajador"), font));
                    }

                    doc.add(tablaPuesto);
                    if (tablaA.getRows().size() > 2 && mod.getNombre_Turno().equals("A")) {
                        doc.add(tablaA);
                    }
                    if (tablaB.getRows().size() > 2 && mod.getNombre_Turno().equals("B")) {
                        doc.add(tablaB);
                    }
                    if (tablaC.getRows().size() > 2 && mod.getNombre_Turno().equals("C")) {
                        doc.add(tablaC);
                    }
                    if (tablaD.getRows().size() > 2 && mod.getNombre_Turno().equals("D")) {
                        doc.add(tablaD);
                    }
                    if (tablaLV.getRows().size() > 2 && mod.getNombre_Turno().equals("LV")) {
                        doc.add(tablaLV);
                    }
                }
                doc.newPage();
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado");
            return true;
        } catch (DocumentException | FileNotFoundException e) {
            System.err.println(e);
            return false;
        }
    }

    public static boolean LBUOperativoSelecto(LBU mod) throws SQLException {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        Connection con = conn.getConnection();

        try {
            PdfWriter.getInstance(doc, new FileOutputStream(
                    "//sum-yec-san/Publico/Capacitacion/Benjamin/LBU_Operativo_"
                    + mod.getNombre_Area() + "_" + mod.getNombre_Puesto()+ "_" 
                            + mod.getNombre_Turno()+ "_" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.A4.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM area where Nombre_Area = ?");
            ps.setString(1, mod.getNombre_Area());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                doc.add(new Paragraph("LBU Operativo"));
                doc.add(new Paragraph("Área: " + rs.getString("Nombre_Area")));
                doc.add(new Paragraph("Fecha: " + FechaS));
                doc.add(new Paragraph("\n"));

                PdfPTable tablaT = new PdfPTable(new float[]{0.5F, 0.5F, 0.5F, 0.5F, 0.5F});
                tablaT.setWidthPercentage(100);

                tablaT.addCell(new Phrase("A", font));
                tablaT.addCell(new Phrase("B", font));
                tablaT.addCell(new Phrase("C", font));
                tablaT.addCell(new Phrase("D", font));
                tablaT.addCell(new Phrase("LV", font));

                PreparedStatement ps1 = con.prepareStatement("SELECT * FROM view_lbu_puesto where Area = ? and Nombre_Puesto = ?");
                ps1.setString(1, mod.getNombre_Area());
                ps1.setString(2, mod.getNombre_Puesto());

                ResultSet rs1 = ps1.executeQuery();

                while (rs1.next()) {
                    PdfPTable tablaPuesto = tablaPuesto(font, rs1);
                    PdfPTable tablaA = tablaTrabajador(font, "A");

                    ResultSet rsA = datosTrabajador("A", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsA.next()) {
                        tablaA.addCell(new Phrase(rsA.getString("Folio_Trabajador"), font));
                        tablaA.addCell(new Phrase(rsA.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaB = tablaTrabajador(font, "B");
                    ResultSet rsB = datosTrabajador("B", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsB.next()) {
                        tablaB.addCell(new Phrase(rsB.getString("Folio_Trabajador"), font));
                        tablaB.addCell(new Phrase(rsB.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaC = tablaTrabajador(font, "C");
                    ResultSet rsC = datosTrabajador("C", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsC.next()) {
                        tablaC.addCell(new Phrase(rsC.getString("Folio_Trabajador"), font));
                        tablaC.addCell(new Phrase(rsC.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaD = tablaTrabajador(font, "D");
                    ResultSet rsD = datosTrabajador("D", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsD.next()) {
                        tablaD.addCell(new Phrase(rsD.getString("Folio_Trabajador"), font));
                        tablaD.addCell(new Phrase(rsD.getString("Nombre_Trabajador"), font));
                    }

                    PdfPTable tablaLV = tablaTrabajador(font, "LV");
                    ResultSet rsLV = datosTrabajador("LV", rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsLV.next()) {
                        tablaLV.addCell(new Phrase(rsLV.getString("Folio_Trabajador"), font));
                        tablaLV.addCell(new Phrase(rsLV.getString("Nombre_Trabajador"), font));
                    }

                    doc.add(tablaPuesto);
                    if (tablaA.getRows().size() > 2 && mod.getNombre_Turno().equals("A")) {
                        doc.add(tablaA);
                    }
                    if (tablaB.getRows().size() > 2 && mod.getNombre_Turno().equals("B")) {
                        doc.add(tablaB);
                    }
                    if (tablaC.getRows().size() > 2 && mod.getNombre_Turno().equals("C")) {
                        doc.add(tablaC);
                    }
                    if (tablaD.getRows().size() > 2 && mod.getNombre_Turno().equals("D")) {
                        doc.add(tablaD);
                    }
                    if (tablaLV.getRows().size() > 2 && mod.getNombre_Turno().equals("LV")) {
                        doc.add(tablaLV);
                    }
                }
                doc.newPage();
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado");
            return true;
        } catch (DocumentException | FileNotFoundException e) {
            System.err.println(e);
            return false;
        }
    }

    public static PdfPTable tablaTrabajador(Font font, String turno) {
        PdfPTable tabla = new PdfPTable(new float[]{0.5F, 1F});
        tabla.setWidthPercentage(100);
        PdfPCell celda = new PdfPCell(new Phrase("Turno " + turno, font));
        celda.setHorizontalAlignment(Element.ALIGN_CENTER);
        celda.setColspan(2);
        tabla.addCell(celda);
        tabla.addCell(new Phrase("Folio", font));
        tabla.addCell(new Phrase("Nombre", font));
        return tabla;
    }

    public static PreparedStatement datosTrabajador(String turno, String puesto, Connection con) throws SQLException {
        String query = "SELECT Folio_Trabajador, Nombre_Trabajador "
                + "FROM view_Trabajador "
                + "WHERE nombre_turno = ? AND Nombre_Puesto = ? AND Folio_Trabajador IS NOT NULL AND Nombre_Trabajador IS NOT NULL";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, turno);
        ps.setString(2, puesto);
        return ps;
    }

    public static PdfPTable tablaPuesto(Font font, ResultSet rs1) throws SQLException {
        PdfPTable tablaPuesto = new PdfPTable(new float[]{2F, 0.5F, 0.5F, 0.5F, 0.5F, 0.5F, 0.5F, 0.5F, 0.5F});
        tablaPuesto.setWidthPercentage(100);
        Font font1 = new Font();
        font1.setStyle(Font.BOLD);
        font1.setSize(9);
        PdfPCell cell = new PdfPCell(new Phrase("Puesto", font1));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaPuesto.addCell(cell);
        cell = new PdfPCell(new Phrase("Propuesto", font1));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaPuesto.addCell(cell);
        cell = new PdfPCell(new Phrase("Diferencia", font1));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaPuesto.addCell(cell);
        cell = new PdfPCell(new Phrase("Plantilla", font1));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaPuesto.addCell(cell);
        cell = new PdfPCell(new Phrase("A", font1));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaPuesto.addCell(cell);
        cell = new PdfPCell(new Phrase("B", font1));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaPuesto.addCell(cell);
        cell = new PdfPCell(new Phrase("C", font1));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaPuesto.addCell(cell);
        cell = new PdfPCell(new Phrase("D", font1));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaPuesto.addCell(cell);
        cell = new PdfPCell(new Phrase("LV", font1));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaPuesto.addCell(cell);
        tablaPuesto.addCell(new Phrase(rs1.getString("Nombre_Puesto"), font));
        tablaPuesto.addCell(new Phrase(rs1.getString("Propuesto"), font));
        tablaPuesto.addCell(new Phrase(rs1.getString("Diferencia"), font));
        tablaPuesto.addCell(new Phrase(rs1.getString("Plantilla"), font));
        tablaPuesto.addCell(new Phrase(rs1.getString("A"), font));
        tablaPuesto.addCell(new Phrase(rs1.getString("B"), font));
        tablaPuesto.addCell(new Phrase(rs1.getString("C"), font));
        tablaPuesto.addCell(new Phrase(rs1.getString("D"), font));
        tablaPuesto.addCell(new Phrase(rs1.getString("LV"), font));
        return tablaPuesto;
    }
}
