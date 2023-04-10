//Consultas SQL para la clase Trabajador
package Querys;

import Funtions.DateTools;
import Model.Trabajador;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ConsultasTrabajador extends Conexion {

    public int registros;

    //Funcion de Registro para Trabajadores
    public boolean registrar(Trabajador tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `trabajador`\n"
                + "(`Folio_Trabajador`,\n"
                + "`Nombre_Trabajador`,\n"
                + "`CURP_Trabajador`,\n"
                + "`RFC_Trabajador`,\n"
                + "`IMSS_Trabajador`,\n"
                + "`Fecha_Antiguedad`,\n"
                + "`puesto_area_idArea`,\n"
                + "`puesto_idPuesto`,\n"
                + "`turno_idTurno`,\n"
                + "`SalarioDiario_Trabajador`,\n"
                + "`Fecha_Cumpleaños`,\n"
                + "`Email_Trabajador`,\n"
                + "`Teléfono_Trabajador`,\n"
                + "`Comentario`)\n"
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getFolio_Trabajador());
            ps.setString(2, tbr.getNombre_Trabajador());
            ps.setString(3, tbr.getCURP_Trabajador());
            ps.setString(4, tbr.getRFC_Trabajador());
            ps.setString(5, tbr.getIMSS_Trabajador());
            ps.setString(6, DateTools.StringtoMySQL(tbr.getFecha_Antiguedad()));
            ps.setInt(7, tbr.getÁrea_Trabajador());
            ps.setInt(8, tbr.getPuesto_Trabajador());
            ps.setInt(9, tbr.getTurno_Trabajador());
            ps.setDouble(10, tbr.getSalarioDiario_Trabajador());
            ps.setString(11, DateTools.StringtoMySQL(tbr.getFecha_Cumpleaños()));
            ps.setString(12, tbr.getEmail_Trabajador());
            ps.setString(13, tbr.getTel_Trabajador());
            ps.setString(14, tbr.getComentario());
            ps.execute();
            return true;
        } catch (SQLException | ParseException ex) {
            Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return false;
    }

    //Funcion de Moficar para Trabajadores
    public boolean modificar(Trabajador tbr, String folio) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `sistema_capacitacion`.`trabajador`\n"
                + "SET\n"
                + "`Folio_Trabajador` = ?,\n"
                + "`Nombre_Trabajador` = ?,\n"
                + "`CURP_Trabajador` = ?,\n"
                + "`RFC_Trabajador` = ?,\n"
                + "`IMSS_Trabajador` = ?,\n"
                + "`Fecha_Antiguedad` = ?,\n"
                + "`puesto_area_idArea` = ?,\n"
                + "`puesto_idPuesto` = ?,\n"
                + "`turno_idTurno` = ?,\n"
                + "`SalarioDiario_Trabajador` = ?,\n"
                + "`Fecha_Cumpleaños` = ?,\n"
                + "`Email_Trabajador` = ?,\n"
                + "`Teléfono_Trabajador` = ?,\n"
                + "`Comentario` = ?\n"
                + "WHERE `Folio_Trabajador` = ?;";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getFolio_Trabajador());
            ps.setString(2, tbr.getNombre_Trabajador());
            ps.setString(3, tbr.getCURP_Trabajador());
            ps.setString(4, tbr.getRFC_Trabajador());
            ps.setString(5, tbr.getIMSS_Trabajador());
            ps.setString(6, DateTools.StringtoMySQL(tbr.getFecha_Antiguedad()));
            ps.setInt(7, tbr.getÁrea_Trabajador());
            ps.setInt(8, tbr.getPuesto_Trabajador());
            ps.setInt(9, tbr.getTurno_Trabajador());
            ps.setDouble(10, tbr.getSalarioDiario_Trabajador());
            ps.setString(11, DateTools.StringtoMySQL(tbr.getFecha_Cumpleaños()));
            ps.setString(12, tbr.getEmail_Trabajador());
            ps.setString(13, tbr.getTel_Trabajador());
            ps.setString(14, tbr.getComentario());
            ps.setString(15, folio);
            ps.execute();
            return true;
        } catch (SQLException | ParseException ex) {
            Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return false;
    }

    //Funcion de Eliminar para Trabajadores
    public boolean eliminar(Trabajador tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "DELETE FROM `sistema_capacitacion`.`trabajador`\n"
                + "WHERE `Folio_Trabajador` = ?;";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getFolio_Trabajador());
            ps.execute();
            return true;

        } catch (SQLException ex) {
            Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return false;
    }

    //Funcion de Registro para Trabajadores
    public boolean buscar(Trabajador tbr) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConnection();

        String sql = "SELECT * FROM view_trabajador WHERE Folio_Trabajador = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getFolio_Trabajador());
            rs = ps.executeQuery();

            if (rs.next()) {
                tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                tbr.setCURP_Trabajador(rs.getString("Curp_Trabajador"));
                tbr.setRFC_Trabajador(rs.getString("RFC_Trabajador"));
                tbr.setIMSS_Trabajador(rs.getString("IMSS_Trabajador"));
                tbr.setFecha_Antiguedad(DateTools.MySQLtoString(rs.getDate("Fecha_Antiguedad")));
                tbr.setNombre_Area(rs.getString("Nombre_Area"));
                tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(rs.getString("SalarioDiario_Trabajador")));
                tbr.setFecha_Cumpleaños(DateTools.MySQLtoString(rs.getDate("Fecha_Cumpleaños")));
                tbr.setEmail_Trabajador(rs.getString("Email_Trabajador"));
                tbr.setTel_Trabajador(rs.getString("Teléfono_Trabajador"));
                tbr.setComentario(rs.getString("Comentario"));
                return true;
            }
        } catch (SQLException | ParseException ex) {
            Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return false;
    }

    //Funcion de Moficar para Trabajadores
    public boolean modificarStatus(Trabajador tbr, String status) {
        PreparedStatement ps = null;
        Connection con = getConnection();
        try {

            String sql = "UPDATE `sistema_capacitacion`.`trabajador`\n"
                    + "SET Status_Trabajador = ? "
                    + "WHERE `Folio_Trabajador` = ?;";

            ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setString(2, tbr.getFolio_Trabajador());
            ps.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return false;
    }

    //Funcion de Registro para Trabajadores a travez de archivo Excel
    public boolean cargarExcel(String file, int option) {
        PreparedStatement ps;
        Connection con = getConnection();
        ResultSet rs = null;

        String sql = "INSERT INTO `trabajador`\n"
                + "(`Folio_Trabajador`,\n"
                + "`Nombre_Trabajador`,\n"
                + "`SalarioDiario_Trabajador`,\n"
                + "`Fecha_Antiguedad`,\n"
                + "`Fecha_Cumpleaños`,\n"
                + "`CURP_Trabajador`,\n"
                + "`RFC_Trabajador`,\n"
                + "`IMSS_Trabajador`,\n"
                + "`Email_Trabajador`,\n"
                + "`Teléfono_Trabajador`)\n"
                + "VALUES (?,?,?,?,?,?,?,?,?,?)";

        String consulta = "SELECT `trabajador`.`Folio_Trabajador`"
                + "FROM `trabajador` "
                + "WHERE `trabajador`.`Folio_Trabajador` = ?;";

        try {
            Sheet hoja = getWorkbook(file);
            int numFilas = hoja.getLastRowNum();

            for (int a = 3; a <= numFilas; a++) {
                Row fila = hoja.getRow(a);
                int folio = (int) fila.getCell(0).getNumericCellValue();
                System.out.println(folio);

                if (folio == 0) {
                    break;
                } else {
                    ps = con.prepareStatement(consulta);
                    ps.setInt(1, (int) fila.getCell(0).getNumericCellValue());
                    rs = ps.executeQuery();

                    if (rs.next()) {
                        if (option == JOptionPane.OK_OPTION) {
                            modificarExcel(folio, fila);
                        }
                    } else {
                        ps = con.prepareStatement(sql);
                        ps.setInt(1, (int) fila.getCell(0).getNumericCellValue());
                        ps.setString(2, fila.getCell(1).getStringCellValue());
                        ps.setString(3, cmbDec(fila.getCell(3)));
                        Cell celda1 = fila.getCell(6);
                        ps.setString(4, DateTools.ExceltoMySQLfromCell(celda1));
                        Cell celda2 = fila.getCell(7);
                        ps.setString(5, DateTools.ExceltoMySQLfromCell(celda2));
                        ps.setString(6, fila.getCell(8).getStringCellValue());
                        ps.setString(7, fila.getCell(11).getStringCellValue());
                        int celdaIMSS = (int) fila.getCell(12).getNumericCellValue();
                        ps.setString(8, String.valueOf(celdaIMSS));
                        ps.setString(9, fila.getCell(15).getStringCellValue());
                        Cell celdaTel = fila.getCell(16);
                        if (celdaTel.getCellTypeEnum() == CellType.NUMERIC) {
                            long longTel = (long) celdaTel.getNumericCellValue();
                            String tel = String.valueOf(longTel);
                            ps.setString(10, tel);
                        } else if (celdaTel.getCellTypeEnum() == CellType.STRING) {
                            String tel = celdaTel.getStringCellValue();
                            tel = tel.replaceAll("\\s+", "");
                            ps.setString(10, tel);
                        }
                        ps.execute();
                        registros++;
                    }
                }
            }
            return true;
        } catch (SQLException | ParseException ex) {
            Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return false;
    }

    public boolean modificarExcel(int folio, Row fila) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `sistema_capacitacion`.`trabajador`\n"
                + "SET\n"
                + "`Nombre_Trabajador` = ?,\n"
                + "`SalarioDiario_Trabajador` = ?,\n"
                + "`Fecha_Antiguedad` = ?,\n"
                + "`Fecha_Cumpleaños` = ?,\n"
                + "`CURP_Trabajador` = ?,\n"
                + "`RFC_Trabajador` = ?,\n"
                + "`IMSS_Trabajador` = ?,\n"
                + "`Email_Trabajador` = ?,\n"
                + "`Teléfono_Trabajador` = ?\n"
                + "WHERE `Folio_Trabajador` = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, fila.getCell(1).getStringCellValue());
            ps.setString(2, cmbDec(fila.getCell(3)));
            Cell celda1 = fila.getCell(6);
            ps.setString(3, DateTools.ExceltoMySQLfromCell(celda1));
            Cell celda2 = fila.getCell(7);
            ps.setString(4, DateTools.ExceltoMySQLfromCell(celda2));
            ps.setString(5, fila.getCell(8).getStringCellValue());
            ps.setString(6, fila.getCell(11).getStringCellValue());
            long celdaIMSS = (long) fila.getCell(12).getNumericCellValue();
            ps.setString(7, String.valueOf(celdaIMSS));
            ps.setString(8, fila.getCell(15).getStringCellValue());
            Cell celdaTel = fila.getCell(16);
            if (celdaTel.getCellTypeEnum() == CellType.NUMERIC) {
                long longTel = (long) celdaTel.getNumericCellValue();
                String tel = String.valueOf(longTel);
                ps.setString(9, tel);
            } else if (celdaTel.getCellTypeEnum() == CellType.STRING) {
                String tel = celdaTel.getStringCellValue();
                tel = tel.replaceAll("\\s+", "");
                ps.setString(9, tel);
            }
            ps.setInt(10, (int) fila.getCell(0).getNumericCellValue());
            ps.execute();
            return true;
        } catch (SQLException | ParseException ex) {
            Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return false;
    }

    //Metodo de coversión para cambiar los decimales
    private static String cmbDec(Cell cell) {
        if (cell.getCellTypeEnum() != CellType.NUMERIC) {
            return null;
        }
        DecimalFormat formato = new DecimalFormat("#.00");
        String a = formato.format(cell.getNumericCellValue());
        return a;
    }

    public static Sheet getWorkbook(String fileName) {
        try {
            File file = new File(fileName);
            String name = file.toString();
            Workbook workbook = WorkbookFactory.create(file);
            
            Sheet hoja = null;
            try (FileInputStream inputStream = new FileInputStream(name)) {
                if (fileName.toLowerCase().endsWith(".xlsx")) {
                    workbook = new XSSFWorkbook(inputStream);
                    hoja = workbook.getSheetAt(0);
                } else if (fileName.toLowerCase().endsWith(".xls")) {
                    workbook = new HSSFWorkbook(inputStream);
                    hoja = workbook.getSheetAt(0);
                }
            }
            return hoja;
        }   catch (IOException | InvalidFormatException | EncryptedDocumentException ex) {
            Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public String consultarStatus(String folio) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConnection();
        String sql = "SELECT * FROM view_trabajador WHERE Folio_Trabajador = ?";
        String status;

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, folio);
            rs = ps.executeQuery();

            if (rs.next()) {
                status = rs.getString("Status_Trabajador");
                return status;
            }
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return null;
    }

    //Funcion de Eliminar para Trabajadores
    public int contar() {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConnection();
        int trabajadores = 0;

        String sql = "SELECT COUNT(*) as Trabajadores\n"
                + "FROM trabajador;";

        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            if (rs.next()) {
                trabajadores = rs.getInt("Trabajadores");
                return trabajadores;
            }
            return trabajadores;

        } catch (SQLException ex) {
            Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return 0;
    }
}
