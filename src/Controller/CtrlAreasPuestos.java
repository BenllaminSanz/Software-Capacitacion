package Controller;

import ContextController.ContextoAreasPuestos;
import ContextController.ContextoEditarArea;
import ContextController.ContextoEditarPuesto;
import Funtions.CbBoxFuctions;
import Funtions.ViewTools;
import Model.Area;
import Model.ConsultasArea;
import Model.ConsultasPuesto;
import Model.Puesto;
import Tables.DesingTabla;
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

    public CtrlAreasPuestos(ContextoAreasPuestos contexto) {
        this.modelo_Area = contexto.mod;
        this.consultas_Area = contexto.modC;
        this.modelo_Puesto = contexto.mod2;
        this.consultas_Puesto = contexto.modC2;
        this.frame_AreaPuestos = contexto.frmT;
        this.frmA = contexto.frame;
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

    public void iniciar() throws ParseException {
        setWindowProperties();
        DesingTabla.disignAreas(frame_AreaPuestos);
    }

    public void actualizar() throws ParseException {
        DesingTabla.disignAreas(frame_AreaPuestos);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        List<Object> validSourcesAgregarArea = Arrays.asList(frame_AreaPuestos.btn_agregarArea, frame_AreaPuestos.ItemAgregarA);
        //Abre la ventana para modificar el trabajador seleccionado
        if (validSourcesAgregarArea.contains(e.getSource())) {
            try {
                String txtBoton = "Guardar";
                ContextoEditarArea contexto = new ContextoEditarArea(txtBoton, 0);
                CtrlEditarArea ctrl = new CtrlEditarArea(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.frm);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE,
                        "Error al llamar el metodo EditarArea: ", ex);
            }
        }

        //Abre la ventana para modificar el trabajador seleccionado
        if (e.getSource() == frame_AreaPuestos.ItemModificarA) {
            try {
                String Area = frame_AreaPuestos.jTable_Areas.getValueAt(
                        frame_AreaPuestos.jTable_Areas.getSelectedRow(), 0).toString();
                int folio = Integer.parseInt(CbBoxFuctions.Capturar("Area", "idArea", "Nombre_Area", Area));
                String txtBoton = "Actualizar";
                ContextoEditarArea contexto = new ContextoEditarArea(txtBoton, folio);
                CtrlEditarArea ctrl = new CtrlEditarArea(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.frm);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE,
                        "Error al llamar el metodo EditarArea: ", ex);
            }
        }

        //Abre la ventana para modificar el trabajador seleccionado
        if (e.getSource() == frame_AreaPuestos.ItemEliminarA) {
            try {
                String Area = frame_AreaPuestos.jTable_Areas.getValueAt(
                        frame_AreaPuestos.jTable_Areas.getSelectedRow(), 0).toString();
                modelo_Area.setIdArea(Integer.parseInt(
                        CbBoxFuctions.Capturar("area", "idArea", "Nombre_Area", Area)));
                //Llamada a la funcion de modificar enviando los datos guardados en la instacia
                int option = JOptionPane.showConfirmDialog(null, "¿Seguro de dar de baja esta Área?");
                if (option == JOptionPane.OK_OPTION) {
                    if (consultas_Area.eliminar(modelo_Area)) {
                        JOptionPane.showMessageDialog(null, "Área eliminada");
                        actualizar();
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al eliminar área");
                    }
                }
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        List<Object> validSourcesAgregarPuesto = Arrays.asList(frame_AreaPuestos.btn_agregarPuesto, frame_AreaPuestos.ItemAgregarP);
        //Abre la ventana para modificar el trabajador seleccionado
        if (validSourcesAgregarPuesto.contains(e.getSource())) {
            try {
                String txtBoton = "Guardar";
                ContextoEditarPuesto contexto = new ContextoEditarPuesto(txtBoton, 0);
                CtrlEditarPuesto ctrl = new CtrlEditarPuesto(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.frm);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE,
                        "Error al llamar el metodo EditarArea: ", ex);
            }
        }

        //Abre la ventana para modificar el trabajador seleccionado
        if (e.getSource() == frame_AreaPuestos.ItemModificarP) {
            try {
                String Puesto = frame_AreaPuestos.jTable_Puestos.getValueAt(
                        frame_AreaPuestos.jTable_Puestos.getSelectedRow(), 0).toString();
                int folio = Integer.parseInt(CbBoxFuctions.Capturar("Puesto", "idPuesto", "Nombre_Puesto", Puesto));
                String txtBoton = "Actualizar";
                ContextoEditarPuesto contexto = new ContextoEditarPuesto(txtBoton, folio);
                CtrlEditarPuesto ctrl = new CtrlEditarPuesto(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.frm);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE,
                        "Error al llamar el metodo EditarPuesto: ", ex);
            }
        }

        //Abre la ventana para modificar el trabajador seleccionado
        if (e.getSource() == frame_AreaPuestos.ItemEliminarP) {
            try {
                String Puesto = frame_AreaPuestos.jTable_Puestos.getValueAt(
                        frame_AreaPuestos.jTable_Puestos.getSelectedRow(), 0).toString();
                modelo_Puesto.setIdPuesto(Integer.parseInt(
                        CbBoxFuctions.Capturar("puesto", "idPuesto", "Nombre_Puesto", Puesto)));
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
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        List<Object> validSourcesActualizar = Arrays.asList(frame_AreaPuestos.btn_act1);
        if (validSourcesActualizar.contains(e.getSource())) {
            try {
                actualizar();
            } catch (ParseException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private void setWindowProperties() {
        frame_AreaPuestos.setResizable(false);
        frame_AreaPuestos.setTitle("Área y Puestos");
        frame_AreaPuestos.setSize(710, 615);
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (frame_AreaPuestos.jTable_Areas.getSelectedRow() >= 0
                && frame_AreaPuestos.jTable_Areas.getSelectedRow() < frame_AreaPuestos.jTable_Areas.getRowCount()) {
            String Area = frame_AreaPuestos.jTable_Areas.getValueAt(
                    frame_AreaPuestos.jTable_Areas.getSelectedRow(), 0).toString();

            try {
                int idArea = Integer.parseInt(CbBoxFuctions.Capturar("area", "idArea", "nombre_Area", Area));
                DesingTabla.disignPuestosArea(frame_AreaPuestos, idArea);

            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlAreasPuestos.class
                        .getName()).log(Level.SEVERE, null, ex);
            }
        }

    }
}
