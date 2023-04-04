package Controller;

import ContextController.ContextoEditarCertificaciones;
import ContextController.ContextoPuestoCertificado;
import Funtions.ButtonFunctions;
import Funtions.QueryFuctions;
import Funtions.ViewTools;
import Model.Certificado;
import Querys.ConsultasCertificado;
import Subviews.IFrmEditarCertificado;
import Tables.DesignTabla;
import View.FrmAdministrador;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class CtrlEditarCertificados implements ActionListener {
    
    private final Certificado mod;
    private final ConsultasCertificado modC;
    private final IFrmEditarCertificado frm;
    private final FrmAdministrador frmA;
    private String texto = null;
    
    CtrlEditarCertificados(ContextoEditarCertificaciones contexto) {
        this.mod = contexto.modeloCertificado;
        this.modC = contexto.consultasCertificado;
        this.frm = contexto.ventanaEditarCertificado;
        this.frmA = contexto.ventanaAdministrador;
        this.texto = contexto.texto;
        this.frm.btn_guardar.addActionListener(this);
        this.frm.btn_eliminarPuesto.addActionListener(this);
        this.frm.btn_agregarPuesto.addActionListener(this);
    }
    
    void iniciar() {
        int idCertificado = mod.getIdcertificacion();
        DesignTabla.designPuestoCertificado(frm, idCertificado);
        ButtonFunctions.TxtBtnCertificado(texto, frm, mod, modC);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        //Función del botón Guardar
        if (e.getSource() == frm.btn_guardar && frm.btn_guardar.getText().equals("Guardar")) {
            try {
                //Capturamos los datos de la ventana en la instacia del objeto Trabajador
                mod.setNombre_certificacion(frm.txt_Capacitacion.getText());
                mod.setDescripcion_certificado(frm.txtA_Desc.getText());

                //Variable para determinar confrmación del usuario
                int i = JOptionPane.showConfirmDialog(null,
                        "¿Seguro de agregar este Certificado?");

                //Condicion de confirmacion
                if (i == 0) {
                    //Llamada a la funcion de registrar enviando los datos guardados en la instacia
                    if (modC.registrar(mod)) {
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al guardar");
                    }
                }
            } catch (NumberFormatException | ParseException ex) {
                JOptionPane.showMessageDialog(null, "No deje espacios en blanco");
                System.err.println(" Error en la entrada de Datos: " + ex);
            }
        }
        
        if (e.getSource() == frm.btn_guardar && frm.btn_guardar.getText().equals("Actualizar")) {
            //Capturamos los datos de la ventana en la instacia del objeto Trabajador
            mod.setNombre_certificacion(frm.txt_Capacitacion.getText());
            mod.setDescripcion_certificado(frm.txtA_Desc.getText());
            //Llamada a la funcion de modificar enviando los datos guardados en la instacia
            if (modC.modificar(mod, mod.getIdcertificacion())) {
                JOptionPane.showMessageDialog(null, "Registro Modificado");
                frm.dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Error al modificar");
            }
        }
        
        if (e.getSource() == frm.btn_agregarPuesto) {
            ContextoPuestoCertificado contexto = new ContextoPuestoCertificado(mod, frm);
            CtrlPuestoCertificado ctrl = new CtrlPuestoCertificado(contexto);
            ctrl.iniciar();
            ViewTools.Centrar(frmA, contexto.ventanaAdministrador);
        }
        
        if (e.getSource() == frm.btn_eliminarPuesto) {
            try {
                String puesto = frm.jTable_PuestosCertificado.getValueAt(
                        frm.jTable_PuestosCertificado.getSelectedRow(), 1).toString();
                int idpuesto = Integer.parseInt(QueryFuctions.Capturar("puesto", "idpuesto", "nombre_puesto", puesto));
                if (modC.eliminarPuestoCertificado(mod, idpuesto)) {
                    JOptionPane.showMessageDialog(frm, "Puesto Eliminado Correctamente");
                    DesignTabla.designPuestoCertificado(frm, mod.getIdcertificacion());
                }
            } catch (SQLException ex) {
                Logger.getLogger(CtrlEditarCertificados.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
