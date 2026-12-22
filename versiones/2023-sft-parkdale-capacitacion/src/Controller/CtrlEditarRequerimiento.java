package Controller;

import ContextController.ContextoEditarDocumento;
import Funtions.ButtonFunctions;
import Funtions.QueryFuctions;
import Model.RequerimientosCurso;
import Querys.ConsultasRequerimientosCurso;
import Subviews.IFrmEditarRequerimiento;
import Tables.DesignTabla;
import View.IFrmCapacitaciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.rowset.serial.SerialBlob;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class CtrlEditarRequerimiento implements ActionListener {

    private final RequerimientosCurso mod;
    private final ConsultasRequerimientosCurso modC;
    private final IFrmEditarRequerimiento frm;
    private final IFrmCapacitaciones frmA;
    private final String curso;
    private final String boton;
    private final String folio;

    CtrlEditarRequerimiento(ContextoEditarDocumento contexto) {
        this.mod = contexto.modeloRequerimientos;
        this.modC = contexto.consultasRequerimientos;
        this.frm = contexto.ventanaEditarDocumento;
        this.frmA = contexto.ventanaCapacitaciones;
        this.curso = contexto.curso;
        this.boton = contexto.boton;
        this.folio = contexto.folio;
        this.frm.btn_filechooser.addActionListener(this);
        this.frm.btn_guardar.addActionListener(this);
    }

    void iniciar() {
        QueryFuctions.LlenarComboBox("curso", "nombre_curso", frm.cb_cursos);
        if (curso == null) {
            frm.cb_cursos.setSelectedIndex(0);
        } else {
            frm.cb_cursos.setSelectedItem(curso);
        }
        ButtonFunctions.TxtBtnRequerimiento(boton, folio, frm, mod, modC);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btn_filechooser) {
            JFileChooser fileChooser = new JFileChooser();
//            fileChooser.setFileFilter(new FileNameExtensionFilter("Archivos de Word", "docx"));
            int seleccion = fileChooser.showSaveDialog(null);
            if (seleccion == JFileChooser.APPROVE_OPTION) {
                FileInputStream fis = null;
                try {
                    File archivoSeleccionado = fileChooser.getSelectedFile();
                    String nombreArchivo = archivoSeleccionado.getName();
//                    String extensionArchivo = nombreArchivo.substring(nombreArchivo.lastIndexOf(".") + 1);
                    fis = new FileInputStream(archivoSeleccionado);
                    byte[] contenido = new byte[(int) archivoSeleccionado.length()];
                    fis.read(contenido);
                    fis.close();
                    mod.setNombre_archivo(nombreArchivo);
                    mod.setArchivo_requerimiento(new SerialBlob(contenido));
                    frm.txt_documento.setText(nombreArchivo);
                } catch (FileNotFoundException ex) {
                    Logger.getLogger(CtrlEditarRequerimiento.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IOException | SQLException ex) {
                    Logger.getLogger(CtrlEditarRequerimiento.class.getName()).log(Level.SEVERE, null, ex);
                } finally {
                    try {
                        fis.close();
                    } catch (IOException ex) {
                        Logger.getLogger(CtrlEditarRequerimiento.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }

        if (e.getSource() == frm.btn_guardar && frm.btn_guardar.getText().equals("Guardar")) {
            int idCurso = Integer.parseInt(QueryFuctions.CapturaCondicional("curso", "idCurso", "nombre_curso",
                    frm.cb_cursos.getSelectedItem().toString()));
            mod.setIdCurso(idCurso);
            mod.setNombre_requerimiento(frm.txt_requerimiento.getText());
            mod.setDescp_requerimiento(frm.txt_descripcion.getText());
//            mod.setTiempo_estimado(Double.parseDouble(frm.txt_asistentes.getText()));
            if (modC.agregar(mod)) {
                JOptionPane.showMessageDialog(frm, "Registro Exitoso del Requerimiento");
                frm.dispose();
                int selectedRow = frmA.jTable_Cursos.getSelectedRow();
                if(selectedRow >= 0){
                    DesignTabla.designRequerimientosCurso(frmA, String.valueOf(idCurso));
                }
            }
        }

        if (e.getSource() == frm.btn_guardar && frm.btn_guardar.getText().equals("Actualizar")) {
            int idCurso = Integer.parseInt(QueryFuctions.CapturaCondicional(
                    "requerimientos", "curso_idCurso", "idRequerimientos", folio));
            mod.setIdCurso(idCurso);
            mod.setNombre_requerimiento(frm.txt_requerimiento.getText());
            mod.setDescp_requerimiento(frm.txt_descripcion.getText());
            if (modC.actualizar(mod)) {
                JOptionPane.showMessageDialog(frm, "Actualización Exitosa del Requerimiento");
                frm.dispose();
            }
        }
    }
}
