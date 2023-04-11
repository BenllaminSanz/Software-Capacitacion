package Tables;

import Funtions.QueryFuctions;
import Model.LBU;
import Model.Trabajador;
import Subviews.IFrmEditarCertificado;
import Subviews.IFrmPuestoCertificado;
import Subviews.IFrmTrabajadorCapacitacion;
import Subviews.SubMenuItem;
import View.IFrmAreasPuestos;
import View.IFrmCapacitaciones;
import View.IFrmLBU;
import View.IFrmTrabajador;
import java.awt.Color;
import java.awt.Component;
import java.util.List;
import javax.swing.CellEditor;
import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.ToolTipManager;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableRowSorter;

public class DesignTabla {

    public static void designTrabajador(IFrmTrabajador frm) {
        //Modelo de la tabla personaliza de trabajador
        List<Trabajador> trabajadores = CargarTabla.cargarTablaTrabajador();
        System.out.println("Lista = " + trabajadores.size());

        TableTrabajador Ttbr = new TableTrabajador(trabajadores);
        System.out.println("Tabla = " + Ttbr.getRowCount());

        if (frm.jTable_Trabajadores.getModel() instanceof TableTrabajador) {
            // Obtener el modelo actual de la tabla
            TableTrabajador modelo = (TableTrabajador) frm.jTable_Trabajadores.getModel();
            // Actualizar la lista de trabajadores en el modelo existente
            modelo.trabajador = trabajadores;
            // Notificar al modelo y a la tabla que los datos han cambiado
            modelo.fireTableDataChanged();
            frm.jTable_Trabajadores.repaint();
        }

        frm.jTable_Trabajadores.setModel(Ttbr);
        System.out.println("UI = " + frm.jTable_Trabajadores.getRowCount());

        JTableHeader header = frm.jTable_Trabajadores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        // Asignar el renderer personalizado a todas las columnas
        for (int i = 0; i < frm.jTable_Trabajadores.getColumnModel().getColumnCount(); i++) {
            TableColumn column = frm.jTable_Trabajadores.getColumnModel().getColumn(i);
            column.setCellRenderer(Ttbr.getStatusRenderer());
        }

        TableColumnModel colum = frm.jTable_Trabajadores.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(200);
        colum.getColumn(2).setPreferredWidth(170);
        colum.getColumn(3).setPreferredWidth(170);
        colum.getColumn(4).setPreferredWidth(100);
        colum.getColumn(5).setPreferredWidth(200);
        colum.getColumn(6).setPreferredWidth(100);
        colum.getColumn(7).setPreferredWidth(70);
        colum.getColumn(8).setPreferredWidth(200);
        colum.getColumn(9).setPreferredWidth(60);

        frm.jTable_Trabajadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Asignamos un MenuPop en la tabla
        frm.jTable_Trabajadores.setComponentPopupMenu(frm.PopMenu_Trabajador);
        frm.repaint();
    }

    public static void designTrabajadorB(IFrmTrabajador frm, String texto) {
//        Modelo de la tabla personaliza de trabajador
        List<Trabajador> trabajadores = CargarTabla.buscarTablaTrabajador(texto);
        TableTrabajador Ttbr = new TableTrabajador(trabajadores);
        frm.jTable_Trabajadores.setModel(Ttbr);

        JTableHeader header = frm.jTable_Trabajadores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

//         Asignar el renderer personalizado a todas las columnas
        for (int i = 0; i < frm.jTable_Trabajadores.getColumnModel().getColumnCount(); i++) {
            TableColumn column = frm.jTable_Trabajadores.getColumnModel().getColumn(i);
            column.setCellRenderer(Ttbr.getStatusRenderer());
        }

        TableColumnModel colum = frm.jTable_Trabajadores.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(200);
        colum.getColumn(2).setPreferredWidth(170);
        colum.getColumn(3).setPreferredWidth(170);
        colum.getColumn(4).setPreferredWidth(100);
        colum.getColumn(5).setPreferredWidth(200);
        colum.getColumn(6).setPreferredWidth(100);
        colum.getColumn(7).setPreferredWidth(70);
        colum.getColumn(8).setPreferredWidth(200);
        colum.getColumn(9).setPreferredWidth(60);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        frm.jTable_Trabajadores.setRowSorter(sorter);
        frm.jTable_Trabajadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
//        Asignamos un MenuPop en la tabla
        frm.jTable_Trabajadores.setComponentPopupMenu(frm.PopMenu_Trabajador);
    }

    public static void designTrabajadorBStatus(IFrmTrabajador frm, String texto) {
//        Modelo de la tabla personaliza de trabajador
        List<Trabajador> trabajadores = CargarTabla.buscarTablaTrabajadorStatus(texto);
        TableTrabajador Ttbr = new TableTrabajador(trabajadores);
        frm.jTable_Trabajadores.setModel(Ttbr);

        JTableHeader header = frm.jTable_Trabajadores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

//         Asignar el renderer personalizado a todas las columnas
        for (int i = 0; i < frm.jTable_Trabajadores.getColumnModel().getColumnCount(); i++) {
            TableColumn column = frm.jTable_Trabajadores.getColumnModel().getColumn(i);
            column.setCellRenderer(Ttbr.getStatusRenderer());
        }

        TableColumnModel colum = frm.jTable_Trabajadores.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(200);
        colum.getColumn(2).setPreferredWidth(170);
        colum.getColumn(3).setPreferredWidth(170);
        colum.getColumn(4).setPreferredWidth(100);
        colum.getColumn(5).setPreferredWidth(200);
        colum.getColumn(6).setPreferredWidth(100);
        colum.getColumn(7).setPreferredWidth(70);
        colum.getColumn(8).setPreferredWidth(200);
        colum.getColumn(9).setPreferredWidth(60);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        frm.jTable_Trabajadores.setRowSorter(sorter);
        frm.jTable_Trabajadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
//        Asignamos un MenuPop en la tabla
        frm.jTable_Trabajadores.setComponentPopupMenu(frm.PopMenu_Trabajador);
    }

    public static void designBajas(IFrmTrabajador frm) {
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

    public static void designBajasB(IFrmTrabajador frm, String texto) {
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

    public static void designLBU(IFrmLBU frm, LBU mod) {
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

    public static void designLBUB(IFrmLBU frm, LBU mod, int i) {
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

    public static void designLBUTrabajadorArea(SubMenuItem frm, int a, int b) {
        //Modelo de la tabla personaliza de trabajador
        TableLBUTrabajador Tlbu = new TableLBUTrabajador(CargarTabla.cargarTablaLBUResumenTrabajador(a, b));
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

    public static void designSupervisor(IFrmLBU frm) {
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

    public static void designSupervisorEdit(IFrmTrabajador frm) {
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

    public static void designAreas(IFrmAreasPuestos frm) {
        // Cargar los datos de la tabla de áreas
        TableAreas tableModel = new TableAreas(CargarTabla.cargarTablaArea());
        JTable table = frm.jTable_Areas;
        table.setModel(tableModel);

        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        // Establecer el ancho preferido de cada columna
        TableColumnModel columnModel = table.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(300);

        // Establecer la selección de una sola fila y el menú emergente
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentPopupMenu(frm.PopMenu_Area);
    }

    public static void designCapacitacion(IFrmCapacitaciones frm) {

        TableCapacitacion Ttbr = new TableCapacitacion(CargarTabla.cargarTablaCapacitacion());
        frm.jTable_Capacitaciones.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Capacitaciones.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas
        TableColumnModel colum = frm.jTable_Capacitaciones.getColumnModel();
        colum.getColumn(0).setPreferredWidth(170);
        colum.getColumn(1).setPreferredWidth(200);
        colum.getColumn(2).setPreferredWidth(70);
        colum.getColumn(3).setPreferredWidth(70);
        colum.getColumn(4).setPreferredWidth(80);

        frm.jTable_Capacitaciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        frm.jTable_Capacitaciones.setComponentPopupMenu(frm.PopMenu_Capacitacion);

    }

    public static void designCertificado(IFrmCapacitaciones frm) {
        TableCertificacion Ttbr = new TableCertificacion(CargarTabla.cargarTablaCertificado());
        frm.jTable_Certificaciones.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Certificaciones.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas
        frm.jTable_Certificaciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        frm.jTable_Certificaciones.setComponentPopupMenu(frm.PorMenu_Certificado);
    }

    public static void designPuestosArea(IFrmAreasPuestos frm, int idArea) {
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

    public static void designPuestosCertificado(IFrmCapacitaciones frm, String Area) {
        TablePuestoArea Ttbr = new TablePuestoArea(CargarTabla.cargarTablaPuestoAreaCertificado(Area));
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
    }

    public static void designPuestos(IFrmCapacitaciones frm) {
        TablePuestoArea Ttbr = new TablePuestoArea(CargarTabla.cargarTablaPuesto());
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
    }

    public static void designTrabajadorCapacitacion(IFrmCapacitaciones frm, int idCapacitacion) {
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

    public static void designTrabajadorCapacitacionAgregar(IFrmTrabajadorCapacitacion frm, int idCapacitacion) {
        TableTrabajadorCapacitacionAgregar Ttbr = new TableTrabajadorCapacitacionAgregar(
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

    public static void designTrabajadorCapacitacionAgregarB(IFrmTrabajadorCapacitacion frm, int idCapacitacion, String texto) {
        TableTrabajadorCapacitacionAgregar Ttbr = new TableTrabajadorCapacitacionAgregar(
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

    public static void designCertificacion(IFrmCapacitaciones frm, int idCertificado) {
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

    public static void designPuestoCertificado(IFrmEditarCertificado frm, int idCertificado) {
        TablePuestoCertificado Ttbr = new TablePuestoCertificado(
                CargarTabla.cargarTablaPuestoCertificado(idCertificado));
        frm.jTable_PuestosCertificado.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_PuestosCertificado.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_PuestosCertificado.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(200);
    }

    public static void designPuestoCertificadoAgregar(IFrmPuestoCertificado frm, int idPuesto) {
        TablePuestoCertificado Ttbr = new TablePuestoCertificado(
                CargarTabla.cargarTablaPuestoCertificadoAgregar(idPuesto));
        frm.jTable_Trabajadores.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Trabajadores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_Trabajadores.getColumnModel();
        colum.getColumn(0).setPreferredWidth(60);
        colum.getColumn(1).setPreferredWidth(200);
    }

    public static void designPuestoCertificadoAgregarFiltrado(IFrmPuestoCertificado frm, int idcertificacion, int area) {
        TablePuestoCertificado Ttbr = new TablePuestoCertificado(
                CargarTabla.cargarTablaPuestoCertificadoAgregarFiltrar(idcertificacion, area));
        frm.jTable_Trabajadores.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = frm.jTable_Trabajadores.getTableHeader();
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(
                JLabel.CENTER);

        //Difino diseño de la columnas 
        TableColumnModel colum = frm.jTable_Trabajadores.getColumnModel();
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
