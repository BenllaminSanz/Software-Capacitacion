package Querys;

import Funtions.DateTools;
import Model.HistorialCurso;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConsultasHistorialCurso extends Conexion {

    public boolean buscar(HistorialCurso mod) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConnection();

        String sql = "SELECT * FROM `sistema_capacitacion`.`view_historialcursos` WHERE idHistorial =?;";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, mod.getIdHistorialCurso());
            rs = ps.executeQuery();

            if (rs.next()) {
                mod.setNombre_Curso(rs.getString("nombre_curso"));
                mod.setFecha_inicio(DateTools.MySQLtoString(rs.getDate("fecha_inicio")));
                mod.setFecha_estimada(DateTools.MySQLtoString(rs.getDate("fecha_estimada")));
                mod.setFecha_cierre(DateTools.MySQLtoString(rs.getDate("fecha_cierre")));
                mod.setTiempo_estimado(rs.getDouble("duracion_curso"));
                mod.setAsistentes_estimados(rs.getInt("asistentes_esperados"));
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error en Query buscar: " + e);
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }

    public boolean agregar(HistorialCurso mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `sistema_capacitacion`.`historial_curso`\n"
                + "(`idCurso`,\n"
                + "`fecha_inicio`,\n"
                + "`fecha_estimada`,\n"
                + "`duracion_curso`,\n"
                + "`asistentes_esperados`)\n"
                + "VALUES\n"
                + "(?,?,?,?,?);";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, mod.getIdCurso());
            ps.setString(2, DateTools.StringtoMySQL(mod.getFecha_inicio()));
            ps.setString(3, DateTools.StringtoMySQL(mod.getFecha_estimada()));
            ps.setDouble(4, mod.getTiempo_estimado());
            ps.setInt(5, mod.getAsistentes_estimados());
            ps.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasHistorialCurso.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }

    public boolean actualizar(HistorialCurso mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `sistema_capacitacion`.`historial_curso`\n"
                + "SET\n"
                + "`idCurso` = ?,\n"
                + "`fecha_inicio` = ?,\n"
                + "`fecha_estimada` = ?,\n"
                + "`fecha_cierre` = ?,\n"
                + "`duracion_curso` = ?,\n"
                + "`asistentes_esperados` = ?\n"
                + "WHERE `idHistorial_Curso` = ?;";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, mod.getIdCurso());
            ps.setString(2, DateTools.StringtoMySQL(mod.getFecha_inicio()));
            ps.setString(3, DateTools.StringtoMySQL(mod.getFecha_estimada()));
            ps.setString(4, DateTools.StringtoMySQL(mod.getFecha_cierre()));
            ps.setDouble(5, mod.getTiempo_estimado());
            ps.setInt(6, mod.getAsistentes_estimados());
            ps.setInt(7, mod.getIdHistorialCurso());
            ps.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasHistorialCurso.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }

    public boolean eliminar(String idHistorial) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "DELETE FROM `sistema_capacitacion`.`historial_curso`\n"
                + "WHERE idHistorial_Curso = ?;";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, idHistorial);
            ps.execute();
            return true;

        } catch (SQLException e) {
            System.err.println("Error en Query registro: " + e);
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }

    public boolean concluir(HistorialCurso mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `sistema_capacitacion`.`historial_curso`\n"
                + "SET\n"
                + "`fecha_cierre` = ?,\n"
                + "`estado_curso` = ?\n"
                + "WHERE `idHistorial_Curso` = ?;";

        String sql1 = "SET @estado_curso:=?;";
        String sql2 = "SET @id_historial_curso:=?;";
        String call = "{CALL `sistema_capacitacion`.`concluir_curso`()}";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, DateTools.StringtoMySQL(mod.getFecha_cierre()));
            ps.setString(2, "Concluido");
            ps.setInt(3, mod.getIdHistorialCurso());
            ps.execute();

            ps = con.prepareStatement(sql1);
            ps.setString(1, "Concluido");
            ps.execute();

            ps = con.prepareStatement(sql2);
            ps.setInt(1, mod.getIdHistorialCurso());
            ps.execute();

            CallableStatement cs = con.prepareCall(call);
            cs.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasHistorialCurso.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }

    public boolean restaurar(HistorialCurso mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `sistema_capacitacion`.`historial_curso`\n"
                + "SET\n"
                + "`fecha_cierre` = ?,\n"
                + "`estado_curso` = ?\n"
                + "WHERE `idHistorial_Curso` = ?;";

        String sql1 = "SET @estado_curso:=?;";
        String sql2 = "SET @id_historial_curso:=?;";
        String call = "{CALL `sistema_capacitacion`.`concluir_curso`()}";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, null);
            ps.setString(2, "Activo");
            ps.setInt(3, mod.getIdHistorialCurso());
            ps.execute();

            ps = con.prepareStatement(sql1);
            ps.setString(1, "Activo");
            ps.execute();

            ps = con.prepareStatement(sql2);
            ps.setInt(1, mod.getIdHistorialCurso());
            ps.execute();

            CallableStatement cs = con.prepareCall(call);
            cs.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasHistorialCurso.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }
}
