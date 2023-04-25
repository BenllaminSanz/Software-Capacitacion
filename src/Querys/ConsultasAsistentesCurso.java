package Querys;

import Model.AsistenteCurso;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConsultasAsistentesCurso extends Conexion {

    public boolean registrarTrabajador(String idCurso, String idHistorial, List<AsistenteCurso> tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `sistema_capacitacion`.`asistentes_curso`\n"
                + "(`idHistorial_Curso`,\n"
                + "`idAsistentes_curso`,\n"
                + "`nombre_asistente`,\n"
                + "`asistente_type`)\n"
                + "VALUES\n"
                + "(?,?,?,?);";

        String sql1 = "SET @id_historial_curso:=?";
        String sql2 = "SET @id_asistente:=?";
        String sql3 = "SET @id_curso:=?";

        String call = "{CALL `sistema_capacitacion`.`actualizar_entrenamiento`()}";

        try {
            for (AsistenteCurso value : tbr) {
                ps = con.prepareStatement(sql);
                ps.setInt(1, Integer.parseInt(idHistorial));
                ps.setString(2, value.getId());
                ps.setString(3, value.getNombre());
                ps.setString(4, value.getPuesto());
                ps.execute();

                ps = con.prepareStatement(sql1);
                ps.setInt(1, Integer.parseInt(idHistorial));
                ps.execute();

                ps = con.prepareStatement(sql2);
                ps.setString(1, value.getId());
                ps.execute();

                ps = con.prepareStatement(sql3);
                ps.setInt(1, Integer.parseInt(idCurso));
                ps.execute();

                CallableStatement cs = con.prepareCall(call);
                cs.execute();
            }
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasAsistentesCurso.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }

    public boolean registrarSupervisor(String idHistorial, List<AsistenteCurso> tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `sistema_capacitacion`.`asistentes_curso`\n"
                + "(`idHistorial_Curso`,\n"
                + "`idAsistentes_curso`,\n"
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
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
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
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }

    public boolean eliminar(String idHistorial, String idAsistente) {
        PreparedStatement ps = null;
        Connection con = getConnection();
        try {
            String sql = "DELETE FROM `sistema_capacitacion`.`asistentes_curso`\n"
                    + "WHERE idHistorial_Curso=? AND idAsistentes_curso=?;";

            ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(idHistorial));
            ps.setString(2, idAsistente);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasAsistentesCurso.class.getName()).log(Level.SEVERE, null, ex);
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
