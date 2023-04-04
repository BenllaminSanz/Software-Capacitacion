package Controller;

import ContextController.ContextoCapacitacionTrabajador;
import Funtions.TextPrompt;
import Model.Capacitacion;
import Model.Trabajador;
import Querys.ConsultasCapacitacion;
import Querys.ConsultasTrabajador;
import Subviews.IFrmTrabajadorCapacitacion;
import Tables.DesignTabla;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class CtrlCapacitacionTrabajador implements ActionListener, KeyListener {

    public Capacitacion modC;
    public ConsultasCapacitacion modCC;
    public Trabajador modT;
    public ConsultasTrabajador modTC;
    public IFrmTrabajadorCapacitacion frm;

    public CtrlCapacitacionTrabajador(ContextoCapacitacionTrabajador contexto) {
        this.modC = contexto.modeloCapacitacion;
        this.modCC = contexto.consultasCapacitacion;
        this.modT = contexto.modeloTrabajador;
        this.modTC = contexto.consultasTrabajador;
        this.frm = contexto.ventanaTrabajadorCapacitacion;
        this.frm.txt_buscar_Tbr.addKeyListener(this);
        this.frm.btn_RefreshTabla.addActionListener(this);
        this.frm.item_AgregarTrabajadorCapacitacion.addActionListener(this);
    }

    //Funcion de inicio
    public void iniciar() throws ParseException {
        frm.setTitle("Agregar Participantes");
        int id = modC.getIdcapacitacion();
        DesignTabla.designTrabajadorCapacitacionAgregar(frm, id);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btn_RefreshTabla) {
            try {
                int id = modC.getIdcapacitacion();
                DesignTabla.designTrabajadorCapacitacionAgregar(frm, id);
            } catch (ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (e.getSource() == frm.item_AgregarTrabajadorCapacitacion) {
//            String cap = frm.jTable_Trabajadores.getValueAt(
//                    frm.jTable_Trabajadores.getSelectedRow(), 0).toString();
//            modT.setFolio_Trabajador(cap);
            int[] selectedRows = frm.jTable_Trabajadores.getSelectedRows();
            List<String> rows = new ArrayList<>();

            for (int i = 0; i < selectedRows.length; i++) {
                String cap = frm.jTable_Trabajadores.getValueAt(selectedRows[i], 0).toString();
                rows.add(cap);
            }
            
            if (modCC.registrarTrabajador(modC, rows)) {
                try {
                    DesignTabla.designTrabajadorCapacitacionAgregar(frm, modC.getIdcapacitacion());
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlCapacitacionTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar");
            }
        }
    }

    private void setPlaceholderText() {
        TextPrompt placeholder1 = new TextPrompt("Folio/Nombre", frm.txt_buscar_Tbr);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == frm.txt_buscar_Tbr) {
            int id = modC.getIdcapacitacion();
            String texto = frm.txt_buscar_Tbr.getText();
            if (texto.equals("")) {
                try {
                    DesignTabla.designTrabajadorCapacitacionAgregar(frm, id);
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlCapacitacionTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                try {
                    DesignTabla.designTrabajadorCapacitacionAgregarB(frm, id, texto);
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlCapacitacionTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }
}
