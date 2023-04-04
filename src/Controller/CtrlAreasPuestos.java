//Controlador de la ventana Areas y Puestos
//Recibe la estructura grafica de Frame AreasPuestos
/*Esta vista permite gestionar las Areas que existen en la empresa, asi 
tambien adminitrar los puestos asignados a cada uno de ellas*/
package Controller;

import ContextController.ContextoAreasPuestos;
import ContextController.ContextoEditarArea;
import ContextController.ContextoEditarPuesto;
import Funtions.QueryFuctions;
import Funtions.ViewTools;
import Model.Area;
import Querys.ConsultasArea;
import Querys.ConsultasPuesto;
import Model.Puesto;
import Tables.DesignTabla;
import View.FrmAdministrador;
import View.IFrmAreasPuestos;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class CtrlAreasPuestos implements ActionListener, ListSelectionListener {

    private final Area modelo_Area;
    private final ConsultasArea consultas_Area;
    private final Puesto modelo_Puesto;
    private final ConsultasPuesto consultas_Puesto;
    private final IFrmAreasPuestos frame_AreaPuestos;
    private final FrmAdministrador frmA;

    //Relación Controlador-Vista
    public CtrlAreasPuestos(ContextoAreasPuestos contexto) {
        this.modelo_Area = contexto.modeloArea;
        this.consultas_Area = contexto.consultasArea;
        this.modelo_Puesto = contexto.modeloPuesto;
        this.consultas_Puesto = contexto.consultasPuesto;
        this.frame_AreaPuestos = contexto.ventanaAreasPuestos;
        this.frmA = contexto.ventanaAdministrador;
        this.frame_AreaPuestos.ItemModificarA.addActionListener(this);
        this.frame_AreaPuestos.ItemModificarP.addActionListener(this);
        this.frame_AreaPuestos.ItemAgregarA.addActionListener(this);
        this.frame_AreaPuestos.ItemAgregarP.addActionListener(this);
        this.frame_AreaPuestos.ItemEliminarA.addActionListener(this);
        this.frame_AreaPuestos.ItemEliminarP.addActionListener(this);
        this.frame_AreaPuestos.btn_act1.addActionListener(this);
        this.frame_AreaPuestos.btn_act2.addActionListener(this);
        this.frame_AreaPuestos.btn_agregarArea.addActionListener(this);
        this.frame_AreaPuestos.btn_agregarPuesto.addActionListener(this);
        this.frame_AreaPuestos.jTable_Areas.getSelectionModel().addListSelectionListener(this);
    }

    //Metodo de Arranque
    public void iniciar() throws ParseException {
        //Metodos para gestionar la UI (Interfaz de Usuario)
        setWindowProperties();

        //Modelos para las Tablas
        DesignTabla.designAreas(frame_AreaPuestos);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Accion para los botones que abren la ventana de agregar Area
        List<Object> validSourcesAgregarArea = Arrays.asList(frame_AreaPuestos.btn_agregarArea, frame_AreaPuestos.ItemAgregarA);
        if (validSourcesAgregarArea.contains(e.getSource())) {
            try {
                String txtBoton = "Guardar";
                ContextoEditarArea contexto = new ContextoEditarArea(txtBoton, 0);
                CtrlEditarArea ctrl = new CtrlEditarArea(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarArea);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE,
                        "Error al llamar el metodo EditarArea: ", ex);
            }
        }

        //Accion para los botones que abren la ventana de modificar Area
        if (e.getSource() == frame_AreaPuestos.ItemModificarA) {
            try {
                String Area = frame_AreaPuestos.jTable_Areas.getValueAt(
                        frame_AreaPuestos.jTable_Areas.getSelectedRow(), 0).toString();
                int folio = Integer.parseInt(QueryFuctions.Capturar("Area", "idArea", "Nombre_Area", Area));
                String txtBoton = "Actualizar";
                ContextoEditarArea contexto = new ContextoEditarArea(txtBoton, folio);
                CtrlEditarArea ctrl = new CtrlEditarArea(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarArea);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE,
                        "Error al llamar el metodo EditarArea: ", ex);
            }
        }

        //Accion para los botones que eliminan un Area
        if (e.getSource() == frame_AreaPuestos.ItemEliminarA) {
            try {
                String Area = frame_AreaPuestos.jTable_Areas.getValueAt(
                        frame_AreaPuestos.jTable_Areas.getSelectedRow(), 0).toString();
                modelo_Area.setIdArea(Integer.parseInt(QueryFuctions.Capturar("area", "idArea", "Nombre_Area", Area)));
                //Llamada a la funcion de modificar enviando los datos guardados en la instacia
                int option = JOptionPane.showConfirmDialog(null, "¿Seguro de dar de baja esta Área?");
                if (option == JOptionPane.OK_OPTION) {
                    if (consultas_Area.eliminar(modelo_Area)) {
                        JOptionPane.showMessageDialog(null, "Área eliminada");
                        DesignTabla.designAreas(frame_AreaPuestos);
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al eliminar área");
                    }
                }
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE,
                        "Error al ejecutar la eliminacion del Area", ex);
            }
        }

        //Accion para los botones que abren la ventana agregar Puesto
        List<Object> validSourcesAgregarPuesto = Arrays.asList(frame_AreaPuestos.btn_agregarPuesto, frame_AreaPuestos.ItemAgregarP);
        if (validSourcesAgregarPuesto.contains(e.getSource())) {
            try {
                String txtBoton = "Guardar";
                ContextoEditarPuesto contexto = new ContextoEditarPuesto(txtBoton, 0);
                CtrlEditarPuesto ctrl = new CtrlEditarPuesto(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarPuesto);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE,
                        "Error al llamar el metodo EditarArea: ", ex);
            }
        }

        //Accion para los botones que abren la ventana modificar Puesto
        if (e.getSource() == frame_AreaPuestos.ItemModificarP) {
            try {
                String Puesto = frame_AreaPuestos.jTable_Puestos.getValueAt(
                        frame_AreaPuestos.jTable_Puestos.getSelectedRow(), 0).toString();
                int folio = Integer.parseInt(QueryFuctions.Capturar("Puesto", "idPuesto", "Nombre_Puesto", Puesto));
                String txtBoton = "Actualizar";
                ContextoEditarPuesto contexto = new ContextoEditarPuesto(txtBoton, folio);
                CtrlEditarPuesto ctrl = new CtrlEditarPuesto(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarPuesto);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE,
                        "Error al llamar el metodo EditarPuesto: ", ex);
            }
        }

        //Accion para los botones que eliminan un Puesto
        if (e.getSource() == frame_AreaPuestos.ItemEliminarP) {
            try {
                String Puesto = frame_AreaPuestos.jTable_Puestos.getValueAt(
                        frame_AreaPuestos.jTable_Puestos.getSelectedRow(), 0).toString();
                modelo_Puesto.setIdPuesto(Integer.parseInt(QueryFuctions.Capturar("puesto", "idPuesto", "Nombre_Puesto", Puesto)));
                //Llamada a la funcion de modificar enviando los datos guardados en la instacia
                int option = JOptionPane.showConfirmDialog(null, "¿Seguro de dar de baja esta Área?");
                if (option == JOptionPane.OK_OPTION) {
                    if (consultas_Puesto.eliminar(modelo_Puesto)) {
                        JOptionPane.showMessageDialog(null, "Puesto eliminado");
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al eliminar puesto");
                    }
                }
            } catch (SQLException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE,
                        "Error al ejecutar eliminacion del Puesto", ex);
            }
        }

        //Accion para los botones que actualizan la tabla Areas
        List<Object> validSourcesActualizarArea = Arrays.asList(frame_AreaPuestos.btn_act1);
        if (validSourcesActualizarArea.contains(e.getSource())) {
            try {
                DesignTabla.designAreas(frame_AreaPuestos);
            } catch (ParseException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        //Accion para los botones que actualizan la tabla Puestos
        List<Object> validSourcesActualizarPuesto = Arrays.asList(frame_AreaPuestos.btn_act2);
        if (validSourcesActualizarPuesto.contains(e.getSource())) {
            try {
                String Area = frame_AreaPuestos.jTable_Areas.getValueAt(
                        frame_AreaPuestos.jTable_Areas.getSelectedRow(), 0).toString();
                int idArea = Integer.parseInt(QueryFuctions.Capturar("area", "idArea", "nombre_Area", Area));
                DesignTabla.designPuestosArea(frame_AreaPuestos, idArea);
            } catch (ParseException | SQLException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private void setWindowProperties() {
        frame_AreaPuestos.setTitle("Área y Puestos");
        frame_AreaPuestos.setSize(815, 615);
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (frame_AreaPuestos.jTable_Areas.getSelectedRow() >= 0
                && frame_AreaPuestos.jTable_Areas.getSelectedRow() < frame_AreaPuestos.jTable_Areas.getRowCount()) {
            String Area = frame_AreaPuestos.jTable_Areas.getValueAt(
                    frame_AreaPuestos.jTable_Areas.getSelectedRow(), 0).toString();

            try {
                int idArea = Integer.parseInt(QueryFuctions.Capturar("area", "idArea", "nombre_Area", Area));
                DesignTabla.designPuestosArea(frame_AreaPuestos, idArea);

            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlAreasPuestos.class
                        .getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
