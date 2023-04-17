package Controller;

import ContextController.ContextoCapacitacionesCertificaciones;
import ContextController.ContextoEditarCurso;
import ContextController.ContextoEditarHistorialCurso;
import Funtions.QueryFuctions;
import Funtions.TextPrompt;
import Funtions.ViewTools;
import Model.Curso;
import Model.HistorialCurso;
import Querys.ConsultasCurso;
import Querys.ConsultasHistorialCurso;
import Tables.DesignTabla;
import View.FrmAdministrador;
import View.IFrmCapacitaciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Arrays;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class CtrlCapacitacionCertificados implements ActionListener, KeyListener, ItemListener, ListSelectionListener {

    private final Curso modCr;
    private final ConsultasCurso modCCr;
    private final HistorialCurso modH;
    private final ConsultasHistorialCurso modCH;
    private final IFrmCapacitaciones frm;
    private final FrmAdministrador frmA;

    //Relacionamos el controlador con la vista
    public CtrlCapacitacionCertificados(ContextoCapacitacionesCertificaciones contexto) {
        this.modCr = contexto.modeloCurso;
        this.modCCr = contexto.consultasCurso;
        this.modH = contexto.modeloHistorial;
        this.modCH = contexto.consultasHistorial;
        this.frm = contexto.ventanaCapacitacion;
        this.frmA = contexto.ventanaAdministrador;
        this.frm.btn_agregarCurso.addActionListener(this);
        this.frm.btn_agregarCursoH.addActionListener(this);
        this.frm.AgregarCurso.addActionListener(this);
        this.frm.ModificarCurso.addActionListener(this);
        this.frm.EliminarCurso.addActionListener(this);
        this.frm.item_ModificarHistorialCurso.addActionListener(this);
        this.frm.item_EliminarHistorialCurso.addActionListener(this);
        this.frm.btn_act_hc.addActionListener(this);
        this.frm.btn_filtrar_fecha.addActionListener(this);
        this.frm.txt_buscar_curso.addKeyListener(this);
        this.frm.cb_tipo_curso.addItemListener(this);
        this.frm.jTable_Cursos.getSelectionModel().addListSelectionListener(this);
        this.frm.JTable_HistorialCurso.getSelectionModel().addListSelectionListener(this);
    }

    public void iniciar() {
        setPlaceholderText();
        frm.txt_curso_titulo.setText("Todos los cursos impartidos");
        DesignTabla.designAllHistorialCursos(frm);
        frm.cb_tipo_curso.addItem("Todos los cursos");
        QueryFuctions.Llenar("tipo_curso", "nombre_tipo", frm.cb_tipo_curso);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        List<Object> validSourcesAgregarTrabajador = Arrays.asList(frm.AgregarCurso, frm.btn_agregarCurso);
        if (validSourcesAgregarTrabajador.contains(e.getSource())) {
            String txtBoton = "Guardar";
            ContextoEditarCurso contexto = new ContextoEditarCurso(txtBoton, null, frm);
            CtrlEditarCurso ctrl = new CtrlEditarCurso(contexto);
            ctrl.iniciar();
            ViewTools.Centrar(frmA, contexto.ventanaEditarCurso);
        }

        //Abre la ventana para modificar el trabajador seleccionado
        if (e.getSource() == frm.ModificarCurso) {
            String curso = frm.jTable_Cursos.getValueAt(
                    frm.jTable_Cursos.getSelectedRow(), 0).toString();
            String idCurso = QueryFuctions.Capturar(
                    "curso", "idCurso", "nombre_curso", curso);
            String txtBoton = "Actualizar";
            ContextoEditarCurso contexto = new ContextoEditarCurso(txtBoton, idCurso, frm);
            CtrlEditarCurso ctrl = new CtrlEditarCurso(contexto);
            ctrl.iniciar();
            ViewTools.Centrar(frmA, contexto.ventanaEditarCurso);
        }

        //Abre la ventana para modificar el trabajador seleccionado
        if (e.getSource() == frm.EliminarCurso) {
            String curso = frm.jTable_Cursos.getValueAt(
                    frm.jTable_Cursos.getSelectedRow(), 0).toString();
            modCr.setNombre_Curso(curso);
            int option = JOptionPane.showConfirmDialog(null, "¿Seguro de dar de baja este Trabajador?");
            if (option == JOptionPane.OK_OPTION) {
                if (modCCr.eliminar(modCr)) {
                    JOptionPane.showMessageDialog(null, "Baja de trabajador realizada");
                    DesignTabla.designCursos(frm);
                }
            }
        }

        if (e.getSource() == frm.btn_agregarCursoH) {
            String txtBoton = "Guardar";
            ContextoEditarHistorialCurso contexto = new ContextoEditarHistorialCurso(null, txtBoton, frm);
            CtrlEditarHistorialCurso ctrl = new CtrlEditarHistorialCurso(contexto);
            ctrl.iniciar();
            ViewTools.Centrar(frmA, contexto.ventanaEditarHistorialCurso);
        }

        if (e.getSource() == frm.item_ModificarHistorialCurso) {
            String historial = frm.JTable_HistorialCurso.getValueAt(
                    frm.JTable_HistorialCurso.getSelectedRow(), 0).toString();
            String idHistorial = QueryFuctions.Capturar(
                    "historial_curso", "idHistorial_Curso", "nombre_CursoH", historial);
            String txtBoton = "Actualizar";
            ContextoEditarHistorialCurso contexto = new ContextoEditarHistorialCurso(idHistorial, txtBoton, frm);
            CtrlEditarHistorialCurso ctrl = new CtrlEditarHistorialCurso(contexto);
            ctrl.iniciar();
            ViewTools.Centrar(frmA, contexto.ventanaEditarHistorialCurso);
        }

        if (e.getSource() == frm.item_EliminarHistorialCurso) {
            String historial = frm.JTable_HistorialCurso.getValueAt(
                    frm.JTable_HistorialCurso.getSelectedRow(), 0).toString();
            String idHistorial = QueryFuctions.Capturar(
                    "historial_curso", "idHistorial_Curso", "nombre_CursoH", historial);

            int option = JOptionPane.showConfirmDialog(null, "¿Seguro de dar de baja este registro del Curso?");
            if (option == JOptionPane.OK_OPTION) {
                if (modCH.eliminar(idHistorial)) {
                }
            }
        }

        if (e.getSource() == frm.btn_act_hc) {
            frm.jTable_Cursos.clearSelection();
            frm.txt_curso_titulo.setText("Todos los cursos impartidos");
            DesignTabla.designAllHistorialCursos(frm);
        }
        
        if(e.getSource() ==  frm.btn_filtrar_fecha){
            
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == frm.txt_buscar_curso) {
            String texto = frm.txt_buscar_curso.getText();
            if (texto.equals("")) {
                DesignTabla.designCursos(frm);
            } else {
                DesignTabla.designCursosB(frm, texto);
            }
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getSource() == frm.cb_tipo_curso) {
            if ((frm.cb_tipo_curso.getSelectedItem().toString()).equals(
                    "Todos los cursos")) {
                DesignTabla.designCursos(frm);
            } else {
                String idTipo = QueryFuctions.Capturar(
                        "tipo_curso", "idTipo_curso", "nombre_tipo",
                        frm.cb_tipo_curso.getSelectedItem().toString());
                System.out.println(idTipo);
                DesignTabla.designCursosBTipo(frm, idTipo);
            }
        }
    }

    private void setPlaceholderText() {
        TextPrompt placeholder1 = new TextPrompt("Nombre del curso", frm.txt_buscar_curso);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getSource() == frm.jTable_Cursos.getSelectionModel()) {
            if (!e.getValueIsAdjusting()) {
                if (frm.jTable_Cursos.getSelectedRow() >= 0
                        && frm.jTable_Cursos.getSelectedRow() < frm.jTable_Cursos.getRowCount()) {
                    String Curso = frm.jTable_Cursos.getValueAt(
                            frm.jTable_Cursos.getSelectedRow(), 0).toString();
                    int idCurso = Integer.parseInt(QueryFuctions.Capturar(
                            "curso", "idCurso", "nombre_Curso", Curso));
                    frm.txt_curso_titulo.setText(Curso);
                    DesignTabla.designHistorialCurso(frm, idCurso);
                }
            }
        }
        
        if (e.getSource() == frm.JTable_HistorialCurso.getSelectionModel()) {
            if (!e.getValueIsAdjusting()) {
                if (frm.JTable_HistorialCurso.getSelectedRow() >= 0
                        && frm.JTable_HistorialCurso.getSelectedRow() < frm.JTable_HistorialCurso.getRowCount()) {
                    String Curso = frm.JTable_HistorialCurso.getValueAt(
                            frm.JTable_HistorialCurso.getSelectedRow(), 0).toString();
                    int idCurso = Integer.parseInt(QueryFuctions.Capturar(
                            "historial_curso", "idHistorial_curso", "nombre_CursoH", Curso));
                    DesignTabla.designAsistentesCurso(frm, idCurso);
                }
            }
        }
    }
}
