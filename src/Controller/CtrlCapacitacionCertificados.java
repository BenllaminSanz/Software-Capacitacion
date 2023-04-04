package Controller;

import ContextController.ContextoCapacitacionTrabajador;
import ContextController.ContextoCapacitacionesCertificaciones;
import ContextController.ContextoEditarCertificaciones;
import ContextController.ContextoEditarCapacitacion;
import Funtions.QueryFuctions;
import Funtions.ViewTools;
import Model.Capacitacion;
import Model.Certificado;
import Model.Trabajador;
import Querys.ConsultasCapacitacion;
import Querys.ConsultasCertificado;
import Tables.DesignTabla;
import View.FrmAdministrador;
import View.IFrmCapacitaciones;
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

public class CtrlCapacitacionCertificados implements ActionListener, ListSelectionListener {

    private final Trabajador modT;
    private final Capacitacion modC;
    private final ConsultasCapacitacion modCC;
    private final Certificado modCt;
    private final ConsultasCertificado modCCt;
    private final IFrmCapacitaciones frm;
    private final FrmAdministrador frmA;

    //Relacionamos el controlador con la vista
    public CtrlCapacitacionCertificados(ContextoCapacitacionesCertificaciones contexto) {
        this.modC = contexto.modeloCapacitacion;
        this.modCC = contexto.consultasCapacitacion;
        this.modT = contexto.modeloTrabajador;
        this.modCt = contexto.modeloCartificado;
        this.modCCt = contexto.consultasCertificado;
        this.frm = contexto.ventanaCapacitacion;
        this.frmA = contexto.ventanaAdministrador;
        this.frm.AgregarCapacitacion.addActionListener(this);
        this.frm.ModificarCapacitacion.addActionListener(this);
        this.frm.EliminarCapacitacion.addActionListener(this);
        this.frm.btn_agregarCertificado.addActionListener(this);
        this.frm.jTable_Capacitaciones.getSelectionModel().addListSelectionListener(this);
        this.frm.jTable_Certificaciones.getSelectionModel().addListSelectionListener(this);
        this.frm.btn_agregarArea.addActionListener(this);
        this.frm.item_AgregarTrabajadorCapacitacion.addActionListener(this);
        this.frm.item_EliminarTrabajadorCapacitacion.addActionListener(this);
        this.frm.btn_agregarParticipante.addActionListener(this);
        this.frm.btn_act1.addActionListener(this);
        this.frm.btn_act2.addActionListener(this);
        this.frm.ItemAgregarCertificado.addActionListener(this);
        this.frm.ItemModifcarCertificado.addActionListener(this);
        this.frm.Item_EliminarCertificado.addActionListener(this);
    }

    void iniciar() throws ParseException {
        DesingTablas();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        List<Object> validSourcesAgregarCapacitacion = Arrays.asList(frm.AgregarCapacitacion, frm.btn_agregarArea);
        if (validSourcesAgregarCapacitacion.contains(e.getSource())) {
            try {
                String txtBoton = "Guardar";
                ContextoEditarCapacitacion contexto = new ContextoEditarCapacitacion(txtBoton, null);
                CtrlEditarCapacitacion ctrl = new CtrlEditarCapacitacion(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarCapacitacion);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlCapacitacionCertificados.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        List<Object> validSourcesModificarCapacitacion = Arrays.asList(frm.ModificarCapacitacion);
        if (validSourcesModificarCapacitacion.contains(e.getSource())) {
            try {
                String cap = frm.jTable_Capacitaciones.getValueAt(
                        frm.jTable_Capacitaciones.getSelectedRow(), 0).toString();
                String folio = QueryFuctions.Capturar("capacitacion", "idcapacitacion", "nombre_capacitacion", cap);
                String txtBoton = "Actualizar";
                ContextoEditarCapacitacion contexto = new ContextoEditarCapacitacion(txtBoton, folio);
                CtrlEditarCapacitacion ctrl = new CtrlEditarCapacitacion(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarCapacitacion);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlCapacitacionCertificados.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (e.getSource() == frm.EliminarCapacitacion) {
            try {
                String cap = frm.jTable_Capacitaciones.getValueAt(
                        frm.jTable_Capacitaciones.getSelectedRow(), 0).toString();
                String fi = frm.jTable_Capacitaciones.getValueAt(
                        frm.jTable_Capacitaciones.getSelectedRow(), 2).toString();
                String folio = QueryFuctions.Capturar("capacitacion", "idcapacitacion", "nombre_capacitacion", cap);
                modC.setIdcapacitacion(Integer.parseInt(folio));
                modC.setFecha_inicio(fi);
                int option = JOptionPane.showConfirmDialog(null, "¿Seguro de dar de baja esta Capacitacion?");
                if (option == JOptionPane.OK_OPTION) {
                    if (modCC.eliminar(modC)) {
                        JOptionPane.showMessageDialog(null, "Baja de Capacitacion realizada");
                    }
                }
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlCapacitacionCertificados.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        List<Object> validSourcesAgregarTrabajador = Arrays.asList(frm.btn_agregarParticipante, frm.item_AgregarTrabajadorCapacitacion);
        if (validSourcesAgregarTrabajador.contains(e.getSource())) {
            try {
                String cap = frm.jTable_Capacitaciones.getValueAt(
                        frm.jTable_Capacitaciones.getSelectedRow(), 0).toString();
                String folio = QueryFuctions.Capturar("capacitacion", "idcapacitacion", "nombre_capacitacion", cap);
                modC.setIdcapacitacion(Integer.parseInt(folio));
                ContextoCapacitacionTrabajador contexto = new ContextoCapacitacionTrabajador(modC);
                CtrlCapacitacionTrabajador ctrl = new CtrlCapacitacionTrabajador(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaTrabajadorCapacitacion);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlCapacitacionCertificados.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (e.getSource() == frm.item_EliminarTrabajadorCapacitacion) {
            try {
                String tbr = frm.jTable_TrabajadoresCapacitacion.getValueAt(
                        frm.jTable_TrabajadoresCapacitacion.getSelectedRow(), 0).toString();
                String cap = frm.jTable_Capacitaciones.getValueAt(
                        frm.jTable_Capacitaciones.getSelectedRow(), 0).toString();
                int idCapacitacion = Integer.parseInt(
                        QueryFuctions.Capturar("capacitacion", "idCapacitacion", "nombre_Capacitacion", cap));
                modT.setFolio_Trabajador(tbr);
                modC.setIdcapacitacion(idCapacitacion);
                if (modCC.eliminarTrabajador(modC, modT)) {
                    String Capacitacion = frm.jTable_Capacitaciones.getValueAt(
                            frm.jTable_Capacitaciones.getSelectedRow(), 0).toString();
                    DesignTabla.designTrabajadorCapacitacion(frm, idCapacitacion);

                } else {
                    JOptionPane.showMessageDialog(null, "Error al guardar");
                }
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlCapacitacionCertificados.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        List<Object> validSourcesAgregarCertificado = Arrays.asList(frm.btn_agregarCertificado, frm.ItemAgregarCertificado);
        if (validSourcesAgregarCertificado.contains(e.getSource())) {
            String txtBoton = "Guardar";
            ContextoEditarCertificaciones contexto = new ContextoEditarCertificaciones(txtBoton, modCt, frmA);
            CtrlEditarCertificados ctrl = new CtrlEditarCertificados(contexto);
            ctrl.iniciar();
            ViewTools.Centrar(frmA, contexto.ventanaEditarCertificado);
        }

        if (e.getSource() == frm.ItemModifcarCertificado) {
            try {
                String cer = frm.jTable_Certificaciones.getValueAt(
                        frm.jTable_Certificaciones.getSelectedRow(), 0).toString();
                int idCertificacion = Integer.parseInt(
                        QueryFuctions.Capturar("certificado", "idcertificacion", "nombre_certificacion", cer));
                modCt.setIdcertificacion(idCertificacion);
                String txtBoton = "Actualizar";
                ContextoEditarCertificaciones contexto = new ContextoEditarCertificaciones(txtBoton, modCt, frmA);
                CtrlEditarCertificados ctrl = new CtrlEditarCertificados(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.ventanaEditarCertificado);
            } catch (SQLException ex) {
                Logger.getLogger(CtrlCapacitacionCertificados.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (e.getSource() == frm.Item_EliminarCertificado) {
            try {
                String tbr = frm.jTable_Certificaciones.getValueAt(
                        frm.jTable_Certificaciones.getSelectedRow(), 0).toString();
                int idCertificado = Integer.parseInt(
                        QueryFuctions.Capturar("certificado", "idCertificacion", "nombre_certificacion", tbr));
                modCt.setIdcertificacion(idCertificado);
                int option = JOptionPane.showConfirmDialog(null, "¿Seguro de dar de baja este Certificado?");
                if (option == JOptionPane.OK_OPTION) {
                    if (modCCt.eliminar(modCt)) {
                        JOptionPane.showMessageDialog(null, "Baja de Capacitacion realizada");
                    }
                }
            } catch (SQLException ex) {
                Logger.getLogger(CtrlCapacitacionCertificados.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        List<Object> validSourcesActualizar1 = Arrays.asList(frm.btn_act1);
        if (validSourcesActualizar1.contains(e.getSource())) {
            try {
                DesignTabla.designCapacitacion(frm);
            } catch (ParseException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        List<Object> validSourcesActualizar2 = Arrays.asList(frm.btn_act2);
        if (validSourcesActualizar2.contains(e.getSource())) {
            try {
                String Capacitacion = frm.jTable_Capacitaciones.getValueAt(
                        frm.jTable_Capacitaciones.getSelectedRow(), 0).toString();
                int idCapacitacion = Integer.parseInt(QueryFuctions.Capturar("capacitacion", "idCapacitacion", "nombre_Capacitacion", Capacitacion));
                DesignTabla.designTrabajadorCapacitacion(frm, idCapacitacion);
            } catch (ParseException | SQLException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public void DesingTablas() throws ParseException {
        DesignTabla.designCapacitacion(frm);
        DesignTabla.designCertificado(frm);
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (frm.jTable_Capacitaciones.getSelectedRow() >= 0
                && frm.jTable_Capacitaciones.getSelectedRow() < frm.jTable_Capacitaciones.getRowCount()) {
            String Capacitacion = frm.jTable_Capacitaciones.getValueAt(
                    frm.jTable_Capacitaciones.getSelectedRow(), 0).toString();
            try {
                int idCapacitacion = Integer.parseInt(QueryFuctions.Capturar("capacitacion", "idCapacitacion", "nombre_Capacitacion", Capacitacion));
                DesignTabla.designTrabajadorCapacitacion(frm, idCapacitacion);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlAreasPuestos.class
                        .getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (frm.jTable_Certificaciones.getSelectedRow() >= 0
                && frm.jTable_Certificaciones.getSelectedRow() < frm.jTable_Certificaciones.getRowCount()) {
            String Certificado = frm.jTable_Certificaciones.getValueAt(
                    frm.jTable_Certificaciones.getSelectedRow(), 0).toString();
            try {
                int idCapacitacion = Integer.parseInt(QueryFuctions.Capturar("certificado", "idCertificacion", "nombre_certificacion", Certificado));
                DesignTabla.designCertificacion(frm, idCapacitacion);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
