/*Clase con los metodos que crean una lista de la consulta especial para llenar las tablas*/
package Tables;

import Funtions.DateTools;
import Model.Bajas;
import Model.Conexion;
import Model.LBU;
import Model.Puesto;
import Model.Supervisor;
import Model.Trabajador;
import View.IFrmLBU;
import View.IFrmTrabajador;
import java.awt.Component;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.ToolTipManager;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableRowSorter;

public class CargarTabla {

    public static PreparedStatement ps = null;

    public static ResultSet rs = null;
    public static Conexion conn = new Conexion();

    public static List<Trabajador> cargarTablaTrabajador() throws ParseException {
        List<Trabajador> trabajador = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql = "Select * from view_trabajador";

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
                tbr.setNombre_Area(rs.getString("Nombre_Area"));
                tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(
                        rs.getString("SalarioDiario_Trabajador")));
                trabajador.add(tbr);
            }
        } catch (SQLException e) {
            System.err.println("Error al cargar tabla trabajador: "+e);
        }
        return trabajador;
    }

    public static List<Bajas> cargarTablaBajas() throws ParseException {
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
                tbr.setÁrea_Trabajador(rs.getString("Nombre_Area"));
                tbr.setTurno_Trabajador(rs.getString("Nombre_Turno"));
                tbr.setPuesto_Trabajador(rs.getString("Nombre_Puesto"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(
                        rs.getString("SalarioDiario_Trabajador")));
                bajas.add(tbr);
            }
        } catch (SQLException e) {
            System.err.println("Error al cargar tabla bajas: "+e);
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
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                tbr.setPropuesto_Trabajadores(rs.getInt("Propuesto_Trabajadores"));
                tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                lbu.add(tbr);
            }
        } catch (SQLException e) {
            System.err.println(e);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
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
        } catch (SQLException e) {
            System.err.println(e);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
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
                tbr.setSupervisor(rs.getString("Supervisor"));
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
        } catch (SQLException e) {
            System.err.println("1: " + e);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return lbu;
    }

    public static List<LBU> cargarTablaLBUResumenTrabajador(int a, int b) {
        List<LBU> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql1 = "SET @p2:=?";
        String sql2 = "SET @p3:=?";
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
                lbu.add(tbr);
            }
        } catch (SQLException e) {
            System.err.println("2: " + e);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return lbu;
    }

    public static List<Supervisor> cargarTablaSupervisor() throws ParseException {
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
        } catch (SQLException e) {
            System.err.println(e);
        }
        return supervisor;
    }

    public static List<Puesto> cargarTablaPuesto(LBU modr) {
        List<Puesto> lbu = new ArrayList<>();
        Connection con = conn.getConnection();

        String sql1 = "SET @p1:=?";
        String sql = "SELECT * FROM view_lbu_area";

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
        } catch (SQLException e) {
            System.err.println("2: " + e);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
        return lbu;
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
                try {
                    tbr.setFecha_Antiguedad(DateTools.MySQLtoString(
                            rs.getDate("Fecha_Antiguedad")));
                } catch (ParseException ex) {
                    Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
                }
                tbr.setNombre_Area(rs.getString("Nombre_Area"));
                tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(
                        rs.getString("SalarioDiario_Trabajador")));
                trabajador.add(tbr);
            }
        } catch (SQLException e) {
            System.err.println(e);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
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
                tbr.setCURP_Trabajador(rs.getString("Curp_Trabajador"));
                tbr.setRFC_Trabajador(rs.getString("RFC_Trabajador"));
                try {
                    tbr.setFecha_Antiguedad(DateTools.MySQLtoString(
                            rs.getDate("Fecha_Antiguedad")));
                } catch (ParseException ex) {
                    Logger.getLogger(CargarTabla.class.getName()).log(Level.SEVERE, null, ex);
                }
                tbr.setÁrea_Trabajador(rs.getString("Nombre_Area"));
                tbr.setTurno_Trabajador(rs.getString("Nombre_Turno"));
                tbr.setPuesto_Trabajador(rs.getString("Nombre_Puesto"));
                tbr.setSalarioDiario_Trabajador(Double.valueOf(
                        rs.getString("SalarioDiario_Trabajador")));
                bajas.add(tbr);
            }
        } catch (SQLException e) {
            System.err.println(e);
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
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
                        + "where idArea=? order by id_puesto, id_Turno";

                try {
                    ps = con.prepareStatement(sql);
                    ps.setInt(1, mod.getId_Area());
                    rs = ps.executeQuery();

                    while (rs.next()) {
                        LBU tbr = new LBU();
                        tbr.setNombre_Area(rs.getString("Nombre_Area"));
                        tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                        tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                        tbr.setPropuesto_Trabajadores(rs.getInt("Propuesto_Trabajadores"));
                        tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                        tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                        tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                        lbu.add(tbr);
                    }
                } catch (SQLException e) {
                    System.err.println(e);
                } finally {
                    try {
                        con.close();
                    } catch (SQLException e) {
                        System.err.println(e);
                    }
                }
                return lbu;
            }
            case 2: {
                String sql = "SELECT * FROM view_lbu "
                        + "where idArea=? and id_Turno=? order by id_Puesto";

                try {
                    ps = con.prepareStatement(sql);
                    ps.setInt(1, mod.getId_Area());
                    ps.setInt(2, mod.getId_Turno());
                    rs = ps.executeQuery();

                    while (rs.next()) {
                        LBU tbr = new LBU();
                        tbr.setNombre_Area(rs.getString("Nombre_Area"));
                        tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                        tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                        tbr.setPropuesto_Trabajadores(rs.getInt("Propuesto_Trabajadores"));
                        tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                        tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                        tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                        lbu.add(tbr);
                    }
                } catch (SQLException e) {
                    System.err.println(e);
                } finally {
                    try {
                        con.close();
                    } catch (SQLException e) {
                        System.err.println(e);
                    }
                }
                return lbu;
            }
            case 3: {
                String sql = "SELECT * FROM view_lbu "
                        + "where idArea=? and id_Puesto=? order by id_Turno";

                try {
                    ps = con.prepareStatement(sql);
                    ps.setInt(1, mod.getId_Area());
                    ps.setInt(2, mod.getId_Puesto());
                    rs = ps.executeQuery();

                    while (rs.next()) {
                        LBU tbr = new LBU();
                        tbr.setNombre_Area(rs.getString("Nombre_Area"));
                        tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                        tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                        tbr.setPropuesto_Trabajadores(rs.getInt("Propuesto_Trabajadores"));
                        tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                        tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                        tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                        lbu.add(tbr);
                    }
                } catch (SQLException e) {
                    System.err.println(e);
                } finally {
                    try {
                        con.close();
                    } catch (SQLException e) {
                        System.err.println(e);
                    }
                }
                return lbu;
            }
            case 4: {
                String sql = "SELECT * FROM view_lbu "
                        + "where idArea=? and id_Puesto=? and id_Turno=?";

                try {
                    ps = con.prepareStatement(sql);
                    ps.setInt(1, mod.getId_Area());
                    ps.setInt(2, mod.getId_Puesto());
                    ps.setInt(3, mod.getId_Turno());
                    rs = ps.executeQuery();

                    while (rs.next()) {
                        LBU tbr = new LBU();
                        tbr.setNombre_Area(rs.getString("Nombre_Area"));
                        tbr.setNombre_Puesto(rs.getString("Nombre_Puesto"));
                        tbr.setNombre_Puesto_Ingles(rs.getString("Nombre_Puesto_Ingles"));
                        tbr.setPropuesto_Trabajadores(rs.getInt("Propuesto_Trabajadores"));
                        tbr.setNombre_Turno(rs.getString("Nombre_Turno"));
                        tbr.setFolio_Trabajador(rs.getString("Folio_Trabajador"));
                        tbr.setNombre_Trabajador(rs.getString("Nombre_Trabajador"));
                        lbu.add(tbr);
                    }
                } catch (SQLException e) {
                    System.err.println(e);
                } finally {
                    try {
                        con.close();
                    } catch (SQLException e) {
                        System.err.println(e);
                    }
                }
                return lbu;
            }
        }
        return null;
    }

    public static void disignTrabajador(IFrmTrabajador frm) throws ParseException {
        //Modelo de la tabla personaliza de trabajador
        TableTrabajador Ttbr = new TableTrabajador(CargarTabla.cargarTablaTrabajador());
        frm.jTable_Trabajadores.setModel(Ttbr);

        JTableHeader header = frm.jTable_Trabajadores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        TableColumnModel colum = frm.jTable_Trabajadores.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(300);
        colum.getColumn(2).setPreferredWidth(200);
        colum.getColumn(3).setPreferredWidth(170);
        colum.getColumn(4).setPreferredWidth(100);
        colum.getColumn(5).setPreferredWidth(200);
        colum.getColumn(6).setPreferredWidth(90);
        colum.getColumn(7).setPreferredWidth(300);
        colum.getColumn(8).setPreferredWidth(60);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        frm.jTable_Trabajadores.setRowSorter(sorter);
        frm.jTable_Trabajadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Asignamos un MenuPop en la tabla
        frm.jTable_Trabajadores.setComponentPopupMenu(frm.PopMenu_Trabajador);
    }

    public static void disignTrabajadorB(IFrmTrabajador frm, String texto) {
        //Modelo de la tabla personaliza de trabajador
        TableTrabajador Ttbr = new TableTrabajador(CargarTabla.buscarTablaTrabajador(texto));
        frm.jTable_Trabajadores.setModel(Ttbr);

        JTableHeader header = frm.jTable_Trabajadores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        TableColumnModel colum = frm.jTable_Trabajadores.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(300);
        colum.getColumn(2).setPreferredWidth(200);
        colum.getColumn(3).setPreferredWidth(170);
        colum.getColumn(4).setPreferredWidth(100);
        colum.getColumn(5).setPreferredWidth(200);
        colum.getColumn(6).setPreferredWidth(90);
        colum.getColumn(7).setPreferredWidth(300);
        colum.getColumn(8).setPreferredWidth(60);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        frm.jTable_Trabajadores.setRowSorter(sorter);
        frm.jTable_Trabajadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Asignamos un MenuPop en la tabla
        frm.jTable_Trabajadores.setComponentPopupMenu(frm.PopMenu_Trabajador);
    }

    public static void disignBajas(IFrmTrabajador frm) throws ParseException {
        //Modelo de la tabla abstracta de bajas, llenado por una lista generada 
        //por el metodo cargarTablaBajas
        TableBajas Ttbr = new TableBajas(CargarTabla.cargarTablaBajas());
        //Definimos el modelo a jTable1 en la vista
        frm.jTable_Bajas.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Bajas.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_Bajas.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(300);
        colum.getColumn(2).setPreferredWidth(100);
        colum.getColumn(3).setCellRenderer(createTooltipRenderer());
        colum.getColumn(3).setPreferredWidth(200);
        colum.getColumn(4).setPreferredWidth(100);
        colum.getColumn(5).setPreferredWidth(200);
        colum.getColumn(6).setPreferredWidth(200);
        colum.getColumn(7).setPreferredWidth(60);
        colum.getColumn(8).setPreferredWidth(60);

        ToolTipManager.sharedInstance().registerComponent(frm.jTable_Bajas);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        frm.jTable_Bajas.setRowSorter(sorter);
        frm.jTable_Bajas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Asignamos un MenuPop en la tabla
        frm.jTable_Bajas.setComponentPopupMenu(frm.PopMenu_Baja);
    }

    public static void disignBajasB(IFrmTrabajador frm, String texto) throws ParseException {
        //Modelo de la tabla abstracta de bajas, llenado por una lista generada 
        //por el metodo cargarTablaBajas
        TableBajas Ttbr = new TableBajas(CargarTabla.buscarTablaBajas(texto));
        //Definimos el modelo a jTable1 en la vista
        frm.jTable_Bajas.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Bajas.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_Bajas.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(300);
        colum.getColumn(2).setPreferredWidth(100);
        colum.getColumn(3).setCellRenderer(createTooltipRenderer());
        colum.getColumn(3).setPreferredWidth(200);
        colum.getColumn(4).setPreferredWidth(100);
        colum.getColumn(5).setPreferredWidth(200);
        colum.getColumn(6).setPreferredWidth(200);
        colum.getColumn(7).setPreferredWidth(60);
        colum.getColumn(8).setPreferredWidth(60);

        ToolTipManager.sharedInstance().registerComponent(frm.jTable_Bajas);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        frm.jTable_Bajas.setRowSorter(sorter);
        frm.jTable_Bajas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Asignamos un MenuPop en la tabla
        frm.jTable_Bajas.setComponentPopupMenu(frm.PopMenu_Baja);
    }

    public static void disignLBU(IFrmLBU frm, LBU mod) {
        //Modelo de la tabla personaliza de trabajador
        TableLBU Tlbu = new TableLBU(CargarTabla.cargarTablaLBU());
        frm.jTable_LBU.setModel(Tlbu);

        JTableHeader header = frm.jTable_LBU.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        TableColumnModel colum = frm.jTable_LBU.getColumnModel();
        colum.getColumn(0).setPreferredWidth(100);
        colum.getColumn(1).setPreferredWidth(200);
        colum.getColumn(2).setPreferredWidth(100);
        colum.getColumn(3).setPreferredWidth(80);
        colum.getColumn(4).setPreferredWidth(80);
        colum.getColumn(5).setPreferredWidth(80);
        colum.getColumn(6).setPreferredWidth(300);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Tlbu);
        frm.jTable_LBU.setRowSorter(sorter);
    }

    public static void disignLBUB(IFrmLBU frm, LBU mod, int i) {
        //Modelo de la tabla personaliza de trabajador
        TableLBU Tlbu = new TableLBU(CargarTabla.buscarTablaLBU(mod, i));
        frm.jTable_LBU.setModel(Tlbu);

        JTableHeader header = frm.jTable_LBU.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        TableColumnModel colum = frm.jTable_LBU.getColumnModel();
        colum.getColumn(0).setPreferredWidth(100);
        colum.getColumn(1).setPreferredWidth(200);
        colum.getColumn(2).setPreferredWidth(100);
        colum.getColumn(3).setPreferredWidth(80);
        colum.getColumn(4).setPreferredWidth(80);
        colum.getColumn(5).setPreferredWidth(80);
        colum.getColumn(6).setPreferredWidth(300);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Tlbu);
        frm.jTable_LBU.setRowSorter(sorter);
    }

    public static void disignLBUTrabajadorArea(JTable frm, int a, int b) {
        //Modelo de la tabla personaliza de trabajador
        TableLBUTbr Tlbu = new TableLBUTbr(CargarTabla.cargarTablaLBUResumenTrabajador(a, b));
        frm.setModel(Tlbu);

        JTableHeader header = frm.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        TableColumnModel colum = frm.getColumnModel();
        colum.getColumn(0).setPreferredWidth(50);
        colum.getColumn(1).setPreferredWidth(50);
        colum.getColumn(2).setPreferredWidth(300);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Tlbu);
        frm.setRowSorter(sorter);
    }

    public static void disignSupervisor(IFrmLBU frm) throws ParseException{
        //Modelo de la tabla abstracta de bajas, llenado por una lista generada 
        //por el metodo cargarTablaBajas
        TableSupervisor Ttbr = new TableSupervisor(CargarTabla.cargarTablaSupervisor());
        //Definimos el modelo a jTable1 en la vista
        frm.jTable1.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable1.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable1.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(300);
        colum.getColumn(2).setPreferredWidth(100);
        colum.getColumn(3).setPreferredWidth(200);

        ToolTipManager.sharedInstance().registerComponent(frm.jTable1);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        frm.jTable1.setRowSorter(sorter);
        frm.jTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    public static DefaultTableCellRenderer createTooltipRenderer() {
        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (c instanceof JComponent && value != null && !value.toString().isEmpty()) {
                    JComponent jc = (JComponent) c;
                    jc.setToolTipText(value.toString());
                }
                return c;
            }
        };
    }
}
