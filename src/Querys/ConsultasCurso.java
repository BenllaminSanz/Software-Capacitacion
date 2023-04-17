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

    public boolean agregar(Curso mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO curso (nombre_curso, id_tipocurso)"
                + "VALUES (?,?)";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, mod.getNombre_Curso());
            ps.setInt(2, mod.getIdTipo_Curso());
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

    public boolean actualizar(Curso mod, String folio) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `sistema_capacitacion`.`curso`\n"
                + "SET\n"
                + "`nombre_curso` = ?,\n"
                + "`id_tipocurso` = ? \n"
                + "WHERE `idcurso` =?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, mod.getNombre_Curso());
            ps.setInt(2, mod.getIdTipo_Curso());
            ps.setInt(3, Integer.parseInt(folio));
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
