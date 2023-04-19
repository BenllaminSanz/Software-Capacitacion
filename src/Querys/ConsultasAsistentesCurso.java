package Querys;

import Model.AsistenteCurso;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConsultasAsistentesCurso extends Conexion {

    public boolean registrarTrabajador(String idHistorial, List<AsistenteCurso> tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `sistema_capacitacion`.`asistentes_curso`\n"
                + "(`idHistorial_Curso`,\n"
                + "`asistente_id`,\n"
                + "`nombre_asistente`,\n"
                + "`asistente_type`)\n"
                + "VALUES\n"
                + "(?,?,?,?);";

        try {
            for (AsistenteCurso value : tbr) {
                ps = con.prepareStatement(sql);
                ps.setInt(1, Integer.parseInt(idHistorial));
                ps.setString(2, value.getId());
                ps.setString(3, value.getNombre());
                ps.setString(4, value.getPuesto());
                ps.execute();
            }
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasAsistentesCurso.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public boolean registrarSupervisor(String idHistorial, List<AsistenteCurso> tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `sistema_capacitacion`.`asistentes_curso`\n"
                + "(`idHistorial_Curso`,\n"
                + "`asistente_id`,\n"
                + "`nombre_asistente`,\n"
                + "`asistente_type`)\n"
                + "VALUES\n"
                + "(?,?,?,?);";

        try {
            for (AsistenteCurso value : tbr) {
                ps = con.prepareStatement(sql);
                ps.setInt(1, Integer.parseInt(idHistorial));
                ps.setString(2, value.getId());
                ps.setString(3, value.getNombre());
                ps.setString(4, value.getPuesto());
                ps.execute();
            }
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasAsistentesCurso.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public boolean registrarOtros(String idHistorial, AsistenteCurso mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `sistema_capacitacion`.`asistentes_curso`\n"
                + "(`idHistorial_Curso`,\n"
                + "`nombre_asistente`,\n"
                + "`asistente_type`)\n"
                + "VALUES\n"
                + "(?,?,?);";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(idHistorial));
            ps.setString(2, mod.getNombre());
            ps.setString(3, mod.getPuesto());
            ps.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasAsistentesCurso.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public boolean eliminar(String idHistorial, String idTrabajador, String idasistente) {
        PreparedStatement ps = null;
        Connection con = getConnection();
        try {
            if (idasistente == null) {
                String sql = "DELETE FROM `sistema_capacitacion`.`asistentes_curso`\n"
                        + "WHERE idHistorial_Curso=? AND nombre_asistente=?;";

                ps = con.prepareStatement(sql);
                ps.setInt(1, Integer.parseInt(idHistorial));
                ps.setString(2, idTrabajador);
                ps.execute();
                return true;
            } else {
                String sql = "DELETE FROM `sistema_capacitacion`.`asistentes_curso`\n"
                        + "WHERE idHistorial_Curso=? AND nombre_asistente=? AND asistente_id = ?;";

                ps = con.prepareStatement(sql);
                ps.setInt(1, Integer.parseInt(idHistorial));
                ps.setString(2, idTrabajador);
                ps.setString(3, idasistente);
                ps.execute();
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasAsistentesCurso.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
}
