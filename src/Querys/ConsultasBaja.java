package Querys;

import Funtions.DateTools;
import Model.Bajas;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConsultasBaja extends Conexion {

    //Funcion de Eliminar para Trabajadores
    public boolean buscar(Bajas tbr) {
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
                tbr.setFecha_Baja(DateTools.MySQLtoString(rs.getDate("Fecha_Baja")));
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
        } catch (SQLException | ParseException ex) {
            Logger.getLogger(ConsultasBaja.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }

    public boolean modificar(Bajas tbr, String folio) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `sistema_capacitacion`.`baja`\n"
                + "SET\n"
                + "`Folio_Trabajador` = ?,\n"
                + "`Nombre_Trabajador` = ?,\n"
                + "`Fecha_Baja` = ?,\n"
                + "`Comentario` = ?,\n"
                + "`CURP_Trabajador` = ?,\n"
                + "`RFC_Trabajador` = ?,\n"
                + "`IMSS_Trabajador` = ?,\n"
                + "`Fecha_Antiguedad` = ?,\n"
                + "`puesto_area_idArea` = ?,\n"
                + "`turno_idTurno` = ?,\n"
                + "`puesto_idPuesto` = ?,\n"
                + "`SalarioDiario_Trabajador` = ?,\n"
                + "`Email_Trabajador` = ?,\n"
                + "`Teléfono_Trabajador` = ?,\n"
                + "`Fecha_Cumpleaños` = ?\n"
                + "WHERE `Folio_Trabajador` = ?;";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getFolio_Trabajador());
            ps.setString(2, tbr.getNombre_Trabajador());
            ps.setString(3, DateTools.StringtoMySQL(tbr.getFecha_Baja()));
            ps.setString(4, tbr.getComentario());
            ps.setString(5, tbr.getCURP_Trabajador());
            ps.setString(6, tbr.getRFC_Trabajador());
            ps.setString(7, tbr.getIMSS_Trabajador());
            ps.setString(8, DateTools.StringtoMySQL(tbr.getFecha_Antiguedad()));
            ps.setInt(9, tbr.getÁrea_Trabajador());
            ps.setInt(10, tbr.getTurno_Trabajador());
            ps.setInt(11, tbr.getPuesto_Trabajador());
            ps.setDouble(12, tbr.getSalarioDiario_Trabajador());
            ps.setString(13, tbr.getEmail_Trabajador());
            ps.setString(14, tbr.getTeléfono_Trabajador());
            ps.setString(15, DateTools.StringtoMySQL(tbr.getFecha_Cumpleaños()));
            ps.setString(16, folio);
            ps.execute();
            return true;
        } catch (ParseException | SQLException ex) {
            Logger.getLogger(ConsultasBaja.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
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

        } catch (SQLException ex) {
            Logger.getLogger(ConsultasBaja.class.getName()).log(Level.SEVERE, null, ex);
        }  finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }
}
