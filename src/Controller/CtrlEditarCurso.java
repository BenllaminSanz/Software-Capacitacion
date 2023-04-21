package Controller;

import ContextController.ContextoEditarCurso;
import Funtions.ButtonFunctions;
import Funtions.QueryFuctions;
import Model.Curso;
import Querys.ConsultasCurso;
import Subviews.IFrmEditarCurso;
import Tables.DesignTabla;
import View.IFrmCapacitaciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class CtrlEditarCurso implements ActionListener {

    private final Curso mod;
    private final ConsultasCurso modC;
    private final IFrmEditarCurso frm;
    private final IFrmCapacitaciones frmA;
    private final String texto;
    private final String folio;

    public CtrlEditarCurso(ContextoEditarCurso contexto) {
        this.mod = contexto.modeloCurso;
        this.modC = contexto.consutasCurso;
        this.frm = contexto.ventanaEditarCurso;
        this.frmA = contexto.ventanaCertficados;
        this.texto = contexto.texto;
        this.folio = contexto.folio;
        this.frm.btn_agregarCurso.addActionListener(this);
        this.frm.btn_cancelar.addActionListener(this);
    }

    public void iniciar() {
        ButtonFunctions.TxtBtnCurso(texto, folio, frm, mod, modC);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btn_agregarCurso && frm.btn_agregarCurso.getText().equals("Guardar")) {
            mod.setNombre_Curso(frm.txt_nombreCurso.getText());
            int idTipo = Integer.parseInt(QueryFuctions.CapturaCondicional(
                    "tipo_curso", "idTipo_curso", "nombre_tipo",
                    frm.cb_tipoCurso.getSelectedItem().toString()));
            mod.setIdTipo_Curso(idTipo);
            if (modC.agregar(mod)) {
                JOptionPane.showMessageDialog(frm, 
                        "Curso "+mod.getNombre_Curso()+" agregado con exito", "Curso agregado con exito", 
                        JOptionPane.INFORMATION_MESSAGE);
                frm.dispose();
                DesignTabla.designCursos(frmA);
            }
        }

        if (e.getSource() == frm.btn_agregarCurso && frm.btn_agregarCurso.getText().equals("Actualizar")) {
            mod.setNombre_Curso(frm.txt_nombreCurso.getText());
            int id = Integer.parseInt(QueryFuctions.CapturaCondicional(
                    "curso", "idCurso", "nombre_curso", folio));
            int idTipo = Integer.parseInt(QueryFuctions.CapturaCondicional(
                    "tipo_curso", "idTipo_curso", "nombre_tipo",
                    frm.cb_tipoCurso.getSelectedItem().toString()));
            mod.setIdTipo_Curso(idTipo);
            mod.setIdCurso(id);
            if (modC.actualizar(mod)) {
                JOptionPane.showMessageDialog(frm, 
                        "Curso "+mod.getNombre_Curso()+" actualizado con exito", "Curso agregado con exito" , 
                        JOptionPane.INFORMATION_MESSAGE);
                frm.dispose();
                DesignTabla.designCursos(frmA);
            }
        }
        
        if(e.getSource() == frm.btn_cancelar){
            frm.dispose();
        }
    }
}
