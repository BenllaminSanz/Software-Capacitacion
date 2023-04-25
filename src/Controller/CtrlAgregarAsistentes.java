package Controller;

import ContextController.ContextoAgregarAsistentes;
import Funtions.QueryFuctions;
import Funtions.TextPrompt;
import Model.AsistenteCurso;
import Querys.ConsultasAsistentesCurso;
import Subviews.IFrmAsistenteCurso;
import Tables.DesignTabla;
import View.IFrmCapacitaciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class CtrlAgregarAsistentes implements ActionListener, KeyListener {

    private final AsistenteCurso mod;
    private final ConsultasAsistentesCurso modC;
    private final IFrmAsistenteCurso frm;
    private final IFrmCapacitaciones frmA;
    private final String idCurso;
    private final String idHistorial;

    public CtrlAgregarAsistentes(ContextoAgregarAsistentes contexto) {
        this.mod = contexto.modeloAsistenteCurso;
        this.modC = contexto.consutlasAsistentes;
        this.frm = contexto.ventanaAgregarAsistente;
        this.frmA = contexto.ventanaCapacitaciones;
        this.idCurso = contexto.idCurso;
        this.idHistorial = contexto.idHistorial;
        this.frm.txt_buscar_Tbr.addKeyListener(this);
        this.frm.txt_buscar_Tbr1.addKeyListener(this);
        this.frm.item_AgregarTrabajadorCapacitacion.addActionListener(this);
        this.frm.item_AgregarTrabajadorCapacitacion1.addActionListener(this);
        this.frm.btn_agregar_otros.addActionListener(this);
        this.frm.btn_RefreshTabla.addActionListener(this);
        this.frm.btn_RefreshTabla1.addActionListener(this);

    }

    void iniciar() {
        DesignTabla.designAsistentesTrabajadores(frm, idHistorial);
        DesignTabla.designAsistentesSupervisores(frm, idHistorial);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.item_AgregarTrabajadorCapacitacion) {
            int[] selectedRows = frm.jTable_Trabajadores.getSelectedRows();
            List<AsistenteCurso> rows = new ArrayList<>();

            for (int i = 0; i < selectedRows.length; i++) {
                AsistenteCurso ac = new AsistenteCurso();
                ac.setId(frm.jTable_Trabajadores.getValueAt(selectedRows[i], 0).toString());
                ac.setNombre(frm.jTable_Trabajadores.getValueAt(selectedRows[i], 1).toString());
                ac.setPuesto("Trabajador");
                rows.add(ac);
            }

            if (modC.registrarTrabajador(idCurso, idHistorial, rows)) {
                JOptionPane.showMessageDialog(null, "Trabajador(es) agregados al curso");
                int Curso = Integer.parseInt(frmA.JTable_HistorialCurso.getValueAt(
                        frmA.JTable_HistorialCurso.getSelectedRow(), 0).toString());
                DesignTabla.designAsistentesCurso(frmA, Curso);
                DesignTabla.designAsistentesTrabajadores(frm, idHistorial);
                CtrlCapacitacionCertificados.DatosCurso(frmA, Integer.parseInt(idHistorial));
            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar");
            }
        }

        if (e.getSource() == frm.item_AgregarTrabajadorCapacitacion1) {
            int[] selectedRows = frm.jTable_Trabajadores1.getSelectedRows();
            List<AsistenteCurso> rows = new ArrayList<>();

            for (int i = 0; i < selectedRows.length; i++) {
                AsistenteCurso ac = new AsistenteCurso();
                String nombreSupervisor = frm.jTable_Trabajadores1.getValueAt(selectedRows[i], 0).toString();
                String idSupervisor = QueryFuctions.CapturaCondicional(
                        "supervisor", "idSupervisor", "nombre_supervisor", nombreSupervisor);
                ac.setId(idSupervisor);
                ac.setNombre(frm.jTable_Trabajadores1.getValueAt(selectedRows[i], 0).toString());
                ac.setPuesto("Supervisor");
                rows.add(ac);
            }

            if (modC.registrarSupervisor(idHistorial, rows)) {
                JOptionPane.showMessageDialog(null, "Supervisor(es) agregados al curso");
                int Curso = Integer.parseInt(frmA.JTable_HistorialCurso.getValueAt(
                        frmA.JTable_HistorialCurso.getSelectedRow(), 0).toString());
                DesignTabla.designAsistentesCurso(frmA, Curso);
                DesignTabla.designAsistentesSupervisores(frm, idHistorial);
                CtrlCapacitacionCertificados.DatosCurso(frmA, Integer.parseInt(idHistorial));
            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar");
            }
        }

        if (e.getSource() == frm.btn_agregar_otros) {
            mod.setNombre(frm.txt_nombre.getText());
            mod.setPuesto(frm.txt_puesto.getText());
            if (modC.registrarOtros(idHistorial, mod)) {
                JOptionPane.showMessageDialog(null, "Asistentes agregado al curso");
                int Curso = Integer.parseInt(frmA.JTable_HistorialCurso.getValueAt(
                        frmA.JTable_HistorialCurso.getSelectedRow(), 0).toString());
                DesignTabla.designAsistentesCurso(frmA, Curso);
                CtrlCapacitacionCertificados.DatosCurso(frmA, Integer.parseInt(idHistorial));
            }
        }

        if (e.getSource() == frm.btn_RefreshTabla) {
            DesignTabla.designAsistentesTrabajadores(frm, idHistorial);
        }

        if (e.getSource() == frm.btn_RefreshTabla1) {
            DesignTabla.designAsistentesSupervisores(frm, idHistorial);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == frm.txt_buscar_Tbr) {
            String texto = frm.txt_buscar_Tbr.getText();
            if (texto.equals("")) {
                DesignTabla.designAsistentesTrabajadores(frm, idHistorial);
            } else {
                DesignTabla.designAsistentesTrabajadoresB(frm, idHistorial, texto);
            }
        }

        if (e.getSource() == frm.txt_buscar_Tbr1) {
            String texto = frm.txt_buscar_Tbr1.getText();
            if (texto.equals("")) {
                DesignTabla.designAsistentesSupervisores(frm, idHistorial);
            } else {
                DesignTabla.designAsistentesSupervisoresB(frm, idHistorial, texto);
            }
        }
    }

    private void setPlaceholderText() {
        TextPrompt placeholder1 = new TextPrompt("Folio/Nombre", frm.txt_buscar_Tbr);
        TextPrompt placeholder2 = new TextPrompt("Nombre", frm.txt_buscar_Tbr1);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }
}
