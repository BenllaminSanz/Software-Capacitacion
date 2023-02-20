//Consultas SQL para la clase Trabajador
package Model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ConsultasTrabajador extends Conexion {

    //Funcion de Registro para Trabajadores
    //Funcional 16/01/2023
    public boolean registrar(Trabajador tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "insert into trabajador (Folio_Trabajador,Nombre_Trabajador,"
                + "CURP_Trabajador,RFC_Trabajador,Fecha_Antiguedad,Área_Trabajador,Turno_Trabajador,"
                + "Puesto_Trabajador,SalarioDiario_Trabajador) values (?,?,?,?,?,?,?,?,?)";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getFolio_Trabajador());
            ps.setString(2, tbr.getNombre_Trabajador());
            ps.setString(3, tbr.getCURP_Trabajador());
            ps.setString(4, tbr.getRFC_Trabajador());
            ps.setDate(5, tbr.getFecha_Antiguedad());
            ps.setString(6, tbr.getÁrea_Trabajador());
            ps.setString(7, tbr.getTurno_Trabajador());
            ps.setString(8, tbr.getPuesto_Trabajador());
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
    //Funcional 16/01/2023
    public boolean modificar(Trabajador tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "update trabajador set Nombre_Trabajador=?,CURP_Trabajador=?,"
                + "RFC_Trabajador=?,Fecha_Antiguedad=?,Área_Trabajador=?,Turno_Trabajador=?,"
                + "Puesto_Trabajador=?,SalarioDiario_Trabajador=? where Folio_Trabajador=?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getNombre_Trabajador());
            ps.setString(2, tbr.getCURP_Trabajador());
            ps.setString(3, tbr.getRFC_Trabajador());
            ps.setDate(4, tbr.getFecha_Antiguedad());
            ps.setString(5, tbr.getÁrea_Trabajador());
            ps.setString(6, tbr.getTurno_Trabajador());
            ps.setString(7, tbr.getPuesto_Trabajador());
            ps.setDouble(8, tbr.getSalarioDiario_Trabajador());
            ps.setString(9, tbr.getFolio_Trabajador());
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
    //Funcional 17/01/2023
    public boolean eliminar(Trabajador tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "delete from trabajador where Folio_Trabajador=?";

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
    //Funcional 16/01/2023
    public boolean buscar(Trabajador tbr) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConnection();

        String sql = "select*from trabajador where Folio_Trabajador=?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getFolio_Trabajador());
            rs = ps.executeQuery();

            if (rs.next()) {
                tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                tbr.setCURP_Trabajador(rs.getString("Curp_Trabajador"));
                tbr.setRFC_Trabajador(rs.getString("RFC_Trabajador"));
                tbr.setFecha_Antiguedad(rs.getDate("Fecha_Antiguedad"));
                tbr.setÁrea_Trabajador(rs.getString("Área_Trabajador"));
                tbr.setTurno_Trabajador(rs.getString("Turno_Trabajador"));
                tbr.setPuesto_Trabajador(rs.getString("Puesto_Trabajador"));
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

    //Funcion de Registro para Trabajadores a tarvez de archivo Excel
    //Funcional 18/01/2023
    public boolean Cargar() throws IOException, SQLException, ParseException {
        Conexion con = new Conexion();
        PreparedStatement ps;
        Connection conn = con.getConnection();

        String sql = "insert into trabajador (Folio_Trabajador,Nombre_Trabajador,"
                + "CURP_Trabajador,RFC_Trabajador,Fecha_Antiguedad,Área_Trabajador,Turno_Trabajador,"
                + "Puesto_Trabajador,SalarioDiario_Trabajador) values (?,?,?,?,?,?,?,?,?)";

        try {
            FileInputStream file = new FileInputStream(
                    new File("C:\\Users\\jesanchez\\Documents\\Prueba.xlsx"));

            XSSFWorkbook wb = new XSSFWorkbook(file);
            XSSFSheet hoja = wb.getSheetAt(0);

            int numFilas = hoja.getLastRowNum();

            //a inicia en 0 por que no hay encabezados
            //Nota: si se agregan encabezados el valor de a seria 1
            for (int a = 0; a <= numFilas; a++) {
                Row fila = hoja.getRow(a);

                ps = conn.prepareStatement(sql);
                ps.setInt(1, (int) fila.getCell(0).getNumericCellValue());
                ps.setString(2, fila.getCell(1).getStringCellValue());
                ps.setString(3, fila.getCell(2).getStringCellValue());
                ps.setString(4, fila.getCell(3).getStringCellValue());
                Cell celda = fila.getCell(4);
                ps.setDate(5, java.sql.Date.valueOf(cmbFecha(celda)));
                ps.setInt(6, (int) fila.getCell(5).getNumericCellValue());
                ps.setString(7, fila.getCell(6).getStringCellValue());
                ps.setString(8, fila.getCell(7).getStringCellValue());
                ps.setDouble(9, fila.getCell(8).getNumericCellValue());
                ps.execute();
            }
            return true;
        } catch (FileNotFoundException ex) {
            System.err.println(ex);
            return false;
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }

    //Metodo de coversión de fechas Excel a MySQL
    private static String cmbFecha(Cell cell) throws ParseException {
        SimpleDateFormat prs = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat frm = new SimpleDateFormat("yyyy-MM-dd");
        Date date = prs.parse(cell.getStringCellValue());
        String fecha = frm.format(date);
        return fecha;
    }
}
