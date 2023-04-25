package Querys;

import Model.Curso;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultasCurso extends Conexion {

    public boolean buscar(Curso mod) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConnection();

        String sql = "SELECT * FROM curso WHERE idCurso = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, mod.getIdCurso());
            System.out.println(ps);
            rs = ps.executeQuery();

            if (rs.next()) {
                mod.setNombre_Curso(rs.getString("nombre_curso"));
                mod.setIdTipo_Curso(rs.getInt("id_tipocurso"));
                mod.setObjetivo_curso(rs.getString("objetivo_curso"));
                mod.setIdCertificado(rs.getInt("certificado_idcertificado"));
                return true;
            }
            return false;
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
    }

    public boolean agregarNoCertificado(Curso mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `sistema_capacitacion`.`curso`\n"
                + "(`nombre_curso`,\n"
                + "`id_tipocurso`,\n"
                + "`objetivo_curso`)\n"
                + "VALUES\n"
                + "(?,?,?);";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, mod.getNombre_Curso());
            ps.setInt(2, mod.getIdTipo_Curso());
            ps.setString(3, mod.getObjetivo_curso());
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

    public boolean agregarCertificado(Curso mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `sistema_capacitacion`.`curso`\n"
                + "(`nombre_curso`,\n"
                + "`id_tipocurso`,\n"
                + "`objetivo_curso`,\n"
                + "`certificado_idcertificado`)\n"
                + "VALUES\n"
                + "(?,?,?,?);";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, mod.getNombre_Curso());
            ps.setInt(2, mod.getIdTipo_Curso());
            ps.setString(3, mod.getObjetivo_curso());
            ps.setInt(4, mod.getIdCertificado());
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

    public boolean eliminar(Curso mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "DELETE FROM `sistema_capacitacion`.`curso` WHERE nombre_curso=?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, mod.getNombre_Curso());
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

    public boolean actualizarCertificado(Curso mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

       String sql = "UPDATE `sistema_capacitacion`.`curso`\n"
                + "SET\n"
                + "`nombre_curso` = ?,\n"
                + "`id_tipocurso` = ?, \n"
                + "`objetivo_curso` = ?, \n"
                + "`certificado_idcertificado` = ? \n"
                + "WHERE `idcurso` =?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, mod.getNombre_Curso());
            ps.setInt(2, mod.getIdTipo_Curso());
            ps.setString(3, mod.getObjetivo_curso());
            ps.setInt(4, mod.getIdCertificado());
            ps.setInt(5, mod.getIdCurso());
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
    
    public boolean actualizarNoCertificado(Curso mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `sistema_capacitacion`.`curso`\n"
                + "SET\n"
                + "`nombre_curso` = ?,\n"
                + "`id_tipocurso` = ?, \n"
                + "`objetivo_curso` = ?, \n"
                + "`certificado_idcertificado` = null \n"
                + "WHERE `idcurso` =?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, mod.getNombre_Curso());
            ps.setInt(2, mod.getIdTipo_Curso());
            ps.setString(3, mod.getObjetivo_curso());
            ps.setInt(4, mod.getIdCurso());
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
}
