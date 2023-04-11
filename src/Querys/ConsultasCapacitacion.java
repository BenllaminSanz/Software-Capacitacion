package Querys;

import Funtions.DateTools;
import Model.Capacitacion;
import Model.Trabajador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConsultasCapacitacion extends Conexion {

    public boolean buscar(Capacitacion mod) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConnection();

        String sql = "SELECT * FROM capacitacion WHERE idcapacitacion = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, mod.getIdcapacitacion());
            rs = ps.executeQuery();

            if (rs.next()) {
                mod.setNombre_capacitacion(rs.getString("nombre_capacitacion"));
                mod.setDescripcion(rs.getString("descripcion"));
                mod.setFecha_inicio(DateTools.MySQLtoString(rs.getDate("fecha_inicio")));
                mod.setFecha_cierre(DateTools.MySQLtoString(rs.getDate("fecha_cierre")));
                mod.setNum_horas(rs.getDouble("num_horas"));
                mod.setNum_personas(rs.getInt("num_personas"));
                mod.setHoras_persona(rs.getDouble("horas_persona"));
                mod.setAsistencia(rs.getInt("asistencia"));
                return true;
            }
            return false;
        } catch (SQLException | ParseException ex) {
            Logger.getLogger(ConsultasCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }

    public boolean modificar(Capacitacion tbr, String folio) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `sistema_capacitacion`.`capacitacion`\n"
                + "SET\n"
                + "`nombre_capacitacion` = ?,\n"
                + "`descripcion` = ?,\n"
                + "`fecha_inicio` = ?,\n"
                + "`fecha_cierre` = ?,\n"
                + "`num_horas` = ?,\n"
                + "`num_personas` = ?\n"
                + "WHERE `idcapacitacion` = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getNombre_capacitacion());
            ps.setString(2, tbr.getDescripcion());
            ps.setString(3, DateTools.StringtoMySQL(tbr.getFecha_inicio()));
            ps.setString(4, DateTools.StringtoMySQL(tbr.getFecha_cierre()));
            ps.setDouble(5, tbr.getNum_horas());
            ps.setInt(6, tbr.getNum_personas());
            ps.setString(7, folio);
            ps.execute();
            return true;
        } catch (SQLException | ParseException ex) {
            Logger.getLogger(ConsultasCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }

    public boolean concluir(Capacitacion tbr, int folio) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "UPDATE `sistema_capacitacion`.`capacitacion`\n"
                + "SET\n"
                + "status = ?"
                + "WHERE `idcapacitacion` = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "CONCLUIDO");
            ps.setInt(2, folio);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }

    public boolean registrar(Capacitacion tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `sistema_capacitacion`.`capacitacion`\n"
                + "(`nombre_capacitacion`,"
                + "`tipo`,\n"
                + "`descripcion`,\n"
                + "`fecha_inicio`,\n"
                + "`fecha_cierre`,\n"
                + "`num_horas`,\n"
                + "`num_personas`)\n"
                + "VALUES\n"
                + "(?,?,?,?,?,?,?);";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getNombre_capacitacion());
            ps.setString(2, tbr.getTipo());
            ps.setString(3, tbr.getDescripcion());
            ps.setString(4, DateTools.StringtoMySQL(tbr.getFecha_inicio()));
            ps.setString(5, DateTools.StringtoMySQL(tbr.getFecha_cierre()));
            ps.setDouble(6, tbr.getNum_horas());
            ps.setInt(7, tbr.getNum_personas());
            ps.execute();
            return true;

        } catch (SQLException | ParseException ex) {
            Logger.getLogger(ConsultasCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }

    public boolean eliminar(Capacitacion mod) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "DELETE FROM `sistema_capacitacion`.`capacitacion`\n"
                + "WHERE idcapacitacion = ? and fecha_inicio = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, mod.getIdcapacitacion());
            ps.setString(2, DateTools.StringtoMySQL(mod.getFecha_inicio()));
            System.out.print(ps);
            ps.execute();
            return true;

        } catch (SQLException | ParseException ex) {
            Logger.getLogger(ConsultasCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return false;
    }

    public boolean registrarTrabajador(Capacitacion modC, List<String> tbr) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "INSERT INTO `sistema_capacitacion`.`capacitacion_trabajador`\n"
                + "(`capacitacion_idcapacitacion`,\n"
                + "`trabajador_Folio_Trabajador`)\n"
                + "VALUES\n"
                + "(?,?);";

        try {
            for (String value : tbr) {
                ps = con.prepareStatement(sql);
                ps.setInt(1, modC.getIdcapacitacion());
                ps.setString(2, value);
                ps.execute();
            }
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public boolean eliminarTrabajador(Capacitacion modC, Trabajador modT) {
        PreparedStatement ps = null;
        Connection con = getConnection();

        String sql = "DELETE FROM `sistema_capacitacion`.`capacitacion_trabajador`\n"
                + "WHERE capacitacion_idcapacitacion = ? AND trabajador_Folio_Trabajador = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, modC.getIdcapacitacion());
            ps.setString(2, modT.getFolio_Trabajador());
            ps.execute();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConsultasCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
}
