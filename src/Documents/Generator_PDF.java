package Documents;

import Funtions.CbBoxFuctions;
import Funtions.DateTools;
import Model.Conexion;
import Model.LBU;
import Model.Trabajador;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfContentByte;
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
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class Generator_PDF extends Conexion {

    private static int cont = 0;
    private static final Conexion conn = new Conexion();

    public static boolean Nuevos_Trabajadores(Trabajador mod) throws ParseException {
        Document doc = new Document();
        String fecha = String.valueOf(mod.getFecha_Antiguedad());
        String fecha1 = DateTools.StringtoMySQL(fecha);
        String fecha2 = DateTools.StringtoDoc(fecha);

        try {
            PdfWriter.getInstance(doc,
                    new FileOutputStream("//sum-yec-san/Publico/Capacitacion/ListaPersonalNuevo" + fecha2 + ".pdf"));
            doc.setPageSize(PageSize.LETTER.rotate());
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

    public static boolean Bajas_Trabajadores(LocalDate fechaMoth) throws ParseException {
        Document doc = new Document();
        String fecha = DateTools.DateLocaltoString(fechaMoth.toString());
        Connection con = conn.getConnection();

        try {
            PdfWriter.getInstance(doc,
                    new FileOutputStream("//sum-yec-san/Publico/Capacitacion/ListaBajasTrabajadores_" + fecha + ".pdf"));
            doc.setPageSize(PageSize.LETTER.rotate());
            doc.setMargins(65, 50, 50, 50);
            doc.open();

            float[] relativeWidths = {1F, 2F, 0.8F, 1F, 1F, 1F, 1F, 1F, 1F, 1F, 1F};
            PdfPTable tabla = new PdfPTable(relativeWidths);
            tabla.setWidthPercentage(100);
            Font font = new Font();
            font.setSize(9);

            doc.add(new Paragraph("LISTA DE BAJAS DEL MES DE "+DateTools.obtenerNombreMes( fechaMoth.getMonthValue()).toUpperCase()));
            doc.add(new Paragraph("\n"));

            PreparedStatement ps = con.prepareStatement("SELECT * FROM view_bajas "
                    + "WHERE MONTH(Fecha_Baja) = " + fechaMoth.getMonthValue() + " AND YEAR(Fecha_Baja) =" + fechaMoth.getYear());
            ResultSet rs = ps.executeQuery();

            PdfPTable TeBajas = Desing_PDF.encabezadoBajas(font);
            doc.add(TeBajas);
            
            while (rs.next()) {
                PdfPTable tablaBajas = Desing_PDF.tablaBajas(font, rs);   
                doc.add(tablaBajas);
            }
            doc.close();
            return true;
        } catch (DocumentException | FileNotFoundException | SQLException e) {
            Logger.getLogger(Generator_PDF.class.getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }

    public static boolean LBUGeneral() {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        try (Connection con = conn.getConnection()) {
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("//sum-yec-san/Publico/Capacitacion/LBU_Operativo" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.LETTER.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);
            Font font1 = new Font();
            font1.setSize(8);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM area");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                doc.add(new Paragraph("LBU Operativo, Área: " + rs.getString("Nombre_Area")));
                doc.add(new Paragraph("Fecha: " + FechaS));
                doc.add(new Paragraph("\n"));

                PreparedStatement ps1 = con.prepareStatement("SELECT * FROM view_lbu_puesto where Area = '" + rs.getString("Nombre_Area") + "'");
                ResultSet rs1 = ps1.executeQuery();
                while (rs1.next()) {
                    PdfPTable tablaPuesto = Desing_PDF.tablaPuesto(font, rs1);
                    doc.add(tablaPuesto);
                    if (rs1.getInt("Plantilla") > 0) {
                        doc.add(Desing_PDF.encabezadoTrabajador());

                        for (String workerType : Arrays.asList("A", "B", "C", "D", "LV")) {
                            PdfPTable tablaTrabajador = Desing_PDF.tablaTrabajador(workerType);
                            ResultSet datosTrabajadorRs = Desing_PDF.datosTrabajador(workerType, rs1.getString("Nombre_Puesto"), con).executeQuery();

                            while (datosTrabajadorRs.next()) {
                                tablaTrabajador.addCell(new Phrase(datosTrabajadorRs.getString("Folio_Trabajador"), font));
                                tablaTrabajador.addCell(new Phrase(datosTrabajadorRs.getString("Nombre_Trabajador"), font));
                                tablaTrabajador.addCell(new Phrase(workerType, font));
                            }
                            doc.add(tablaTrabajador);
                        }
                    }
                    PageNumber(writer, doc);
                }
                if (!(rs.getString("Nombre_Area")).equals("CAPACITACIÓN")) {
                    doc.newPage();
                } else {
                    doc.add(new Paragraph("\n"));
                    PdfPTable tablaSt = Desing_PDF.encabezadoSupervisorTotal();
                    doc.add(tablaSt);
                    PreparedStatement ps2 = con.prepareStatement("SELECT * FROM sistema_capacitacion.view_lbu_total");
                    ResultSet rs2 = ps2.executeQuery();

                    if (rs2.next()) {
                        PdfPTable tablaEt = Desing_PDF.tablaSupervisoresTotal(font, rs2);
                        doc.add(tablaEt);
                    }
                }
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado Correctamente");
            return true;
        } catch (DocumentException | FileNotFoundException | SQLException e) {
            Logger.getLogger(Generator_PDF.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
    }

    public static boolean LBUOperativoArea(LBU mod) {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        Connection con = conn.getConnection();

        try {
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(
                    "//sum-yec-san/Publico/Capacitacion/LBU_Operativo_" + mod.getNombre_Area() + "_" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.LETTER.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);
            Font font1 = new Font();
            font1.setSize(8);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM area where Nombre_Area = ?");
            ps.setString(1, mod.getNombre_Area());
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                doc.add(new Paragraph("LBU Operativo, Área: " + rs.getString("Nombre_Area")));
                doc.add(new Paragraph("Fecha: " + FechaS));
                doc.add(new Paragraph("\n"));

                PreparedStatement ps1 = con.prepareStatement("SELECT * FROM view_lbu_puesto where Area = ?");
                ps1.setString(1, rs.getString("Nombre_Area"));
                ResultSet rs1 = ps1.executeQuery();

                while (rs1.next()) {
                    PdfPTable tablaPuesto = Desing_PDF.tablaPuesto(font, rs1);
                    doc.add(tablaPuesto);
                    if (rs1.getInt("Plantilla") > 0) {
                        doc.add(Desing_PDF.encabezadoTrabajador());

                        for (String workerType : Arrays.asList("A", "B", "C", "D", "LV")) {
                            PdfPTable tablaTrabajador = Desing_PDF.tablaTrabajador(workerType);
                            ResultSet datosTrabajadorRs = Desing_PDF.datosTrabajador(workerType, rs1.getString("Nombre_Puesto"), con).executeQuery();

                            while (datosTrabajadorRs.next()) {
                                tablaTrabajador.addCell(new Phrase(datosTrabajadorRs.getString("Folio_Trabajador"), font));
                                tablaTrabajador.addCell(new Phrase(datosTrabajadorRs.getString("Nombre_Trabajador"), font));
                                tablaTrabajador.addCell(new Phrase(workerType, font));
                            }
                            doc.add(tablaTrabajador);
                        }
                    }
                    PageNumber(writer, doc);
                }
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado");
            return true;
        } catch (DocumentException | FileNotFoundException e) {
            System.err.println(e);
            return false;
        } catch (SQLException ex) {
            Logger.getLogger(Generator_PDF.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public static boolean LBUOperativoPuesto(LBU mod) {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        Connection con = conn.getConnection();

        try {
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(
                    "//sum-yec-san/Publico/Capacitacion/LBU_Operativo_"
                    + mod.getNombre_Area() + "_" + mod.getNombre_Puesto() + "_" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.LETTER.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);
            Font font1 = new Font();
            font1.setSize(8);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM area where Nombre_Area = ?");
            ps.setString(1, mod.getNombre_Area());
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                doc.add(new Paragraph("LBU Operativo, Área: " + rs.getString("Nombre_Area")));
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

                if (rs1.next()) {
                    PdfPTable tablaPuesto = Desing_PDF.tablaPuesto(font, rs1);
                    doc.add(tablaPuesto);
                    if (rs1.getInt("Plantilla") > 0) {
                        doc.add(Desing_PDF.encabezadoTrabajador());

                        for (String workerType : Arrays.asList("A", "B", "C", "D", "LV")) {
                            PdfPTable tablaTrabajador = Desing_PDF.tablaTrabajador(workerType);
                            ResultSet datosTrabajadorRs = Desing_PDF.datosTrabajador(workerType, rs1.getString("Nombre_Puesto"), con).executeQuery();

                            while (datosTrabajadorRs.next()) {
                                tablaTrabajador.addCell(new Phrase(datosTrabajadorRs.getString("Folio_Trabajador"), font));
                                tablaTrabajador.addCell(new Phrase(datosTrabajadorRs.getString("Nombre_Trabajador"), font));
                                tablaTrabajador.addCell(new Phrase(workerType, font));
                            }
                            doc.add(tablaTrabajador);
                        }
                    }
                    PageNumber(writer, doc);
                }
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado");
            return true;
        } catch (DocumentException | FileNotFoundException e) {
            System.err.println(e);
            return false;
        } catch (SQLException ex) {
            Logger.getLogger(Generator_PDF.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public static boolean LBUOperativoTurno(LBU mod) {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        Connection con = conn.getConnection();

        try {
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(
                    "//sum-yec-san/Publico/Capacitacion/LBU_Operativo_"
                    + mod.getNombre_Area() + "_" + mod.getNombre_Turno() + "_" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.LETTER.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);
            Font font1 = new Font();
            font1.setSize(8);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM area where Nombre_Area = ?");
            ps.setString(1, mod.getNombre_Area());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                doc.add(new Paragraph("LBU Operativo, Área: " + rs.getString("Nombre_Area") + " Turno: " + mod.getNombre_Turno()));
                doc.add(new Paragraph("Fecha: " + FechaS));
                doc.add(new Paragraph("\n"));

                int idTurno = Integer.parseInt(CbBoxFuctions.Capturar("turno", "idTurno", "Nombre_Turno", mod.getNombre_Turno()));
                PreparedStatement psV = con.prepareStatement("SET @id_turno:=?");
                psV.setInt(1, idTurno);
                psV.executeUpdate();

                PreparedStatement ps1 = con.prepareStatement("SELECT * FROM sistema_capacitacion.view_lbu_puesto_turno WHERE Area = ?");
                ps1.setString(1, mod.getNombre_Area());
                ResultSet rs1 = ps1.executeQuery();

                while (rs1.next()) {
                    PdfPTable tablaPuestoTurno = Desing_PDF.tablaPuestoTurno(font, rs1);
                    PdfPTable tablaE = Desing_PDF.encabezadoTrabajadorTurno();
                    String turno = mod.getNombre_Turno();
                    PdfPTable tablaA = Desing_PDF.tablaTrabajadorTurno(turno);
                    ResultSet rsA = Desing_PDF.datosTrabajador(turno, rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsA.next()) {
                        tablaA.addCell(new Phrase(rsA.getString("Folio_Trabajador"), font1));
                        tablaA.addCell(new Phrase(rsA.getString("Nombre_Trabajador"), font1));
                    }
                    doc.add(tablaPuestoTurno);
                    if (rs1.getInt("Plantilla") > 0) {
                        doc.add(tablaE);
                        doc.add(tablaA);
                    }
                    PageNumber(writer, doc);

                }
                doc.add(new Paragraph("\n"));

                PreparedStatement psA = con.prepareStatement("SET @nombre_area:=?");
                psA.setString(1, mod.getNombre_Area());
                psA.executeUpdate();

                PreparedStatement ps2 = con.prepareStatement("SELECT * FROM sistema_capacitacion.view_lbu_puesto_turno_total");
                ResultSet rs2 = ps2.executeQuery();

                if (rs2.next()) {
                    PdfPTable tablaPuestoTurnoTotal = Desing_PDF.tablaPuestoTurnoTotal(font, rs2);
                    doc.add(tablaPuestoTurnoTotal);
                }
                doc.newPage();
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado");
            return true;
        } catch (DocumentException | FileNotFoundException ex) {
            System.err.println(ex);
            return false;
        } catch (SQLException ex) {
            Logger.getLogger(Generator_PDF.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public static boolean LBUOperativoSelecto(LBU mod) {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        Connection con = conn.getConnection();

        try {
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(
                    "//sum-yec-san/Publico/Capacitacion/LBU_Operativo_"
                    + mod.getNombre_Area() + "_" + mod.getNombre_Turno() + "_" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.LETTER.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);
            Font font1 = new Font();
            font1.setSize(8);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM area where Nombre_Area = ?");
            ps.setString(1, mod.getNombre_Area());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                doc.add(new Paragraph("LBU Operativo, Área: " + rs.getString("Nombre_Area")));
                doc.add(new Paragraph("Fecha: " + FechaS));
                doc.add(new Paragraph("\n"));

                PdfPTable tablaT = new PdfPTable(new float[]{0.5F, 0.5F, 0.5F, 0.5F, 0.5F});
                tablaT.setWidthPercentage(100);

                tablaT.addCell(new Phrase("A", font));
                tablaT.addCell(new Phrase("B", font));
                tablaT.addCell(new Phrase("C", font));
                tablaT.addCell(new Phrase("D", font));
                tablaT.addCell(new Phrase("LV", font));

                PreparedStatement ps1 = con.prepareStatement("SELECT * FROM view_lbu_puesto where Area = ? AND Nombre_Puesto = ?");
                ps1.setString(1, mod.getNombre_Area());
                ps1.setString(2, mod.getNombre_Puesto());
                ResultSet rs1 = ps1.executeQuery();

                while (rs1.next()) {
                    PdfPTable tablaPuesto = Desing_PDF.tablaPuesto(font, rs1);
                    PdfPTable tablaE = Desing_PDF.encabezadoTrabajador();
                    String turno = mod.getNombre_Turno();
                    switch (turno) {
                        case "A":
                            PdfPTable tablaA = Desing_PDF.tablaTrabajador("A");
                            ResultSet rsA = Desing_PDF.datosTrabajador("A", rs1.getString("Nombre_Puesto"), con).executeQuery();
                            while (rsA.next()) {
                                tablaA.addCell(new Phrase(rsA.getString("Folio_Trabajador"), font1));
                                tablaA.addCell(new Phrase(rsA.getString("Nombre_Trabajador"), font1));
                                tablaA.addCell(new Phrase("A", font1));
                            }
                            doc.add(tablaPuesto);
                            doc.add(tablaE);
                            doc.add(tablaA);
                            PageNumber(writer, doc);
                            break;

                        case "B":
                            PdfPTable tablaB = Desing_PDF.tablaTrabajador("B");
                            ResultSet rsB = Desing_PDF.datosTrabajador("B", rs1.getString("Nombre_Puesto"), con).executeQuery();
                            while (rsB.next()) {
                                tablaB.addCell(new Phrase(rsB.getString("Folio_Trabajador"), font1));
                                tablaB.addCell(new Phrase(rsB.getString("Nombre_Trabajador"), font1));
                                tablaB.addCell(new Phrase("B", font1));
                            }
                            doc.add(tablaPuesto);
                            doc.add(tablaE);
                            doc.add(tablaB);
                            PageNumber(writer, doc);
                            break;

                        case "C":
                            PdfPTable tablaC = Desing_PDF.tablaTrabajador("C");
                            ResultSet rsC = Desing_PDF.datosTrabajador("C", rs1.getString("Nombre_Puesto"), con).executeQuery();
                            while (rsC.next()) {
                                tablaC.addCell(new Phrase(rsC.getString("Folio_Trabajador"), font1));
                                tablaC.addCell(new Phrase(rsC.getString("Nombre_Trabajador"), font1));
                                tablaC.addCell(new Phrase("C", font1));
                            }
                            doc.add(tablaPuesto);
                            doc.add(tablaE);
                            doc.add(tablaC);
                            PageNumber(writer, doc);
                            break;
                        case "D":
                            PdfPTable tablaD = Desing_PDF.tablaTrabajador("D");
                            ResultSet rsD = Desing_PDF.datosTrabajador("D", rs1.getString("Nombre_Puesto"), con).executeQuery();
                            while (rsD.next()) {
                                tablaD.addCell(new Phrase(rsD.getString("Folio_Trabajador"), font1));
                                tablaD.addCell(new Phrase(rsD.getString("Nombre_Trabajador"), font1));
                                tablaD.addCell(new Phrase("D", font1));
                            }
                            doc.add(tablaPuesto);
                            doc.add(tablaE);
                            doc.add(tablaD);
                            PageNumber(writer, doc);
                            break;
                        case "LV":
                            PdfPTable tablaLV = Desing_PDF.tablaTrabajador("LV");
                            ResultSet rsLV = Desing_PDF.datosTrabajador("LV", rs1.getString("Nombre_Puesto"), con).executeQuery();
                            while (rsLV.next()) {
                                tablaLV.addCell(new Phrase(rsLV.getString("Folio_Trabajador"), font1));
                                tablaLV.addCell(new Phrase(rsLV.getString("Nombre_Trabajador"), font1));
                                tablaLV.addCell(new Phrase("LV", font1));
                            }
                            doc.add(tablaPuesto);
                            doc.add(tablaE);
                            doc.add(tablaLV);
                            PageNumber(writer, doc);
                            break;
                        default:
                            break;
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
        } catch (SQLException ex) {
            Logger.getLogger(Generator_PDF.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public static boolean LBUOperativoSupervisor(LBU mod) {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        Connection con = conn.getConnection();

        try {
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(
                    "//sum-yec-san/Publico/Capacitacion/LBU_Operativo_"
                    + mod.getNombre_Supervisor() + "_" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.LETTER.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);
            Font font1 = new Font();
            font1.setSize(8);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM sistema_capacitacion.view_supervisor where Nombre_Supervisor = ?");
            ps.setString(1, mod.getNombre_Supervisor());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                doc.add(new Paragraph("LBU Operativo Supervisor: " + rs.getString("Nombre_Supervisor") + " Área: " + rs.getString("Nombre_Area") + " Turno: " + rs.getString("Nombre_Turno")));
                doc.add(new Paragraph("Fecha: " + FechaS));
                doc.add(new Paragraph("\n"));

                int idTurno = rs.getInt("idTurno");
                PreparedStatement psV = con.prepareStatement("SET @id_turno:=?");
                psV.setInt(1, idTurno);
                psV.executeUpdate();

                PreparedStatement ps1 = con.prepareStatement("SELECT * FROM sistema_capacitacion.view_lbu_puesto_turno WHERE Area = ?");
                ps1.setString(1, rs.getString("Nombre_Area"));
                ResultSet rs1 = ps1.executeQuery();

                while (rs1.next()) {
                    PdfPTable tablaPuestoTurno = Desing_PDF.tablaPuestoTurno(font, rs1);
                    PdfPTable tablaE = Desing_PDF.encabezadoTrabajadorTurno();
                    String turno = rs.getString("Nombre_Turno");
                    PdfPTable tablaA = Desing_PDF.tablaTrabajadorTurno(turno);
                    ResultSet rsA = Desing_PDF.datosTrabajador(turno, rs1.getString("Nombre_Puesto"), con).executeQuery();
                    while (rsA.next()) {
                        tablaA.addCell(new Phrase(rsA.getString("Folio_Trabajador"), font1));
                        tablaA.addCell(new Phrase(rsA.getString("Nombre_Trabajador"), font1));
                    }
                    doc.add(tablaPuestoTurno);
                    if (rs1.getInt("Plantilla") > 0) {
                        doc.add(tablaE);
                        doc.add(tablaA);
                    }
                    PageNumber(writer, doc);

                }
                doc.add(new Paragraph("\n"));

                PreparedStatement psA = con.prepareStatement("SET @nombre_area:=?");
                psA.setString(1, rs.getString("Nombre_Area"));
                psA.executeUpdate();

                PreparedStatement ps2 = con.prepareStatement("SELECT * FROM sistema_capacitacion.view_lbu_puesto_turno_total");
                ResultSet rs2 = ps2.executeQuery();

                if (rs2.next()) {
                    PdfPTable tablaPuestoTurnoTotal = Desing_PDF.tablaPuestoTurnoTotal(font, rs2);
                    doc.add(tablaPuestoTurnoTotal);
                }
                doc.newPage();
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado");
            return true;
        } catch (DocumentException | FileNotFoundException ex) {
            System.err.println(ex);
            return false;
        } catch (SQLException ex) {
            Logger.getLogger(Generator_PDF.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public static boolean LBUResumenSupervisor(LBU mod) {
        Document doc = new Document();
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd-MM-yyyy");
        String FechaS = formatFecha.format(fecha);
        Connection con = conn.getConnection();

        try {
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(
                    "//sum-yec-san/Publico/Capacitacion/LBU_Operativo_Resumen_Supervisores_" + FechaS + ".pdf"));
            doc.setPageSize(PageSize.LETTER.rotate());
            doc.setMargins(20, 20, 20, 20);
            doc.open();

            Font font = new Font();
            font.setSize(9);
            Font font1 = new Font();
            font1.setSize(8);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM sistema_capacitacion.view_lbu_resumen");
            ResultSet rs = ps.executeQuery();

            doc.add(new Paragraph("LBU Operativo Resúmen de Supervisores"));
            doc.add(new Paragraph("Fecha: " + FechaS));
            doc.add(new Paragraph("\n"));

            PdfPTable tablaE = Desing_PDF.encabezadoSupervisor();
            doc.add(tablaE);
            while (rs.next()) {
                PdfPTable tableS = Desing_PDF.tablaSupervisoresResumen(font, rs);
                doc.add(tableS);
            }
            doc.add(new Paragraph("\n"));
            doc.add(new Paragraph("Resúmen de todas las Áreas:"));
            PdfPTable tablaSt = Desing_PDF.encabezadoSupervisorTotal();
            doc.add(tablaSt);

            PreparedStatement ps2 = con.prepareStatement("SELECT * FROM sistema_capacitacion.view_lbu_total");
            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                PdfPTable tablaEt = Desing_PDF.tablaSupervisoresTotal(font, rs2);
                doc.add(tablaEt);
            }
            doc.close();
            JOptionPane.showMessageDialog(null, "Archivo Creado");
            return true;
        } catch (DocumentException | FileNotFoundException ex) {
            System.err.println(ex);
            return false;
        } catch (SQLException ex) {
            Logger.getLogger(Generator_PDF.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public static void PageNumber(PdfWriter writer, Document document) {
        PdfContentByte cb = writer.getDirectContent();
        Phrase pageNumber = new Phrase("Página " + writer.getPageNumber());
        ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, pageNumber,
                (document.right() - document.left()) / 2 + document.leftMargin(), document.bottom() - 10, 0);
    }

}
