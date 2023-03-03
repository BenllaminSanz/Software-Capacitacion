package Model;

import Funtions.DateTools;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;

public class ConsultasBaja extends Conexion {

    //Funcion de Eliminar para Trabajadores
    public boolean buscar(Bajas tbr) throws ParseException {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConnection();

        String sql = "SELECT * FROM view_bajas WHERE Folio_Trabajador = ?";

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
                tbr.setÁrea_Trabajador(rs.getInt("puesto_area_idArea"));
                tbr.setTurno_Trabajador(rs.getInt("turno_idTurno"));
                tbr.setPuesto_Trabajador(rs.getInt("puesto_idPuesto"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(rs.getString("SalarioDiario_Trabajador")));
                tbr.setEmail_Trabajador(rs.getString("Email_Trabajador"));
                tbr.setTeléfono_Trabajador(rs.getString("Teléfono_Trabajador"));
                tbr.setFecha_Cumpleaños(DateTools.MySQLtoString(rs.getDate("Fecha_Cumpleaños")));
                tbr.setComentario(rs.getString("Comentario"));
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

    //Funcion de Eliminar para Trabajadores
    public boolean eliminar(Bajas tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "DELETE FROM `baja` WHERE (`Folio_Trabajador` = ?)";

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
}
