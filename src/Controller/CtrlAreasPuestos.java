package Controller;

import ContextController.ContextoAreasPuestos;
import ContextController.ContextoEditarArea;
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
    private final Puesto modelo_Bajas;
    private final ConsultasPuesto consultas_Bajas;
    private final IFrmAreasPuestos frame_AreaPuestos;
    private final FrmAdministrador frmA;
    
    public CtrlAreasPuestos(ContextoAreasPuestos contexto) {
        this.modelo_Area = contexto.mod;
        this.consultas_Area = contexto.modC;
        this.modelo_Bajas = contexto.mod2;
        this.consultas_Bajas = contexto.modC2;
        this.frame_AreaPuestos = contexto.frmT;
        this.frmA = contexto.frame;
        this.frame_AreaPuestos.ItemModificar.addActionListener(this);
        this.frame_AreaPuestos.ItemAgregar.addActionListener(this);
        this.frame_AreaPuestos.ItemEliminar.addActionListener(this);
        this.frame_AreaPuestos.jButton1.addActionListener(this);
        this.frame_AreaPuestos.jButton2.addActionListener(this);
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
        //Abre la ventana para modificar el trabajador seleccionado
        if (e.getSource() == frame_AreaPuestos.ItemAgregar) {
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
        if (e.getSource() == frame_AreaPuestos.ItemModificar) {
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
        if (e.getSource() == frame_AreaPuestos.ItemEliminar) {
            try {
                String Area = frame_AreaPuestos.jTable_Areas.getValueAt(
                        frame_AreaPuestos.jTable_Areas.getSelectedRow(), 0).toString();
                modelo_Area.setIdArea(Integer.parseInt(
                        CbBoxFuctions.Capturar("area", "idArea", "Nombre_Area", Area)));
                //Llamada a la funcion de modificar enviando los datos guardados en la instacia
                if (consultas_Area.eliminar(modelo_Area)) {
                    JOptionPane.showMessageDialog(null, "Área eliminada");
                } else {
                    JOptionPane.showMessageDialog(null, "Error al eliminar área");
                }
            } catch (SQLException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
        List<Object> validSourcesActualizar = Arrays.asList(frame_AreaPuestos.jButton1, frame_AreaPuestos.jButton2);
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
        frame_AreaPuestos.setSize(760, 630);
    }
    
    @Override
    public void valueChanged(ListSelectionEvent e) {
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
