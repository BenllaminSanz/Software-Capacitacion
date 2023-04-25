/*Clase con los metodos que crean una lista de la consulta especial para llenar las tablas*/
package Tables;

import Funtions.DateTools;
import Funtions.QueryFuctions;
import Model.Area;
import Model.AsistenteCurso;
import Model.Bajas;
import Model.Curso;
import Model.HistorialCurso;
import Querys.Conexion;
import Model.LBU;
import Model.Puesto;
import Model.RequerimientosCurso;
import Model.Supervisor;
import Model.Trabajador;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class CargarTabla {

    public static PreparedStatement ps = null;

    public static ResultSet rs = null;
    public static Conexion conn = new Conexion();

    public static List<Trabajador> cargarTablaTrabajador() {
        List<Trabajador> trabajador = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM sistema_capacitacion.view_trabajador ORDER BY Folio_Trabajador DESC";

        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Trabajador tbr = new Trabajador();
                tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                tbr.setCURP_Trabajador(rs.getString("Curp_Trabajador"));
                tbr.setRFC_Trabajador(rs.getString("RFC_Trabajador"));
                tbr.setFecha_Antiguedad(DateTools.MySQLtoString(rs.getDate("Fecha_Antiguedad")));
                tbr.setNombre_Supervisor(rs.getString("Supervisor"));
                tbr.setNombre_Area(rs.getString("Nombre_Area"));
                tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(
                        rs.getString("SalarioDiario_Trabajador")));
                tbr.setStatus_Trabajador(rs.getString("Status_Trabajador"));
                trabajador.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return trabajador;
    }

    public static List<Bajas> cargarTablaBajas() {
        List<Bajas> bajas = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from view_bajas";

        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Bajas tbr = new Bajas();
                tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                tbr.setFecha_Baja(DateTools.MySQLtoString(rs.getDate("Fecha_Baja")));
                tbr.setComentario(rs.getString("Comentario"));
                tbr.setCURP_Trabajador(rs.getString("Curp_Trabajador"));
                tbr.setRFC_Trabajador(rs.getString("RFC_Trabajador"));
                tbr.setFecha_Antiguedad(DateTools.MySQLtoString(rs.getDate("Fecha_Antiguedad")));
                tbr.setNombre_Area(rs.getString("Nombre_Area"));
                tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setNombre_Supervisor(rs.getString("Supervisor"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(
                        rs.getString("SalarioDiario_Trabajador")));
                bajas.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return bajas;
    }

    public static List<LBU> cargarTablaLBU() {
        List<LBU> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from view_lbu";

        try {

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                LBU tbr = new LBU();
                tbr.setNombre_Area(rs.getString("Nombre_Area"));
                tbr.setNombre_Supervisor(rs.getString("Nombre_Supervisor"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                tbr.setPropuesto_Trabajadores(rs.getInt("Propuesto_Trabajadores"));
                tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<LBU> cargarTablaLBUTrabajador() {
        List<LBU> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM view_lbu_resumen";

        try {

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                LBU tbr = new LBU();
                tbr.setNombre_Area(rs.getString("Supervisor"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<LBU> cargarTablaLBUResumen() {
        List<LBU> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM view_lbu_resumen";

        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                LBU tbr = new LBU();
                tbr.setId_Supervisor(rs.getInt("id_Supervisor"));
                tbr.setNombre_Supervisor(rs.getString("Supervisor"));
                tbr.setSupervisor_Propuesto(rs.getInt("Propuesto"));
                tbr.setId_Area(rs.getInt("Area"));
                tbr.setSupervisor_Diferencia(rs.getInt("Diferencia"));
                tbr.setSupervisor_Plantilla(rs.getInt("Plantilla"));
                tbr.setTurnoA(rs.getInt("A"));
                tbr.setTurnoB(rs.getInt("B"));
                tbr.setTurnoC(rs.getInt("C"));
                tbr.setTurnoD(rs.getInt("D"));
                tbr.setTurnoLV(rs.getInt("LV"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<LBU> cargarTablaLBUResumenTrabajador(int a, int b) {
        List<LBU> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql1 = "SET @supervisor_id:=?";
        String sql2 = "SET @supervisor_puesto:=?";
        String sql = "SELECT * FROM view_lbu_trabajador";

        try {
            ps = con.prepareStatement(sql1);
            ps.setInt(1, a);
            ps.executeUpdate();

            ps = con.prepareStatement(sql2);
            ps.setInt(1, b);
            ps.executeUpdate();

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                LBU tbr = new LBU();
                tbr.setNombre_Turno(rs.getString("Turno"));
                tbr.setFolio_Trabajador(rs.getString("Nómina"));
                tbr.setNombre_Trabajador(rs.getString("Trabajador"));
                tbr.setStatus_trabajador(rs.getString("Status_Trabajador"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<Supervisor> cargarTablaSupervisor() {
        List<Supervisor> supervisor = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from view_supervisor";

        try {

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Supervisor tbr = new Supervisor();
                tbr.setNombre_supervisor(rs.getString("Nombre_Supervisor"));
                tbr.setPropuesto_trabajadores(rs.getInt("Propuesto_Trabajadores"));
                tbr.setNombre_area(rs.getString("Nombre_Area"));
                tbr.setNombre_turno(rs.getString("Nombre_Turno"));
                supervisor.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return supervisor;
    }

    public static List<Supervisor> cargarTablaSupervisorEdit() {
        List<Supervisor> supervisor = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from supervisor";

        try {

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Supervisor tbr = new Supervisor();
                tbr.setNombre_supervisor(rs.getString("Nombre_Supervisor"));
                supervisor.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return supervisor;
    }

    public static List<Puesto> cargarTablaPuestoSupervisorEdit(int id) {
        List<Puesto> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM sistema_capacitacion.puesto WHERE area_idArea = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            while (rs.next()) {
                Puesto tbr = new Puesto();
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<Puesto> cargarTablaPuestoSupervisor(LBU modr) {
        List<Puesto> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql1 = "SET @supervisor_id_area:=?";
        String sql = "SELECT * FROM view_lbu_area_supervisor";

        try {
            ps = con.prepareStatement(sql1);
            ps.setInt(1, modr.getId_Supervisor());
            ps.executeUpdate();

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Puesto tbr = new Puesto();
                tbr.setIdPuesto(rs.getInt("idPuesto"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                tbr.setPropuesto_Turno(rs.getInt("Propuesto"));
                tbr.setDiferencia_Trabajadores(rs.getInt("Diferencia"));
                tbr.setPlantilla_Trabajadores(rs.getInt("Plantilla"));
                tbr.setTurnoA(rs.getInt("A"));
                tbr.setTurnoB(rs.getInt("B"));
                tbr.setTurnoC(rs.getInt("C"));
                tbr.setTurnoD(rs.getInt("D"));
                tbr.setTurnoLV(rs.getInt("LV"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<Area> cargarTablaArea() {
        List<Area> area = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM area";

        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Area a = new Area();
                a.setNombre_Area(rs.getString("Nombre_Area"));
                area.add(a);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return area;
    }

    public static List<Puesto> cargarTablaPuestos() {
        List<Puesto> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM sistema_capacitacion.puesto";

        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Puesto tbr = new Puesto();
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                tbr.setDescripcion(rs.getString("Descripcion"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<Puesto> cargarTablaPuestoArea(int idArea) {
        List<Puesto> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM sistema_capacitacion.puesto WHERE area_idArea = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, idArea);
            rs = ps.executeQuery();
            while (rs.next()) {
                Puesto tbr = new Puesto();
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                tbr.setDescripcion(rs.getString("Descripcion"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<Puesto> cargarTablaPuestoCertificado(int idCertificado) {
        List<Puesto> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql1 = "SET @id_puesto:=?";
        String sql = "SELECT * FROM sistema_capacitacion.view_puesto_certificado;";

        try {
            ps = con.prepareStatement(sql1);
            ps.setInt(1, idCertificado);
            System.out.println(idCertificado);
            ps.executeUpdate();

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {

                Puesto tbr = new Puesto();
                tbr.setArea_NombreArea(rs.getString("Nombre_Area"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<Puesto> cargarTablaPuestoCertificadoAgregar(int idCertificado) {
        List<Puesto> trabajador = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM puesto p\n"
                + "LEFT JOIN certificacion_puesto cp ON p.idPuesto = cp.puesto_idPuesto\n"
                + "AND cp.puesto_idPuesto = ? "
                + "INNER JOIN area a ON p.area_idArea=a.idArea\n"
                + "WHERE cp.puesto_idPuesto IS NULL ORDER BY p.area_idArea DESC";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, idCertificado);
            rs = ps.executeQuery();

            while (rs.next()) {
                Puesto tbr = new Puesto();
                tbr.setArea_NombreArea(rs.getString("Nombre_Area"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                trabajador.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return trabajador;
    }

    public static List<Puesto> cargarTablaPuestoCertificadoAgregarFiltrar(int idcertificacion, int area) {
        List<Puesto> trabajador = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM puesto p\n"
                + "LEFT JOIN certificacion_puesto cp ON p.idPuesto = cp.puesto_idPuesto\n"
                + "AND cp.puesto_idPuesto = ? "
                + "INNER JOIN area a ON p.area_idArea=a.idArea\n"
                + "WHERE cp.puesto_idPuesto IS NULL AND a.idArea=? ORDER BY p.area_idArea DESC";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, idcertificacion);
            ps.setInt(2, area);
            rs = ps.executeQuery();

            while (rs.next()) {
                Puesto tbr = new Puesto();
                tbr.setArea_NombreArea(rs.getString("Nombre_Area"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                trabajador.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return trabajador;
    }

    public static List<Puesto> cargarTablaPuestoAreaCertificado(String Area) {
        List<Puesto> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        int idArea = Integer.parseInt(QueryFuctions.CapturaCondicional("area", "idArea", "nombre_Area", Area));
        String sql = "SELECT * FROM sistema_capacitacion.puesto WHERE area_idArea = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, idArea);
            rs = ps.executeQuery();
            while (rs.next()) {
                Puesto tbr = new Puesto();
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<Curso> cargarTablaCursos() {
        List<Curso> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM sistema_capacitacion.view_curso";

        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Curso tbr = new Curso();
                tbr.setNombre_Curso(rs.getString("nombre_curso"));
                tbr.setNombre_Tipo_Curso(rs.getString("tipo_curso"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<HistorialCurso> cargarTablaHistorialCurso(int idCurso) {
        List<HistorialCurso> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql1 = "SET @id_curso:=?";
        String sql = "SELECT * FROM sistema_capacitacion.view_historialcurso;";

        try {
            ps = con.prepareStatement(sql1);
            ps.setInt(1, idCurso);
            ps.executeUpdate();

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                HistorialCurso tbr = new HistorialCurso();
                tbr.setIdHistorialCurso(rs.getInt("idHistorial"));
//                tbr.setNombre_Taller(rs.getString("nombre_Taller"));
                tbr.setIdCurso(rs.getInt("idCurso"));
                tbr.setNombre_Curso(rs.getString("nombre_curso"));
                tbr.setFecha_inicio(DateTools.MySQLtoString(rs.getDate("fecha_inicio")));
                tbr.setFecha_estimada(DateTools.MySQLtoString(rs.getDate("fecha_estimada")));
                tbr.setFecha_cierre(DateTools.MySQLtoString(rs.getDate("fecha_cierre")));
                tbr.setStatus_curso(rs.getString("estado_curso"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<HistorialCurso> cargarTablaHistorialCursos() {
        List<HistorialCurso> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM sistema_capacitacion.view_historialcursos;";

        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                HistorialCurso tbr = new HistorialCurso();
                tbr.setIdHistorialCurso(rs.getInt("idHistorial"));
//                tbr.setNombre_Taller(rs.getString("nombre_Taller"));
                tbr.setIdCurso(rs.getInt("idCurso"));
                tbr.setNombre_Curso(rs.getString("nombre_curso"));
                tbr.setFecha_inicio(DateTools.MySQLtoString(rs.getDate("fecha_inicio")));
                tbr.setFecha_estimada(DateTools.MySQLtoString(rs.getDate("fecha_estimada")));
                tbr.setFecha_cierre(DateTools.MySQLtoString(rs.getDate("fecha_cierre")));
                tbr.setTiempo_estimado(rs.getDouble("duracion_curso"));
                tbr.setNum_asistentes(rs.getInt("num_asistentes"));
                tbr.setHoras_asistente(rs.getDouble("horas_asistentes"));
                tbr.setStatus_curso(rs.getString("estado_curso"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<AsistenteCurso> cargarTablaAsistentesCurso(int idCurso) {
        List<AsistenteCurso> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql1 = "SET @id_historial_curso:=?";
        String sql = "SELECT * FROM `sistema_capacitacion`.`view_asistentes_curso`";

        try {
            ps = con.prepareStatement(sql1);
            ps.setInt(1, idCurso);
            ps.executeUpdate();

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                AsistenteCurso tbr = new AsistenteCurso();
                tbr.setId(rs.getString("idAsistentes_curso"));
                tbr.setNombre(rs.getString("nombre_asistente"));
                tbr.setPuesto(rs.getString("asistente_type"));
                tbr.setEntrenamiento(rs.getString("tipo_entrenamiento"));
                tbr.setStatus(rs.getString("status_entrenamiento"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<AsistenteCurso> cargarTablaAsistentesCursoTrabajadores(String idHistorial) {
        List<AsistenteCurso> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql1 = "SET @id_historial_curso:=?";
        String sql = "SELECT * FROM `sistema_capacitacion`.`view_asistentes_trabajador`";

        try {
            ps = con.prepareStatement(sql1);
            ps.setString(1, idHistorial);
            ps.executeUpdate();

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                AsistenteCurso tbr = new AsistenteCurso();
                tbr.setId(rs.getString("Folio_Trabajador"));
                tbr.setNombre(rs.getString("nombre_trabajador"));
                tbr.setPuesto(rs.getString("nombre_puesto"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<AsistenteCurso> cargarTablaAsistentesCursoSupervisores(String idHistorial) {
        List<AsistenteCurso> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql1 = "SET @id_historial_curso:=?";
        String sql = "SELECT * FROM `sistema_capacitacion`.`view_asistentes_supervisor`";

        try {
            ps = con.prepareStatement(sql1);
            ps.setString(1, idHistorial);
            ps.executeUpdate();

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                AsistenteCurso tbr = new AsistenteCurso();
                tbr.setId(rs.getString("idSupervisor"));
                tbr.setNombre(rs.getString("nombre_supervisor"));
                tbr.setPuesto(rs.getString("nombre_area"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<RequerimientosCurso> cargarTablaRequerimientosCurso(String idCurso) {
        List<RequerimientosCurso> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql1 = "SET @id_curso:=?";
        String sql = "SELECT * FROM sistema_capacitacion.view_requerimientos_curso;";

        try {
            ps = con.prepareStatement(sql1);
            ps.setInt(1, Integer.parseInt(idCurso));
            ps.executeUpdate();

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                RequerimientosCurso tbr = new RequerimientosCurso();
                tbr.setIdRequerimiento(rs.getInt("IdRequerimientos"));
                tbr.setNombre_requerimiento(rs.getString("nombre_Requerimiento"));
                tbr.setDescp_requerimiento(rs.getString("descp_requerimiento"));
                tbr.setIdCurso(rs.getInt("idcurso"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<Trabajador> buscarTablaTrabajadorCapacitacionAgregar(int id_Capacitacion, String texto) {
        List<Trabajador> trabajador = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql1 = "SET @id_capacitacion:=?";
        String sql = "SELECT * FROM trabajador t\n"
                + "LEFT JOIN capacitacion_trabajador ct ON t.Folio_Trabajador = ct.trabajador_Folio_Trabajador\n"
                + "WHERE Folio_Trabajador LIKE '%" + texto + "%'"
                + "OR Nombre_Trabajador LIKE '%" + texto + "%'"
                + "AND ct.trabajador_Folio_Trabajador IS NULL ORDER BY Folio_Trabajador DESC";

        try {
            ps = con.prepareStatement(sql1);
            ps.setInt(1, id_Capacitacion);
            ps.executeUpdate();

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Trabajador tbr = new Trabajador();
                tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                trabajador.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return trabajador;
    }

    public static List<Trabajador> buscarTablaTrabajador(String texto) {
        List<Trabajador> trabajador = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from view_trabajador "
                + "WHERE Folio_Trabajador LIKE '%" + texto + "%'"
                + "OR Nombre_Trabajador LIKE '%" + texto + "%'"
                + "ORDER BY Folio_Trabajador ASC";

        try {

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Trabajador tbr = new Trabajador();
                tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                tbr.setCURP_Trabajador(rs.getString("Curp_Trabajador"));
                tbr.setRFC_Trabajador(rs.getString("RFC_Trabajador"));
                tbr.setFecha_Antiguedad(DateTools.MySQLtoString(rs.getDate("Fecha_Antiguedad")));
                tbr.setNombre_Supervisor(rs.getString("Supervisor"));
                tbr.setNombre_Area(rs.getString("Nombre_Area"));
                tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(
                        rs.getString("SalarioDiario_Trabajador")));
                tbr.setStatus_Trabajador(rs.getString("Status_Trabajador"));
                trabajador.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return trabajador;
    }

    public static List<Trabajador> buscarTablaTrabajadorStatus(String texto) {
        List<Trabajador> trabajador = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from view_trabajador "
                + "WHERE Status_Trabajador = ?";

        try {

            ps = con.prepareStatement(sql);
            ps.setString(1, texto);
            rs = ps.executeQuery();

            while (rs.next()) {
                Trabajador tbr = new Trabajador();
                tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                tbr.setCURP_Trabajador(rs.getString("Curp_Trabajador"));
                tbr.setRFC_Trabajador(rs.getString("RFC_Trabajador"));
                tbr.setFecha_Antiguedad(DateTools.MySQLtoString(rs.getDate("Fecha_Antiguedad")));
                tbr.setNombre_Supervisor(rs.getString("Supervisor"));
                tbr.setNombre_Area(rs.getString("Nombre_Area"));
                tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(
                        rs.getString("SalarioDiario_Trabajador")));
                tbr.setStatus_Trabajador(rs.getString("Status_Trabajador"));
                trabajador.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return trabajador;
    }

    public static List<Bajas> buscarTablaBajas(String texto) {
        List<Bajas> bajas = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from view_bajas "
                + "WHERE Folio_Trabajador LIKE '%" + texto + "%'"
                + "OR Nombre_Trabajador LIKE '%" + texto + "%'"
                + "ORDER BY Folio_Trabajador ASC";

        try {

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Bajas tbr = new Bajas();
                tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                tbr.setFecha_Baja(DateTools.MySQLtoString(rs.getDate("Fecha_Baja")));
                tbr.setComentario(rs.getString("Comentario"));
                tbr.setCURP_Trabajador(rs.getString("Curp_Trabajador"));
                tbr.setRFC_Trabajador(rs.getString("RFC_Trabajador"));
                tbr.setFecha_Antiguedad(DateTools.MySQLtoString(rs.getDate("Fecha_Antiguedad")));
                tbr.setNombre_Area(rs.getString("Nombre_Area"));
                tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(
                        rs.getString("SalarioDiario_Trabajador")));
                bajas.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return bajas;
    }

    public static List<LBU> buscarTablaLBU(LBU mod, int i) {
        List<LBU> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        switch (i) {
            case 1: {
                String sql = "SELECT * FROM view_lbu "
                        + "where idArea=? order by idPuesto, idTurno";

                try {
                    ps = con.prepareStatement(sql);
                    ps.setInt(1, mod.getId_Area());
                    rs = ps.executeQuery();

                    while (rs.next()) {
                        LBU tbr = new LBU();
                        tbr.setNombre_Area(rs.getString("Nombre_Area"));
                        tbr.setNombre_Supervisor(rs.getString("Nombre_Supervisor"));
                        tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                        tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                        tbr.setPropuesto_Trabajadores(rs.getInt("Propuesto_Trabajadores"));
                        tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                        tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                        tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                        lbu.add(tbr);
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
                } finally {
                    try {
                        con.close();
                    } catch (SQLException ex) {
                        Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
                return lbu;
            }
            case 2: {
                String sql = "SELECT * FROM view_lbu "
                        + "where idArea=? and idTurno=? order by idPuesto";

                try {
                    ps = con.prepareStatement(sql);
                    ps.setInt(1, mod.getId_Area());
                    ps.setInt(2, mod.getId_Turno());
                    rs = ps.executeQuery();

                    while (rs.next()) {
                        LBU tbr = new LBU();
                        tbr.setNombre_Area(rs.getString("Nombre_Area"));
                        tbr.setNombre_Supervisor(rs.getString("Nombre_Supervisor"));
                        tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                        tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                        tbr.setPropuesto_Trabajadores(rs.getInt("Propuesto_Trabajadores"));
                        tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                        tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                        tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                        lbu.add(tbr);
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
                } finally {
                    try {
                        con.close();
                    } catch (SQLException ex) {
                        Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
                return lbu;
            }
            case 3: {
                String sql = "SELECT * FROM view_lbu "
                        + "where idArea=? and idPuesto=? order by idTurno";

                try {
                    ps = con.prepareStatement(sql);
                    ps.setInt(1, mod.getId_Area());
                    ps.setInt(2, mod.getId_Puesto());
                    rs = ps.executeQuery();

                    while (rs.next()) {
                        LBU tbr = new LBU();
                        tbr.setNombre_Area(rs.getString("Nombre_Area"));
                        tbr.setNombre_Supervisor(rs.getString("Nombre_Supervisor"));
                        tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                        tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                        tbr.setPropuesto_Trabajadores(rs.getInt("Propuesto_Trabajadores"));
                        tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                        tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                        tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                        lbu.add(tbr);
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
                } finally {
                    try {
                        con.close();
                    } catch (SQLException ex) {
                        Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
                return lbu;
            }
            case 4: {
                String sql = "SELECT * FROM view_lbu "
                        + "where idArea=? and idPuesto=? and idTurno=?";

                try {
                    ps = con.prepareStatement(sql);
                    ps.setInt(1, mod.getId_Area());
                    ps.setInt(2, mod.getId_Puesto());
                    ps.setInt(3, mod.getId_Turno());
                    rs = ps.executeQuery();

                    while (rs.next()) {
                        LBU tbr = new LBU();
                        tbr.setNombre_Area(rs.getString("Nombre_Area"));
                        tbr.setNombre_Supervisor(rs.getString("Nombre_Supervisor"));
                        tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                        tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                        tbr.setPropuesto_Trabajadores(rs.getInt("Propuesto_Trabajadores"));
                        tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                        tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                        tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                        lbu.add(tbr);
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
                } finally {
                    try {
                        con.close();
                    } catch (SQLException ex) {
                        Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
                return lbu;
            }
        }
        return null;
    }

    public static List<Curso> buscarTablaCursos(String texto) {
        List<Curso> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from view_curso "
                + "WHERE nombre_curso LIKE '%" + texto + "%'"
                + "ORDER BY nombre_curso ASC";

        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Curso tbr = new Curso();
                tbr.setNombre_Curso(rs.getString("nombre_curso"));
                tbr.setNombre_Tipo_Curso(rs.getString("tipo_curso"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<Curso> buscarTablaCursosTipo(String texto) {
        List<Curso> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from view_curso "
                + "WHERE idtipo_curso = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(texto));
            rs = ps.executeQuery();
            while (rs.next()) {
                Curso tbr = new Curso();
                tbr.setNombre_Curso(rs.getString("nombre_curso"));
                tbr.setNombre_Tipo_Curso(rs.getString("tipo_curso"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<HistorialCurso> buscarTablaHistorialCursos(String fecha_inicio) {
        List<HistorialCurso> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "SELECT * FROM sistema_capacitacion.view_historialcursos "
                + "WHERE fecha_inicio = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, DateTools.StringtoMySQL(fecha_inicio));
            rs = ps.executeQuery();
            while (rs.next()) {
                HistorialCurso tbr = new HistorialCurso();
                tbr.setIdHistorialCurso(rs.getInt("idHistorial"));
//                tbr.setNombre_Taller(rs.getString("nombre_Taller"));
                tbr.setIdCurso(rs.getInt("idCurso"));
                tbr.setNombre_Curso(rs.getString("nombre_curso"));
                tbr.setFecha_inicio(DateTools.MySQLtoString(rs.getDate("fecha_inicio")));
                tbr.setFecha_estimada(DateTools.MySQLtoString(rs.getDate("fecha_estimada")));
                tbr.setFecha_cierre(DateTools.MySQLtoString(rs.getDate("fecha_cierre")));
                tbr.setTiempo_estimado(rs.getDouble("duracion_curso"));
                tbr.setNum_asistentes(rs.getInt("num_asistentes"));
                tbr.setHoras_asistente(rs.getDouble("horas_asistentes"));
                tbr.setStatus_curso(rs.getString("estado_curso"));
                lbu.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return lbu;
    }

    public static List<AsistenteCurso> buscarTablaAsistentesCursoTrabajadores(String idHistorial, String texto) {
        List<AsistenteCurso> trabajador = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from view_asistentes_trabajador "
                + "WHERE Folio_Trabajador LIKE '%" + texto + "%'"
                + "OR Nombre_Trabajador LIKE '%" + texto + "%'"
                + "ORDER BY Folio_Trabajador ASC";

        try {

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                AsistenteCurso tbr = new AsistenteCurso();
                tbr.setId(rs.getString("Folio_Trabajador"));
                tbr.setNombre(rs.getString("nombre_trabajador"));
                tbr.setPuesto(rs.getString("nombre_puesto"));
                trabajador.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return trabajador;
    }

    static List<AsistenteCurso> buscarTablaAsistentesCursoSupervisores(String idHistorial, String texto) {

        List<AsistenteCurso> trabajador = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from view_asistentes_supervisor "
                + "WHERE nombre_supervisor LIKE '%" + texto + "%'"
                + "ORDER BY nombre_supervisor ASC";

        try {

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                AsistenteCurso tbr = new AsistenteCurso();
                tbr.setId(rs.getString("idSupervisor"));
                tbr.setNombre(rs.getString("nombre_supervisor"));
                tbr.setPuesto(rs.getString("nombre_area"));
                trabajador.add(tbr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return trabajador;
    }

    public static void cargar() {
        Connection con = conn.getConnection();
        String sql = "INSERT INTO `sistema_capacitacion`.`asistentes_certificados`\n"
                + "(`asistentes_curso_idAsistente`,\n"
                + "`certificado_idcertificado`,\n"
                + "`fecha_certificacion`,\n"
                + "`tipo_certificacion`)\n"
                + "VALUES\n"
                + "(?,?,?,?)";
        try {
            FileInputStream file = new FileInputStream(new File("Y:\\Capacitacion\\Benjamin\\certification.xlsx"));
            XSSFWorkbook wb = new XSSFWorkbook(file);
            //Hoja donde estan los datos
            XSSFSheet hoja = wb.getSheetAt(1);
            int numFilas = 0;

            for (Row fila : hoja) {
                if (fila.getPhysicalNumberOfCells() > 0) {
                    numFilas++;
                }
            }
            
            // a inicia en 0 por que no hay encabezados
            // Nota: si se agregan encabezados el valor de a seria 1
            for (int a = 85; a <= numFilas; a++) {
                Row fila = hoja.getRow(a);
                //Fila con el nombre certificado
                Cell cell = fila.getCell(13);
                String nomCer = cell.getStringCellValue();
                if (nomCer != null && !nomCer.isEmpty()) {
                    ps = con.prepareStatement(sql);
                    //Folio del trabajador
                    ps.setInt(1, (int) fila.getCell(0).getNumericCellValue());
                    int idCer = Integer.parseInt(
                            QueryFuctions.CapturaCondicional(
                                    "certificado", "idcertificado", "nombre_certificado", nomCer));
                    ps.setInt(2, (int) idCer);
                    //Fecha de certificacion
                    Cell cell2 = fila.getCell(12);
                    ps.setString(3, DateTools.ExceltoMySQLfromCell(cell2));
                    //Tipo de la certificacion
                    ps.setString(4, fila.getCell(14).getStringCellValue());
                    System.out.println(ps);
                    ps.execute();
                }
            }
        } catch (SQLException | ParseException | IOException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public static void cargar2() {
        Connection con = conn.getConnection();
        String sql = "INSERT INTO `sistema_capacitacion`.`curso` (`nombre_curso`,`id_tipocurso`) VALUES(?,?)";
        try {

            FileInputStream file = new FileInputStream(new File("Y:\\Capacitacion\\Benjamin\\certification.xlsx"));

            XSSFWorkbook wb = new XSSFWorkbook(file);
            XSSFSheet hoja = wb.getSheetAt(1);

            int numFilas = hoja.getLastRowNum();

            // a inicia en 0 por que no hay encabezados
            // Nota: si se agregan encabezados el valor de a seria 1
            for (int a = 0; a <= numFilas; a++) {
                Row fila = hoja.getRow(a);

                ps = con.prepareStatement(sql);
                ps.setString(1, fila.getCell(0).getStringCellValue());
                ps.setInt(2, 2);
                ps.execute();
            }
        } catch (SQLException | IOException ex) {
            Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
