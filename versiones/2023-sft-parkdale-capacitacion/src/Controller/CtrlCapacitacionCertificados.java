package Controller;

import ContextController.ContextoAgregarAsistentes;
import ContextController.ContextoCapacitacionesCertificaciones;
import ContextController.ContextoEditarCurso;
import ContextController.ContextoEditarDocumento;
import ContextController.ContextoEditarHistorialCurso;
import ContextController.ContextoEditarRequerimientos;
import Documents.GeneratorPDF_Cursos;
import Funtions.DateTools;
import Funtions.QueryFuctions;
import Funtions.TextPrompt;
import Funtions.ViewTools;
import Model.Curso;
import Model.HistorialCurso;
import Model.RequerimientosCurso;
import Model.RequerimientosCursoAsistente;
import Querys.ConsultasAsistentesCurso;
import Querys.ConsultasCurso;
import Querys.ConsultasHistorialCurso;
import Querys.ConsultasRequerimientosCurso;
import Tables.DesignTabla;
import View.FrmAdministrador;
import View.IFrmCapacitaciones;
import com.toedter.calendar.JDateChooser;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class CtrlCapacitacionCertificados implements ActionListener, KeyListener, ItemListener, ListSelectionListener {

    private final Curso modCr;
    private final ConsultasCurso modCCr;
    private final HistorialCurso modH;
    private final ConsultasHistorialCurso modCH;
    private final ConsultasAsistentesCurso modCAc;
    private final RequerimientosCursoAsistente modRa;
    private final ConsultasRequerimientosCurso modCRa;
    private final IFrmCapacitaciones frm;
    private final FrmAdministrador frmA;

    //Relacionamos el controlador con la vista
    public CtrlCapacitacionCertificados(ContextoCapacitacionesCertificaciones contexto) {
        this.modCr = contexto.modeloCurso;
        this.modCCr = contexto.consultasCurso;
        this.modH = contexto.modeloHistorial;
        this.modCH = contexto.consultasHistorial;
        this.modCAc = contexto.consultasAsistente;
        this.modRa = contexto.modeloRequerimientosAsistente;
        this.modCRa = contexto.consultasRequerimientosCurso;
        this.frm = contexto.ventanaCapacitacion;
        this.frmA = contexto.ventanaAdministrador;
        this.frm.btn_agregarCurso.addActionListener(this);
        this.frm.btn_agregarCursoH.addActionListener(this);
        this.frm.AgregarCurso.addActionListener(this);
        this.frm.item_AgregarHistorialCurso.addActionListener(this);
        this.frm.ModificarCurso.addActionListener(this);
        this.frm.EliminarCurso.addActionListener(this);
        this.frm.item_ModificarHistorialCurso.addActionListener(this);
        this.frm.item_EliminarHistorialCurso.addActionListener(this);
        this.frm.btn_act_hc.addActionListener(this);
        this.frm.item_AgregarAsistente.addActionListener(this);
        this.frm.item_EliminarAsistente.addActionListener(this);
        this.frm.btn_AgrTrabajador.addActionListener(this);
        this.frm.txt_buscar_curso.addKeyListener(this);
        this.frm.cb_tipo_curso.addItemListener(this);
        this.frm.jTable_Cursos.getSelectionModel().addListSelectionListener(this);
        this.frm.JTable_HistorialCurso.getSelectionModel().addListSelectionListener(this);
        this.frm.item_ConcluirCurso.addActionListener(this);
        this.frm.btn_requerimientos.addActionListener(this);
        this.frm.item_ModificarRequerimiento.addActionListener(this);
        this.frm.item_EliminarRequerimiento.addActionListener(this);
        this.frm.item_RequerimientosAsistente.addActionListener(this);
        this.frm.btn_filtrarhistorial.addActionListener(this);
        this.frm.AgregarRegistro.addActionListener(this);
        this.frm.AgregarRequerimiento.addActionListener(this);
        this.frm.btn_listaAsistentes.addActionListener(this);
    }

    public void iniciar() {
        setPlaceholderText();
        frm.txt_curso_titulo.setText("Todos los cursos impartidos");
        DesignTabla.designAllHistorialCursos(frm);
        frm.txt_total.setText("No.Cursos: " + QueryFuctions.CapturaSimple("historial_curso", "COUNT(*)"));
        frm.cb_tipo_curso.addItem("Todos los cursos");
        QueryFuctions.LlenarComboBox("tipo_curso", "nombre_tipo", frm.cb_tipo_curso);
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
            String txtBoton = "Actualizar";
            ContextoEditarCurso contexto = new ContextoEditarCurso(txtBoton, curso, frm);
            CtrlEditarCurso ctrl = new CtrlEditarCurso(contexto);
            ctrl.iniciar();
            ViewTools.Centrar(frmA, contexto.ventanaEditarCurso);
        }

        //Abre la ventana para modificar el trabajador seleccionado
        if (e.getSource() == frm.EliminarCurso) {
            String curso = frm.jTable_Cursos.getValueAt(
                    frm.jTable_Cursos.getSelectedRow(), 0).toString();
            modCr.setNombre_Curso(curso);
            int option = JOptionPane.showConfirmDialog(null,
                    "¿Seguro de dar de baja este Curso?"
                    + "\n Esto eliminara permanentemente los registros asociados al curso",
                    "Eliminar Curso", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                if (modCCr.eliminar(modCr)) {
                    JOptionPane.showMessageDialog(null, "Baja de Curso realizada con exito");
                    DesignTabla.designCursos(frm);
                }
            }
        }

        List<Object> validSourcesAgregarHistorial = Arrays.asList(
                frm.AgregarRegistro, frm.btn_agregarCursoH, frm.item_AgregarHistorialCurso);
        if (validSourcesAgregarHistorial.contains(e.getSource())) {
            int selectedRow = frm.jTable_Cursos.getSelectedRow();
            if (selectedRow == -1) {
                String txtBoton = "Guardar";
                ContextoEditarHistorialCurso contexto = new ContextoEditarHistorialCurso(null, null, txtBoton, frm);
                CtrlEditarHistorialCurso ctrl = new CtrlEditarHistorialCurso(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarHistorialCurso);
            } else {
                String Curso = frm.jTable_Cursos.getValueAt(frm.jTable_Cursos.getSelectedRow(), 0).toString();
                String txtBoton = "Guardar";
                ContextoEditarHistorialCurso contexto = new ContextoEditarHistorialCurso(Curso, null, txtBoton, frm);
                CtrlEditarHistorialCurso ctrl = new CtrlEditarHistorialCurso(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarHistorialCurso);
            }
        }

        if (e.getSource() == frm.item_ModificarHistorialCurso) {
            String historial = frm.JTable_HistorialCurso.getValueAt(
                    frm.JTable_HistorialCurso.getSelectedRow(), 0).toString();
            int selectedRow = frm.jTable_Cursos.getSelectedRow();
            if (selectedRow == -1) {
                String txtBoton = "Actualizar";
                ContextoEditarHistorialCurso contexto = new ContextoEditarHistorialCurso(null, historial, txtBoton, frm);
                CtrlEditarHistorialCurso ctrl = new CtrlEditarHistorialCurso(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarHistorialCurso);
            } else {
                String Curso = frm.jTable_Cursos.getValueAt(frm.jTable_Cursos.getSelectedRow(), 0).toString();
                String txtBoton = "Actualizar";
                ContextoEditarHistorialCurso contexto = new ContextoEditarHistorialCurso(Curso, historial, txtBoton, frm);
                CtrlEditarHistorialCurso ctrl = new CtrlEditarHistorialCurso(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarHistorialCurso);
            }
        }

        if (e.getSource() == frm.item_EliminarHistorialCurso) {
            String historial = frm.JTable_HistorialCurso.getValueAt(
                    frm.JTable_HistorialCurso.getSelectedRow(), 0).toString();

            int option = JOptionPane.showConfirmDialog(null,
                    "¿Seguro de dar de baja este registro del Curso?");
            if (option == JOptionPane.OK_OPTION) {
                if (modCH.eliminar(historial)) {
                    DesignTabla.designAllHistorialCursos(frm);
                }
            }
        }

        if (e.getSource() == frm.btn_act_hc) {
            frm.jTable_Cursos.clearSelection();
            frm.txt_curso_titulo.setText("Todos los cursos impartidos");
            DesignTabla.designAllHistorialCursos(frm);
            frm.txt_esperado.setText("Asistencia Esperada:");
            frm.txt_asistencia.setText("Asistencia Actual:");
            frm.txt_esperado1.setText("Duración del Curso:");
            frm.txt_asistencia1.setText("Tiempo total por persona:");
            DesignTabla.designAsistentesCurso(frm, 0);
            frm.txt_total.setText("No.Cursos: "
                    + QueryFuctions.CapturaSimple("historial_curso", "COUNT(*)"));
        }

        if (e.getSource() == frm.btn_AgrTrabajador) {
            String idHistorial = frm.JTable_HistorialCurso.getValueAt(
                    frm.JTable_HistorialCurso.getSelectedRow(), 0).toString();
            String idCurso = QueryFuctions.CapturaCondicional(
                    "historial_curso", "idCurso", "idHistorial_curso", idHistorial);
            ContextoAgregarAsistentes contexto = new ContextoAgregarAsistentes(
                    idCurso, idHistorial, frm);
            CtrlAgregarAsistentes ctrl = new CtrlAgregarAsistentes(contexto);
            ctrl.iniciar();
            ViewTools.Centrar(frmA, contexto.ventanaAgregarAsistente);
        }

        if (e.getSource() == frm.item_EliminarAsistente) {
            String idHistorial = frm.JTable_HistorialCurso.getValueAt(
                    frm.JTable_HistorialCurso.getSelectedRow(), 0).toString();

            String asistente = frm.jTable_Asistentes_Curso.getValueAt(
                    frm.jTable_Asistentes_Curso.getSelectedRow(), 0).toString();

            if (modCAc.eliminar(idHistorial, asistente)) {
                int Curso = Integer.parseInt(frm.JTable_HistorialCurso.getValueAt(
                        frm.JTable_HistorialCurso.getSelectedRow(), 0).toString());
                DesignTabla.designAsistentesCurso(frm, Curso);
                CtrlCapacitacionCertificados.DatosCurso(frm, Curso);
            }
        }

        if (e.getSource() == frm.item_ConcluirCurso) {
            int Curso = Integer.parseInt(frm.JTable_HistorialCurso.getValueAt(
                    frm.JTable_HistorialCurso.getSelectedRow(), 0).toString());
            String estado = QueryFuctions.CapturaCondicional(
                    "historial_curso", "estado_curso",
                    "idHistorial_Curso", String.valueOf(Curso));
            if (estado.equals("Concluido")) {
                int option = JOptionPane.showConfirmDialog(null,
                        "Se restuarara como Activo el Curso seleccionado",
                        "Restaurar Curso", JOptionPane.OK_CANCEL_OPTION);
                if (option == JOptionPane.OK_OPTION) {
                    modH.setIdHistorialCurso(Curso);
                    if (modCH.restaurar(modH)) {
                        DesignTabla.designAllHistorialCursos(frm);
                    }
                }
            } else {
                // Crear el DateChooser
                JDateChooser dateChooser = new JDateChooser();
                // Crear un panel para el DateChooser y etiqueta descriptiva
                JPanel panel = new JPanel(new GridLayout(0, 1));
                panel.add(new JLabel("Seleccione la fecha de conclusión del curso:"));
                panel.add(dateChooser);

                // Mostrar el JOptionPane con el panel y botones personalizados
                int option = JOptionPane.showOptionDialog(frm, panel,
                        "Concluir Curso", JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.QUESTION_MESSAGE, null, null, null);

                // Obtener la fecha seleccionada si se presionó el botón "OK"
                if (option == JOptionPane.OK_OPTION) {
                    modH.setIdHistorialCurso(Curso);
                    Date selectedDate = dateChooser.getDate();
                    String fecha_cierre = DateTools.MySQLtoString(selectedDate);
                    modH.setFecha_cierre(fecha_cierre);
                    if (modCH.concluir(modH)) {
                        JOptionPane.showMessageDialog(frm, "Curso concluido");
                    }
                }
            }
        }

        List<Object> validSourcesAgregarRequerimiento = Arrays.asList(frm.btn_requerimientos, frm.AgregarRequerimiento, frm.item_AgregarRequerimiento);
        if (validSourcesAgregarRequerimiento.contains(e.getSource())) {
            int selectedRow = frm.jTable_Cursos.getSelectedRow();
            if (selectedRow > 0) {
                String Curso = frm.jTable_Cursos.getValueAt(
                        frm.jTable_Cursos.getSelectedRow(), 0).toString();
                String txtBoton = "Guardar";
                ContextoEditarDocumento contexto = new ContextoEditarDocumento(Curso, txtBoton, null, frm);
                CtrlEditarRequerimiento ctrl = new CtrlEditarRequerimiento(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarDocumento);
            } else {
                String txtBoton = "Guardar";
                ContextoEditarDocumento contexto = new ContextoEditarDocumento(null, txtBoton, null, frm);
                CtrlEditarRequerimiento ctrl = new CtrlEditarRequerimiento(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarDocumento);
            }
        }

        if (e.getSource() == frm.item_ModificarRequerimiento) {
            int selectedRow = frm.JTable_requerimientos_curso.getSelectedRow();
            if (selectedRow > 0) {
                String Curso = frm.jTable_Cursos.getValueAt(
                        frm.jTable_Cursos.getSelectedRow(), 0).toString();
                String Requerimiento = frm.JTable_requerimientos_curso.getValueAt(
                        frm.JTable_requerimientos_curso.getSelectedRow(), 0).toString();

                String txtBoton = "Actualizar";
                ContextoEditarDocumento contexto
                        = new ContextoEditarDocumento(Curso, txtBoton, Requerimiento, frm);
                CtrlEditarRequerimiento ctrl = new CtrlEditarRequerimiento(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarDocumento);
            }
        }

        if (e.getSource() == frm.item_EliminarRequerimiento) {
            int selectedRow = frm.jTable_Cursos.getSelectedRow();
            if (selectedRow > 0) {
                String idRequerimiento = frm.JTable_requerimientos_curso.getValueAt(
                        frm.JTable_requerimientos_curso.getSelectedRow(), 0).toString();
                String Curso = frm.jTable_Cursos.getValueAt(
                        frm.jTable_Cursos.getSelectedRow(), 0).toString();
                modRa.setIdRequerimiento(Integer.parseInt(idRequerimiento));
                String idCurso = QueryFuctions.CapturaCondicional(
                        "Curso", "idCurso", "nombre_curso", Curso);
                if (modCRa.eliminar(modRa)) {
                    JOptionPane.showMessageDialog(frm, "Requerimiento eliminado");
                    if (selectedRow >= 0) {
                        DesignTabla.designRequerimientosCurso(frm, idCurso);
                    }
                }
            } else {
                String idRequerimiento = frm.JTable_requerimientos_curso.getValueAt(
                        frm.JTable_requerimientos_curso.getSelectedRow(), 0).toString();
                String Curso = QueryFuctions.CapturaCondicional(
                        "requerimientos", "curso_idcurso", "idRequerimientos", idRequerimiento);
                modRa.setIdRequerimiento(Integer.parseInt(idRequerimiento));
                String idCurso = QueryFuctions.CapturaCondicional(
                        "Curso", "idCurso", "nombre_curso", Curso);
                if (modCRa.eliminar(modRa)) {
                    JOptionPane.showMessageDialog(frm, "Requerimiento eliminado");
                    if (selectedRow >= 0) {
                        DesignTabla.designRequerimientosCurso(frm, idCurso);
                    }
                }
            }
        }

        if (e.getSource() == frm.item_RequerimientosAsistente) {
            String idHistorial = frm.JTable_HistorialCurso.getValueAt(
                    frm.JTable_HistorialCurso.getSelectedRow(), 0).toString();
            modRa.setIdHistorial(Integer.parseInt(idHistorial));
            String asistente = frm.jTable_Asistentes_Curso.getValueAt(
                    frm.jTable_Asistentes_Curso.getSelectedRow(), 1).toString();
            String idasistente = QueryFuctions.CapturaCondicional(
                    "asistentes_curso", "idAsistentes_curso", "nombre_asistente", asistente);
            modRa.setIdAsistente(Integer.parseInt(idasistente));
            String idCurso = QueryFuctions.CapturaCondicional(
                    "historial_curso", "idcurso", "idHistorial_curso", idHistorial);

            List<RequerimientosCurso> requisitos = modCRa.consultar(idCurso);
            if (!requisitos.isEmpty()) {
                ContextoEditarRequerimientos contexto = new ContextoEditarRequerimientos(requisitos, modRa, frm);
                CtrlEditarRequerimientos ctrl = new CtrlEditarRequerimientos(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarAvance);
            }
        }

        if (e.getSource() == frm.btn_filtrarhistorial) {
            String fecha_inicio = ((JTextField) frm.jDateChooser1.getDateEditor().getUiComponent()).getText();
            if (!fecha_inicio.isEmpty()) {
                DesignTabla.designAllHistorialCursosB(fecha_inicio, frm);
            }
        }

        if (e.getSource() == frm.btn_listaAsistentes) {
            String idHistorial = frm.JTable_HistorialCurso.getValueAt(
                    frm.JTable_HistorialCurso.getSelectedRow(), 0).toString();
            if (GeneratorPDF_Cursos.Lista_Asistentes(idHistorial)) {
                JOptionPane.showMessageDialog(frm, "Archivo generado correctamente");
            }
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
                String idTipo = QueryFuctions.CapturaCondicional(
                        "tipo_curso", "idTipo_curso", "nombre_tipo",
                        frm.cb_tipo_curso.getSelectedItem().toString());
                System.out.println(idTipo);
                DesignTabla.designCursosBTipo(frm, idTipo);
                DesignTabla.designAsistentesCurso(frm, 0);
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
                    int idCurso = Integer.parseInt(QueryFuctions.CapturaCondicional(
                            "curso", "idCurso", "nombre_Curso", Curso));
                    frm.txt_curso_titulo.setText(Curso);
                    frm.txt_total.setText("No.Cursos: " + QueryFuctions.CapturaCondicional(
                            "historial_curso", "COUNT(*)", "idCurso",
                            String.valueOf(idCurso)));
                    DesignTabla.designHistorialCurso(frm, idCurso);
                    DesignTabla.designRequerimientosCurso(frm, String.valueOf(idCurso));
                    DesignTabla.designAsistentesCurso(frm, 0);
                }
            }
        }

        if (e.getSource() == frm.JTable_HistorialCurso.getSelectionModel()) {
            if (!e.getValueIsAdjusting()) {
                if (frm.JTable_HistorialCurso.getSelectedRow() >= 0
                        && frm.JTable_HistorialCurso.getSelectedRow() < frm.JTable_HistorialCurso.getRowCount()) {
                    int Curso = Integer.parseInt(frm.JTable_HistorialCurso.getValueAt(
                            frm.JTable_HistorialCurso.getSelectedRow(), 0).toString());
                    DatosCurso(frm, Curso);
                    DesignTabla.designAsistentesCurso(frm, Curso);
                    String idCurso = QueryFuctions.CapturaCondicional(
                            "historial_curso", "idCurso", "idHistorial_curso",
                            String.valueOf(Curso));
                    DesignTabla.designRequerimientosCurso(frm, idCurso);
                }
            }
        }
    }

    public static void DatosCurso(IFrmCapacitaciones frm, int Curso) {
        frm.txt_esperado.setText(
                "Asistencia Esperada: "
                + QueryFuctions.CapturaCondicional(
                        "historial_curso", "asistentes_esperados",
                        "idHistorial_Curso", String.valueOf(Curso)));
        frm.txt_asistencia.setText(
                "Asistencia Actual: "
                + QueryFuctions.CapturaCondicional(
                        "historial_curso", "num_asistentes",
                        "idHistorial_Curso", String.valueOf(Curso)));
        frm.txt_esperado1.setText(
                "Duración del Curso: "
                + QueryFuctions.CapturaCondicional(
                        "historial_curso", "duracion_curso",
                        "idHistorial_Curso", String.valueOf(Curso)));
        frm.txt_asistencia1.setText(
                "Tiempo total por persona: "
                + QueryFuctions.CapturaCondicional(
                        "historial_curso", "horas_asistentes",
                        "idHistorial_Curso", String.valueOf(Curso)));
    }
}
