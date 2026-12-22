package Tables;

import Model.LBU;
import Model.Trabajador;
import Subviews.IFrmAsistenteCurso;
import Subviews.SubMenuItem;
import View.IFrmAreasPuestos;
import View.IFrmCapacitaciones;
import View.IFrmLBU;
import View.IFrmTrabajador;
import java.awt.Color;
import java.awt.Component;
import java.util.List;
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
        TableTrabajador Ttbr = new TableTrabajador(CargarTabla.cargarTablaTrabajador());
        JTable table = frm.jTable_Trabajadores;

        if (table.getModel() instanceof TableTrabajador) {
            // Obtener el modelo actual de la tabla
            TableTrabajador modelo = (TableTrabajador) table.getModel();
            // Actualizar la lista de trabajadores en el modelo existente
            modelo.trabajador = CargarTabla.cargarTablaTrabajador();
            // Notificar al modelo y a la tabla que los datos han cambiado
            modelo.fireTableDataChanged();
            table.repaint();
        }
        table.setModel(Ttbr);

        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        // Asignar el renderer personalizado a todas las columnas
        for (int i = 0; i < table.getColumnModel().getColumnCount(); i++) {
            TableColumn column = table.getColumnModel().getColumn(i);
            column.setCellRenderer(Ttbr.getStatusRenderer());
        }

        TableColumnModel colum = table.getColumnModel();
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

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Asignamos un MenuPop en la tabla
        table.setComponentPopupMenu(frm.PopMenu_Trabajador);
        table.repaint();
    }

    public static void designTrabajadorB(IFrmTrabajador frm, String texto) {
//        Modelo de la tabla personaliza de trabajador
        List<Trabajador> trabajadores = CargarTabla.buscarTablaTrabajador(texto);
        TableTrabajador Ttbr = new TableTrabajador(trabajadores);
        JTable table = frm.jTable_Trabajadores;
        table.setModel(Ttbr);

        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        //Asignar el renderer personalizado a todas las columnas
        for (int i = 0; i < table.getColumnModel().getColumnCount(); i++) {
            TableColumn column = table.getColumnModel().getColumn(i);
            column.setCellRenderer(Ttbr.getStatusRenderer());
        }

        TableColumnModel colum = table.getColumnModel();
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
        table.setRowSorter(sorter);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
//        Asignamos un MenuPop en la tabla
        table.setComponentPopupMenu(frm.PopMenu_Trabajador);
    }

    public static void designTrabajadorBStatus(IFrmTrabajador frm, String texto) {
//        Modelo de la tabla personaliza de trabajador
        List<Trabajador> trabajadores = CargarTabla.buscarTablaTrabajadorStatus(texto);
        TableTrabajador Ttbr = new TableTrabajador(trabajadores);
        JTable table = frm.jTable_Trabajadores;
        table.setModel(Ttbr);

        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

//         Asignar el renderer personalizado a todas las columnas
        for (int i = 0; i < table.getColumnModel().getColumnCount(); i++) {
            TableColumn column = table.getColumnModel().getColumn(i);
            column.setCellRenderer(Ttbr.getStatusRenderer());
        }

        TableColumnModel colum = table.getColumnModel();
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
        table.setRowSorter(sorter);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
//        Asignamos un MenuPop en la tabla
        table.setComponentPopupMenu(frm.PopMenu_Trabajador);
    }

    public static void designBajas(IFrmTrabajador frm) {
        //Modelo de la tabla abstracta de bajas, llenado por una lista generada 
        //por el metodo cargarTablaBajas
        TableBajas Ttbr = new TableBajas(CargarTabla.cargarTablaBajas());
        //Definimos el modelo a jTable1 en la vista
        JTable table = frm.jTable_Bajas;
        table.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        //Difino diseño de la columnas 
        TableColumnModel colum = table.getColumnModel();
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

        ToolTipManager.sharedInstance().registerComponent(table);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        table.setRowSorter(sorter);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Asignamos un MenuPop en la tabla
        table.setComponentPopupMenu(frm.PopMenu_Baja);
    }

    public static void designBajasB(IFrmTrabajador frm, String texto) {
        //Modelo de la tabla abstracta de bajas, llenado por una lista generada 
        //por el metodo cargarTablaBajas
        TableBajas Ttbr = new TableBajas(CargarTabla.buscarTablaBajas(texto));
        //Definimos el modelo a jTable1 en la vista
        JTable table = frm.jTable_Bajas;
        table.setModel(Ttbr);

        //Defino un diseño para el encabezado de la tabla
        //Defino un diseño para el encabezado de la tabla
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        //Difino diseño de la columnas 
        TableColumnModel colum = table.getColumnModel();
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

        ToolTipManager.sharedInstance().registerComponent(table);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        table.setRowSorter(sorter);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //Asignamos un MenuPop en la tabla
        table.setComponentPopupMenu(frm.PopMenu_Baja);
    }

    public static void designLBU(IFrmLBU frm, LBU mod) {
        //Modelo de la tabla personaliza de trabajador
        TableLBU Tlbu = new TableLBU(CargarTabla.cargarTablaLBU());
        JTable table = frm.jTable_LBU;
        table.setModel(Tlbu);

        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        TableColumnModel colum = table.getColumnModel();
        colum.getColumn(0).setPreferredWidth(100);
        colum.getColumn(1).setPreferredWidth(100);
        colum.getColumn(2).setPreferredWidth(200);
        colum.getColumn(3).setPreferredWidth(100);
        colum.getColumn(4).setPreferredWidth(80);
        colum.getColumn(5).setPreferredWidth(80);
        colum.getColumn(6).setPreferredWidth(80);
        colum.getColumn(7).setPreferredWidth(300);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Tlbu);
        table.setRowSorter(sorter);
    }

    public static void designLBUB(IFrmLBU frm, LBU mod, int i) {
        //Modelo de la tabla personaliza de trabajador
        TableLBU Tlbu = new TableLBU(CargarTabla.buscarTablaLBU(mod, i));
        JTable table = frm.jTable_LBU;
        table.setModel(Tlbu);

        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        TableColumnModel colum = table.getColumnModel();
        colum.getColumn(0).setPreferredWidth(100);
        colum.getColumn(1).setPreferredWidth(100);
        colum.getColumn(2).setPreferredWidth(200);
        colum.getColumn(3).setPreferredWidth(100);
        colum.getColumn(4).setPreferredWidth(80);
        colum.getColumn(5).setPreferredWidth(80);
        colum.getColumn(6).setPreferredWidth(80);
        colum.getColumn(7).setPreferredWidth(300);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Tlbu);
        table.setRowSorter(sorter);
    }

    public static void designLBUTrabajadorArea(SubMenuItem frm, int a, int b) {
        //Modelo de la tabla personaliza de trabajador
        TableLBUTrabajador Tlbu = new TableLBUTrabajador(CargarTabla.cargarTablaLBUResumenTrabajador(a, b));
        JTable table = frm.jTable_Trabajadores_Supervisor;
        table.setModel(Tlbu);

        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        TableColumnModel colum = table.getColumnModel();
        colum.getColumn(0).setPreferredWidth(50);
        colum.getColumn(1).setPreferredWidth(50);
        colum.getColumn(2).setPreferredWidth(300);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Tlbu);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowSorter(sorter);
        table.repaint();
    }

    public static void designSupervisor(IFrmLBU frm) {
        //Modelo de la tabla abstracta de bajas, llenado por una lista generada 
        //por el metodo cargarTablaBajas
        TableSupervisor Ttbr = new TableSupervisor(CargarTabla.cargarTablaSupervisor());
        JTable table = frm.jTable1;
        table.setModel(Ttbr);

        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        //Difino diseño de la columnas 
        TableColumnModel colum = table.getColumnModel();
        colum.getColumn(0).setPreferredWidth(200);
        colum.getColumn(1).setPreferredWidth(60);
        colum.getColumn(2).setPreferredWidth(300);
        colum.getColumn(3).setPreferredWidth(60);

        ToolTipManager.sharedInstance().registerComponent(table);

        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<AbstractTableModel>(Ttbr);
        table.setRowSorter(sorter);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    public static void designSupervisorEdit(IFrmTrabajador frm) {
        //Modelo de la tabla abstracta de bajas, llenado por una lista generada 
        //por el metodo cargarTablaBajas
        TableSupervisorEdit Ttbr = new TableSupervisorEdit(CargarTabla.cargarTablaSupervisorEdit());
        //Definimos el modelo a jTable1 en la vista
        JTable table = frm.jTable_Supervisores;
        table.setModel(Ttbr);

        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        //Difino diseño de la columnas 
        TableColumnModel colum = table.getColumnModel();
        colum.getColumn(0).setPreferredWidth(100);
        ToolTipManager.sharedInstance().registerComponent(table);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentPopupMenu(frm.PopMenu_Supervisor);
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

        // Establecer la selección de una sola fila y el menú emergente
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentPopupMenu(frm.PopMenu_Area);
    }

    public static void designCursos(IFrmCapacitaciones frm) {
        // Cargar los datos de la tabla de áreas
        TablaCurso tableModel = new TablaCurso(CargarTabla.cargarTablaCursos());
        JTable table = frm.jTable_Cursos;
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
        columnModel.getColumn(0).setPreferredWidth(120);
        columnModel.getColumn(0).setCellRenderer(createTooltipRenderer());
        columnModel.getColumn(1).setCellRenderer(createTooltipRenderer());

        // Establecer la selección de una sola fila y el menú emergente
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentPopupMenu(frm.PopMenu_Curso);
    }

    public static void designCursosB(IFrmCapacitaciones frm, String texto) {
        // Cargar los datos de la tabla de áreas
        TablaCurso tableModel = new TablaCurso(CargarTabla.buscarTablaCursos(texto));
        JTable table = frm.jTable_Cursos;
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
        columnModel.getColumn(0).setPreferredWidth(120);
        columnModel.getColumn(0).setCellRenderer(createTooltipRenderer());
        columnModel.getColumn(1).setCellRenderer(createTooltipRenderer());

        // Establecer la selección de una sola fila y el menú emergente
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentPopupMenu(frm.PopMenu_Curso);
    }

    public static void designCursosBTipo(IFrmCapacitaciones frm, String texto) {
        // Cargar los datos de la tabla de áreas
        TablaCurso tableModel = new TablaCurso(CargarTabla.buscarTablaCursosTipo(texto));
        JTable table = frm.jTable_Cursos;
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
        columnModel.getColumn(0).setPreferredWidth(120);
        columnModel.getColumn(0).setCellRenderer(createTooltipRenderer());
        columnModel.getColumn(1).setCellRenderer(createTooltipRenderer());

        // Establecer la selección de una sola fila y el menú emergente
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentPopupMenu(frm.PopMenu_Curso);
    }

    public static void designAllHistorialCursos(IFrmCapacitaciones frm) {
        TableHistorialCursos tableModel = new TableHistorialCursos(CargarTabla.cargarTablaHistorialCursos());
        JTable table = frm.JTable_HistorialCurso;
        table.setModel(tableModel);
        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        TableColumnModel colum = table.getColumnModel();
        colum.getColumn(0).setPreferredWidth(20);
        colum.getColumn(1).setPreferredWidth(150);
        colum.getColumn(1).setCellRenderer(createTooltipRenderer());

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentPopupMenu(frm.PopMenu_HistorialCurso);
    }

    public static void designAllHistorialCursosB(String fecha_inicio, IFrmCapacitaciones frm) {
        TableHistorialCursos tableModel = new TableHistorialCursos(CargarTabla.buscarTablaHistorialCursos(fecha_inicio));
        JTable table = frm.JTable_HistorialCurso;
        table.setModel(tableModel);
        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        TableColumnModel colum = table.getColumnModel();
        colum.getColumn(0).setPreferredWidth(20);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentPopupMenu(frm.PopMenu_HistorialCurso);
    }

    public static void designHistorialCurso(IFrmCapacitaciones frm, int idCurso) {
        TableHistorialCurso tableModel = new TableHistorialCurso(CargarTabla.cargarTablaHistorialCurso(idCurso));
        JTable table = frm.JTable_HistorialCurso;
        table.setModel(tableModel);
        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        TableColumnModel colum = table.getColumnModel();
        colum.getColumn(0).setPreferredWidth(20);
        table.setEnabled(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentPopupMenu(frm.PopMenu_HistorialCurso);
    }

    public static void designAsistentesCurso(IFrmCapacitaciones frm, int idCurso) {
        TableAsistentesCurso tableModel = new TableAsistentesCurso(CargarTabla.cargarTablaAsistentesCurso(idCurso));
        JTable table = frm.jTable_Asistentes_Curso;
        table.setModel(tableModel);
        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentPopupMenu(frm.PopMenu_AsistenteCurso);
    }

    public static void designPuestos(IFrmAreasPuestos frm) {
        TablePuestoArea Ttbr = new TablePuestoArea(CargarTabla.cargarTablaPuestos());
        JTable table = frm.jTable_Puestos;
        table.setModel(Ttbr);
        //Defino un diseño para el encabezado de la tabla
        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });
        //Difino diseño de la columnas
        TableColumnModel colum = frm.jTable_Puestos.getColumnModel();
        colum.getColumn(0).setPreferredWidth(200);
        colum.getColumn(1).setPreferredWidth(200);
        frm.jTable_Puestos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        frm.jTable_Puestos.setComponentPopupMenu(frm.PopMenu_Puesto);
    }

    public static void designPuestosArea(IFrmAreasPuestos frm, int idArea) {
        TablePuestoArea Ttbr = new TablePuestoArea(CargarTabla.cargarTablaPuestoArea(idArea));
        JTable table = frm.jTable_Puestos;
        table.setModel(Ttbr);
        //Defino un diseño para el encabezado de la tabla
        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });
        //Difino diseño de la columnas
        TableColumnModel colum = frm.jTable_Puestos.getColumnModel();
        colum.getColumn(0).setPreferredWidth(200);
        colum.getColumn(1).setPreferredWidth(200);
        frm.jTable_Puestos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        frm.jTable_Puestos.setComponentPopupMenu(frm.PopMenu_Puesto);
    }

    public static void designAsistentesTrabajadores(IFrmAsistenteCurso frm, String idHistorial) {
        TableAsistentesTrabajador tableModel = new TableAsistentesTrabajador(
                CargarTabla.cargarTablaAsistentesCursoTrabajadores(idHistorial));
        JTable table = frm.jTable_Trabajadores;
        table.setModel(tableModel);
        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });
        table.setComponentPopupMenu(frm.PopMenu_TrabajadorCapacitacion);
    }

    public static void designAsistentesSupervisores(IFrmAsistenteCurso frm, String idHistorial) {
        TableAsistentesSupervisor tableModel = new TableAsistentesSupervisor(
                CargarTabla.cargarTablaAsistentesCursoSupervisores(idHistorial));
        JTable table = frm.jTable_Trabajadores1;
        table.setModel(tableModel);
        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });
        table.setComponentPopupMenu(frm.PopMenu_SupervisorCapacitacion);
    }

    public static void designAsistentesTrabajadoresB(IFrmAsistenteCurso frm, String idHistorial, String texto) {
        TableAsistentesTrabajador tableModel = new TableAsistentesTrabajador(
                CargarTabla.buscarTablaAsistentesCursoTrabajadores(idHistorial, texto));
        JTable table = frm.jTable_Trabajadores;
        table.setModel(tableModel);
        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });
    }

    public static void designAsistentesSupervisoresB(IFrmAsistenteCurso frm, String idHistorial, String texto) {
        TableAsistentesSupervisor tableModel = new TableAsistentesSupervisor(
                CargarTabla.buscarTablaAsistentesCursoSupervisores(idHistorial, texto));
        JTable table = frm.jTable_Trabajadores1;
        table.setModel(tableModel);
        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });
    }

    public static void designRequerimientosCurso(IFrmCapacitaciones frm, String idCurso) {
        TableRequerimientosCurso tableModel = new TableRequerimientosCurso(
                CargarTabla.cargarTablaRequerimientosCurso(idCurso));
        JTable table = frm.JTable_requerimientos_curso;
        table.setModel(tableModel);
        // Alinear el texto del encabezado al centro
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setBackground(new Color(175, 196, 174));
                setHorizontalAlignment(JLabel.CENTER);
            }
        });
        //Difino diseño de la columnas
        TableColumnModel colum = table.getColumnModel();
        colum.getColumn(0).setPreferredWidth(10);
        colum.getColumn(1).setPreferredWidth(200);
        colum.getColumn(2).setPreferredWidth(200);

        table.setComponentPopupMenu(frm.PopMenu_RequerimientoCurso);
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
