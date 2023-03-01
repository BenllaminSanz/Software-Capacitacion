//Consultas SQL para la clase Trabajador
package Model;

import Funtions.CargaDialog;
import Funtions.CbBoxFuctions;
import Funtions.DateTools;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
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
                + "(`Folio_Trabajador`, `Nombre_Trabajador`, `CURP_Trabajador`,\n"
                + "`RFC_Trabajador`, `Fecha_Antiguedad`, `puesto_area_idArea`,\n"
                + "`turno_idTurno`, `puesto_idPuesto`, `SalarioDiario_Trabajador`)\n"
                + "VALUES (?,?,?,?,?,?,?,?,?)";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getFolio_Trabajador());
            ps.setString(2, tbr.getNombre_Trabajador());
            ps.setString(3, tbr.getCURP_Trabajador());
            ps.setString(4, tbr.getRFC_Trabajador());
            try {
                ps.setString(5, DateTools.StringtoMySQL(tbr.getFecha_Antiguedad()));
            } catch (ParseException ex) {
                Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
            ps.setInt(6, tbr.getÁrea_Trabajador());
            ps.setInt(7, tbr.getTurno_Trabajador());
            ps.setInt(8, tbr.getPuesto_Trabajador());
            ps.setDouble(9, tbr.getSalarioDiario_Trabajador());
            ps.execute();
            return true;

        } catch (SQLException e) {
            System.err.println(e);
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }

    //Funcion de Moficar para Trabajadores
    public boolean modificar(Trabajador tbr, String folio) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `trabajador` SET "
                + "`Folio_Trabajador` = ?, "
                + "`Nombre_Trabajador` = ?, "
                + "`CURP_Trabajador` = ?,"
                + "`RFC_Trabajador` = ?,"
                + "`Fecha_Antiguedad` = ?,"
                + "`puesto_area_idArea` = ?,"
                + "`turno_idTurno` = ?,"
                + "`puesto_idPuesto` = ?,"
                + "`SalarioDiario_Trabajador` = ? "
                + "WHERE (`Folio_Trabajador` = ?)";

        try {
            ps = con.prepareStatement(sql);

            ps.setString(1, tbr.getFolio_Trabajador());
            ps.setString(2, tbr.getNombre_Trabajador());
            ps.setString(3, tbr.getCURP_Trabajador());
            ps.setString(4, tbr.getRFC_Trabajador());
            try {
                ps.setString(5, DateTools.StringtoMySQL(
                        tbr.getFecha_Antiguedad()));
            } catch (ParseException ex) {
                Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
            ps.setInt(6, tbr.getÁrea_Trabajador());
            ps.setInt(7, tbr.getTurno_Trabajador());
            ps.setInt(8, tbr.getPuesto_Trabajador());
            ps.setDouble(9, tbr.getSalarioDiario_Trabajador());
            ps.setString(10, folio);

            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }

    //Funcion de Eliminar para Trabajadores
    public boolean eliminar(Trabajador tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "DELETE FROM `trabajador` WHERE (`Folio_Trabajador` = ?)";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getFolio_Trabajador());
            ps.execute();
            return true;

        } catch (SQLException e) {
            System.err.println(e);
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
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
                try {
                    tbr.setFecha_Antiguedad(DateTools.MySQLtoString(
                            rs.getDate("Fecha_Antiguedad")));
                } catch (ParseException ex) {
                    Logger.getLogger(ConsultasTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
                tbr.setNombre_Area(rs.getString("Nombre_Area"));
                tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(
                        rs.getString("SalarioDiario_Trabajador")));
                return true;
            }
            return false;
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }

    //Funcion de Registro para Trabajadores a travez de archivo Excel
    public boolean cargarExcel(String file) throws IOException, SQLException, ParseException, InvalidFormatException {
        PreparedStatement ps;
        Connection con = getConnection();
        ResultSet rs = null;

        String sql = "INSERT INTO `trabajador`\n"
                + "(`Folio_Trabajador`, `Nombre_Trabajador`,`CURP_Trabajador`,\n"
                + "`RFC_Trabajador`,`IMSS_Trabajador`,`Fecha_Antiguedad`,\n"
                + "`SalarioDiario_Trabajador`,`Email_Trabajador`,`Teléfono_Trabajador`)\n"
                + "VALUES (?,?,?,?,?,?,?,?,?)";

        String consulta = "SELECT `trabajador`.`Folio_Trabajador`"
                + "FROM `trabajador` "
                + "WHERE `trabajador`.`Folio_Trabajador` = ?;";

        try {
            CargaDialog cargaDialog = new CargaDialog(null);
            cargaDialog.setVisible(true); // Muestra la ventana de diálogo
            
            Sheet hoja = getWorkbook(file);
            int numFilas = hoja.getLastRowNum();

            for (int a = 3; a <= numFilas; a++) {
                Row fila = hoja.getRow(a);
                String folio = String.valueOf(fila.getCell(0).getNumericCellValue());
                if ("0.0".equals(folio)) {
                    break;
                } else {

                    ps = con.prepareStatement(consulta);
                    ps.setInt(1, (int) fila.getCell(0).getNumericCellValue());
                    System.out.println(fila.getCell(0).getNumericCellValue());
                    rs = ps.executeQuery();

                    if (rs.next()) {
                        modificarExcel(folio, fila);
                    } else {
                        ps = con.prepareStatement(sql);
                        ps.setInt(1, (int) fila.getCell(0).getNumericCellValue());
                        ps.setString(2, fila.getCell(1).getStringCellValue());
                        ps.setString(3, fila.getCell(8).getStringCellValue());
                        ps.setString(4, fila.getCell(11).getStringCellValue());
                        ps.setInt(5, (int) fila.getCell(12).getNumericCellValue());
                        Cell celda1 = fila.getCell(5);
                        ps.setString(6, DateTools.ExceltoMySQLfromCell(celda1));
                        ps.setString(7, cmbDec(fila.getCell(3)));
                        ps.setString(8, fila.getCell(15).getStringCellValue());
                        ps.setString(9, fila.getCell(16).getStringCellValue());
                        ps.execute();
                        registros++;

                        int progreso = (a - 3) * 100 / (numFilas - 3);
                        cargaDialog.setMensaje("Cargando fila " + a + " de " + numFilas);
                        cargaDialog.setProgreso(progreso);
                    }
                }
            }
            return true;
        } catch (FileNotFoundException ex) {
            System.err.println(ex);
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }

    public boolean modificarExcel(String folio, Row fila) throws ParseException {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `trabajador` SET\n"
                + "`Nombre_Trabajador` = ?,`CURP_Trabajador` = ?,\n"
                + "`RFC_Trabajador` = ?,`IMSS_Trabajador` = ?,`Fecha_Antiguedad` = ?,\n"
                + "`SalarioDiario_Trabajador` = ?,`Email_Trabajador` = ?,`Teléfono_Trabajador` = ?\n"
                + "WHERE `Folio_Trabajador` = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, fila.getCell(1).getStringCellValue());
            ps.setString(2, fila.getCell(8).getStringCellValue());
            ps.setString(3, fila.getCell(11).getStringCellValue());
            ps.setInt(4, (int) fila.getCell(12).getNumericCellValue());
            Cell celda1 = fila.getCell(5);
            ps.setString(5, DateTools.ExceltoMySQLfromCell(celda1));
            ps.setString(6, cmbDec(fila.getCell(3)));
            ps.setString(7, fila.getCell(15).getStringCellValue());
            Cell celda = fila.getCell(16);
            if (celda != null) {
                switch (celda.getCellTypeEnum()) {
                    case NUMERIC:
                        ps.setInt(8, (int) fila.getCell(16).getNumericCellValue());
                        break;
                    case STRING:
                        ps.setString(8, fila.getCell(15).getStringCellValue());
                        break;
                    default:
                        ps.setString(8, "");
                        break;
                }
            }
            ps.setInt(9, (int) fila.getCell(0).getNumericCellValue());
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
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

    public static Sheet getWorkbook(String fileName) throws IOException, InvalidFormatException {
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
    }

    //Metodo Original
//    private static String cmbDec(Cell cell) {
//        DecimalFormat formato = new DecimalFormat("#.00");
//        String a = formato.format((double) cell.getNumericCellValue());
//        return a;
//    }
}
