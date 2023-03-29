package Tables;

import Model.LBU;
import Subviews.IFrmTrabajadorCapacitacion;
import Subviews.SubMenuItem;
import View.IFrmAreasPuestos;
import View.IFrmCapacitaciones;
import View.IFrmLBU;
import View.IFrmTrabajador;
import java.awt.Component;
import java.sql.SQLException;
import java.text.ParseException;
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

public class DesingTabla {

    public static void disignTrabajador(IFrmTrabajador frm) throws ParseException {
        //Modelo de la tabla personaliza de trabajador
        TableTrabajador Ttbr = new TableTrabajador(CargarTabla.cargarTablaTrabajador());
        frm.jTable_Trabajadores.setModel(Ttbr);

        JTableHeader header = frm.jTable_Trabajadores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        frm.jTable_Trabajadores.setDefaultRenderer(String.class, centerRenderer);

        TableColumnModel colum = frm.jTable_Trabajadores.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setCellRenderer(createTooltipRenderer());
        colum.getColumn(1).setPreferredWidth(200);
        colum.getColumn(2).setCellRenderer(createTooltipRenderer());
        colum.getColumn(2).setPreferredWidth(170);
        colum.getColumn(3).setCellRenderer(createTooltipRenderer());
        colum.getColumn(3).setPreferredWidth(170);
        colum.getColumn(4).setPreferredWidth(100);
        colum.getColumn(5).setCellRenderer(createTooltipRenderer());
        colum.getColumn(5).setPreferredWidth(200);
        colum.getColumn(6).setCellRenderer(createTooltipRenderer());
        colum.getColumn(6).setPreferredWidth(100);
        colum.getColumn(7).setPreferredWidth(70);
        colum.getColumn(8).setCellRenderer(createTooltipRenderer());
        colum.getColumn(8).setPreferredWidth(200);
        colum.getColumn(9).setPreferredWidth(60);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        frm.jTable_Trabajadores.setRowSorter(sorter);

        frm.jTable_Trabajadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Asignamos un MenuPop en la tabla
        frm.jTable_Trabajadores.setComponentPopupMenu(frm.PopMenu_Trabajador);
    }

    public static void disignTrabajadorB(IFrmTrabajador frm, String texto) throws ParseException {
        //Modelo de la tabla personaliza de trabajador
        TableTrabajador Ttbr = new TableTrabajador(CargarTabla.buscarTablaTrabajador(texto));
        frm.jTable_Trabajadores.setModel(Ttbr);

        JTableHeader header = frm.jTable_Trabajadores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        TableColumnModel colum = frm.jTable_Trabajadores.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setCellRenderer(createTooltipRenderer());
        colum.getColumn(1).setPreferredWidth(200);
        colum.getColumn(2).setCellRenderer(createTooltipRenderer());
        colum.getColumn(2).setPreferredWidth(170);
        colum.getColumn(3).setCellRenderer(createTooltipRenderer());
        colum.getColumn(3).setPreferredWidth(170);
        colum.getColumn(4).setPreferredWidth(100);
        colum.getColumn(5).setCellRenderer(createTooltipRenderer());
        colum.getColumn(5).setPreferredWidth(200);
        colum.getColumn(6).setCellRenderer(createTooltipRenderer());
        colum.getColumn(6).setPreferredWidth(100);
        colum.getColumn(7).setPreferredWidth(70);
        colum.getColumn(8).setCellRenderer(createTooltipRenderer());
        colum.getColumn(8).setPreferredWidth(200);
        colum.getColumn(9).setPreferredWidth(60);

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
        colum.getColumn(7).setPreferredWidth(100);
        colum.getColumn(8).setPreferredWidth(60);
        colum.getColumn(9).setPreferredWidth(60);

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
        colum.getColumn(7).setPreferredWidth(100);
        colum.getColumn(8).setPreferredWidth(60);
        colum.getColumn(9).setPreferredWidth(60);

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
        colum.getColumn(1).setPreferredWidth(100);
        colum.getColumn(2).setPreferredWidth(200);
        colum.getColumn(3).setPreferredWidth(100);
        colum.getColumn(4).setPreferredWidth(80);
        colum.getColumn(5).setPreferredWidth(80);
        colum.getColumn(6).setPreferredWidth(80);
        colum.getColumn(7).setPreferredWidth(300);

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
        colum.getColumn(1).setPreferredWidth(100);
        colum.getColumn(2).setPreferredWidth(200);
        colum.getColumn(3).setPreferredWidth(100);
        colum.getColumn(4).setPreferredWidth(80);
        colum.getColumn(5).setPreferredWidth(80);
        colum.getColumn(6).setPreferredWidth(80);
        colum.getColumn(7).setPreferredWidth(300);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Tlbu);
        frm.jTable_LBU.setRowSorter(sorter);
    }

    public static void disignLBUTrabajadorArea(SubMenuItem frm, int a, int b) {
        //Modelo de la tabla personaliza de trabajador
        TableLBUTbr Tlbu = new TableLBUTbr(CargarTabla.cargarTablaLBUResumenTrabajador(a, b));
        frm.jTable_Trabajadores_Supervisor.setModel(Tlbu);

        JTableHeader header = frm.jTable_Trabajadores_Supervisor.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        TableColumnModel colum = frm.jTable_Trabajadores_Supervisor.getColumnModel();
        colum.getColumn(0).setPreferredWidth(50);
        colum.getColumn(1).setPreferredWidth(50);
        colum.getColumn(2).setPreferredWidth(300);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Tlbu);
        frm.jTable_Trabajadores_Supervisor.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        frm.jTable_Trabajadores_Supervisor.setRowSorter(sorter);
    }

    public static void disignSupervisor(IFrmLBU frm) throws ParseException {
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
        colum.getColumn(0).setPreferredWidth(200);
        colum.getColumn(1).setPreferredWidth(60);
        colum.getColumn(2).setPreferredWidth(300);
        colum.getColumn(3).setPreferredWidth(60);

        ToolTipManager.sharedInstance().registerComponent(frm.jTable1);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        frm.jTable1.setRowSorter(sorter);
        frm.jTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    public static void disignSupervisorEdit(IFrmTrabajador frm) throws ParseException {
        //Modelo de la tabla abstracta de bajas, llenado por una lista generada 
        //por el metodo cargarTablaBajas
        TableSupervisorEdit Ttbr = new TableSupervisorEdit(CargarTabla.cargarTablaSupervisorEdit());
        //Definimos el modelo a jTable1 en la vista
        frm.jTable_Supervisores.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Supervisores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_Supervisores.getColumnModel();
        colum.getColumn(0).setPreferredWidth(100);
        ToolTipManager.sharedInstance().registerComponent(frm.jTable_Supervisores);

        frm.jTable_Supervisores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        frm.jTable_Supervisores.setComponentPopupMenu(frm.PopMenu_Supervisor);
    }

    public static void disignAreas(IFrmAreasPuestos frm) throws ParseException {
        TableAreas Ttbr = new TableAreas(CargarTabla.cargarTablaArea());
        frm.jTable_Areas.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Areas.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_Areas.getColumnModel();
        colum.getColumn(0).setPreferredWidth(300);

        frm.jTable_Areas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        frm.jTable_Areas.setComponentPopupMenu(frm.PopMenu_Area);
    }

    public static void disignCapacitacion(IFrmCapacitaciones frm) throws ParseException {
        TableCapacitacion Ttbr = new TableCapacitacion(CargarTabla.cargarTablaCapacitacion());
        frm.jTable_Capacitaciones.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Capacitaciones.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_Capacitaciones.getColumnModel();
        colum.getColumn(0).setPreferredWidth(200);
        colum.getColumn(1).setPreferredWidth(300);
        colum.getColumn(2).setPreferredWidth(80);
        colum.getColumn(3).setPreferredWidth(80);
        colum.getColumn(4).setPreferredWidth(60);
        colum.getColumn(5).setPreferredWidth(60);

        frm.jTable_Capacitaciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        frm.jTable_Capacitaciones.setComponentPopupMenu(frm.PopMenu_Capacitacion);
    }

    public static void disignCertificado(IFrmCapacitaciones frm) throws ParseException {
        TableCertificacion Ttbr = new TableCertificacion(CargarTabla.cargarTablaCertificado());
        frm.jTable_Certificaciones.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Certificaciones.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas
        frm.jTable_Certificaciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    public static void disignPuestosArea(IFrmAreasPuestos frm, int idArea) throws ParseException, SQLException {
        TablePuestoArea Ttbr = new TablePuestoArea(CargarTabla.cargarTablaPuestoArea(idArea));
        frm.jTable_Puestos.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Puestos.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_Puestos.getColumnModel();
        colum.getColumn(0).setPreferredWidth(300);
        colum.getColumn(1).setPreferredWidth(300);

        frm.jTable_Puestos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        frm.jTable_Puestos.setComponentPopupMenu(frm.PopMenu_Puesto);
    }

    public static void disignTrabajadorCapacitacion(IFrmCapacitaciones frm, int idCapacitacion) throws ParseException, SQLException {
        TableTrabajadorCapacitacion Ttbr = new TableTrabajadorCapacitacion(CargarTabla.cargarTablaTrabajadorCapacitacion(idCapacitacion));
        frm.jTable_TrabajadoresCapacitacion.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_TrabajadoresCapacitacion.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_TrabajadoresCapacitacion.getColumnModel();
        colum.getColumn(0).setPreferredWidth(30);
        colum.getColumn(1).setPreferredWidth(200);
        colum.getColumn(2).setPreferredWidth(60);

        frm.jTable_TrabajadoresCapacitacion.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        frm.jTable_TrabajadoresCapacitacion.setComponentPopupMenu(frm.PopMenu_TrabajadorCapacitacion);
    }

    public static void disignTrabajadorCapacitacionAgregar(IFrmTrabajadorCapacitacion frm, int idCapacitacion) throws ParseException {
        TableTrabajadorCapacitacion Ttbr = new TableTrabajadorCapacitacion(
                CargarTabla.cargarTablaTrabajadorCapacitacionAgregar(idCapacitacion));
        frm.jTable_Trabajadores.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Trabajadores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_Trabajadores.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(200);

        frm.jTable_Trabajadores.setComponentPopupMenu(frm.PopMenu_TrabajadorCapacitacion);
    }

    public static void disignTrabajadorCapacitacionAgregarB(IFrmTrabajadorCapacitacion frm, int idCapacitacion, String texto) throws ParseException {
        TableTrabajadorCapacitacion Ttbr = new TableTrabajadorCapacitacion(
                CargarTabla.buscarTablaTrabajadorCapacitacionAgregar(idCapacitacion, texto));
        frm.jTable_Trabajadores.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Trabajadores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_Trabajadores.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(200);

        frm.jTable_Trabajadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    }

    public static void disignCertificacion(IFrmCapacitaciones frm, int idCertificado) throws ParseException {
        TableTrabajadorCertificado Ttbr = new TableTrabajadorCertificado(
                CargarTabla.cargarTablaCertificacion(idCertificado));
        frm.jTable_Trabajadores_Certificados.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Trabajadores_Certificados.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_Trabajadores_Certificados.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(200);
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
