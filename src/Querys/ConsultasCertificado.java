package Querys;

import Model.Certificado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConsultasCertificado extends Conexion {

    public boolean registrar(Certificado tbr) throws ParseException {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `sistema_capacitacion`.`certificado`\n"
                + "(`nombre_certificacion`,\n"
                + "`descripcion`)\n"
                + "VALUES\n"
                + "(?,?);";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getNombre_certificacion());
            ps.setString(2, tbr.getDescripcion_certificado());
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

    public boolean eliminar(Certificado tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "DELETE FROM `sistema_capacitacion`.`certificado`\n"
                + "WHERE idCertificacion = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, tbr.getIdcertificacion());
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

    public boolean buscar(Certificado tbr) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConnection();

        String sql = "SELECT * FROM `certificado` WHERE idcertificacion = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, tbr.getIdcertificacion());
            rs = ps.executeQuery();

            if (rs.next()) {
                tbr.setNombre_certificacion(rs.getString("nombre_certificacion"));
                tbr.setDescripcion_certificado(rs.getString("descripcion"));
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

    public boolean modificar(Certificado tbr, int idcertificacion) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `sistema_capacitacion`.`certificado`\n"
                + "SET\n"
                + "`nombre_certificacion` = ?,\n"
                + "`descripcion` = ?\n"
                + "WHERE `idcertificacion` = ?;";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getNombre_certificacion());
            ps.setString(2, tbr.getDescripcion_certificado());
            ps.setInt(3, idcertificacion);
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

    public boolean registrarPuesto(Certificado modC, List<String> tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `certificacion_puesto`\n"
                + "(`certificacion_idCertificacion`,\n"
                + "`puesto_idPuesto`)\n"
                + "VALUES\n"
                + "(?,?);";

        try {
            for (String value : tbr) {
                ps = con.prepareStatement(sql);
                ps.setInt(1, modC.getIdcertificacion());
                ps.setString(2, value);
                ps.execute();
            }
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public boolean eliminarPuestoCertificado(Certificado mod, int puesto) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "DELETE FROM `sistema_capacitacion`.`certificacion_puesto`\n"
                + "WHERE certificacion_idcertificacion = ? AND puesto_idPuesto=?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, mod.getIdcertificacion());
            ps.setInt(2, puesto);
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
}
