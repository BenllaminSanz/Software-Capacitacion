package Querys;

import Model.Area;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultasArea extends Conexion{

    //Funcion de Registro para Area
    public boolean registrar(Area tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `area`\n"
                + "(`Nombre_Area`,`Descripcion`)\n"
                + "VALUES (?,?)";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getNombre_Area());
            ps.setString(2,tbr.getDescripcion());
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
    
    //Funcion de Moficar para Trabajadores
    public boolean modificar(Area tbr, int folio) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `area`\n"
                + "SET\n"
                + "`Nombre_area` = ?, \n"
                + "`Descripcion` = ? \n"
                + "WHERE `idArea` = ?;";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getNombre_Area());
            ps.setString(2, tbr.getDescripcion());
            ps.setInt(3, folio);
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println("Error en Query modificar: " + e);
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
    public boolean eliminar(Area tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "DELETE FROM `area`\n"
                + "WHERE `idArea` = ?;";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, tbr.getIdArea());
            ps.execute();
            return true;

        } catch (SQLException e) {
            System.err.println("Error en Query eliminar: " + e);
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
    public boolean buscar(Area tbr) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConnection();

        String sql = "SELECT * FROM area WHERE idArea = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, tbr.getIdArea());
            rs = ps.executeQuery();

            if (rs.next()) {
                tbr.setNombre_Area(rs.getString("Nombre_Area"));
                tbr.setDescripcion(rs.getString("Descripcion"));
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
}
