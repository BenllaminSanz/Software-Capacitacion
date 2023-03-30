package Controller;

import ContextController.ContextoCapacitacionTrabajador;
import ContextController.ContextoCapacitaciones;
import ContextController.ContextoEditarCapacitacion;
import Funtions.QueryFuctions;
import Funtions.ViewTools;
import Model.Capacitacion;
import Model.Trabajador;
import Querys.ConsultasCapacitacion;
import Querys.ConsultasTrabajador;
import Tables.DesingTabla;
import View.FrmAdministrador;
import View.IFrmCapacitaciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class CtrlCapacitacion implements ActionListener, ListSelectionListener {

    private final Capacitacion modC;
    private final ConsultasCapacitacion modCC;
    public Trabajador modT;
    public ConsultasTrabajador modTC;
    private final IFrmCapacitaciones frm;
    public static PreparedStatement ps = null;
    public static ResultSet rs = null;
    private final FrmAdministrador frmA;

    //Relacionamos el controlador con la vista
    public CtrlCapacitacion(ContextoCapacitaciones contexto) {
        this.modC = contexto.modC;
        this.modCC = contexto.modCC;
        this.modT = contexto.modT;
        this.modTC = contexto.modTC;
        this.frm = contexto.frmL;
        this.frmA = contexto.frame;
        this.frm.AgregarCapacitacion.addActionListener(this);
        this.frm.ModificarCapacitacion.addActionListener(this);
        this.frm.EliminarCapacitacion.addActionListener(this);
        this.frm.jTable_Capacitaciones.getSelectionModel().addListSelectionListener(this);
        this.frm.jTable_Certificaciones.getSelectionModel().addListSelectionListener(this);
        this.frm.btn_agregarArea.addActionListener(this);
        this.frm.item_AgregarTrabajadorCapacitacion.addActionListener(this);
        this.frm.item_EliminarTrabajadorCapacitacion.addActionListener(this);
        this.frm.btn_agregarPuesto.addActionListener(this);
        this.frm.btn_act1.addActionListener(this);
        this.frm.btn_act2.addActionListener(this);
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
                ViewTools.Centrar(frmA, contexto.frm);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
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
                ViewTools.Centrar(frmA, contexto.frm);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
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
                Logger.getLogger(CtrlCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        List<Object> validSourcesAgregarTrabajador = Arrays.asList(frm.btn_agregarPuesto, frm.item_AgregarTrabajadorCapacitacion);
        if (validSourcesAgregarTrabajador.contains(e.getSource())) {
            try {
                String cap = frm.jTable_Capacitaciones.getValueAt(
                        frm.jTable_Capacitaciones.getSelectedRow(), 0).toString();
                String folio = QueryFuctions.Capturar("capacitacion", "idcapacitacion", "nombre_capacitacion", cap);
                modC.setIdcapacitacion(Integer.parseInt(folio));
                ContextoCapacitacionTrabajador contexto = new ContextoCapacitacionTrabajador(modC);
                CtrlCapacitacionTrabajador ctrl = new CtrlCapacitacionTrabajador(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, contexto.frm);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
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
                    DesingTabla.designTrabajadorCapacitacion(frm, idCapacitacion);

                } else {
                    JOptionPane.showMessageDialog(null, "Error al guardar");
                }
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        List<Object> validSourcesActualizar1 = Arrays.asList(frm.btn_act1);
        if (validSourcesActualizar1.contains(e.getSource())) {
            try {
                DesingTabla.designCapacitacion(frm);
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
                DesingTabla.designTrabajadorCapacitacion(frm, idCapacitacion);
            } catch (ParseException | SQLException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public void DesingTablas() throws ParseException {
        DesingTabla.designCapacitacion(frm);
        DesingTabla.designCertificado(frm);
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (frm.jTable_Capacitaciones.getSelectedRow() >= 0
                && frm.jTable_Capacitaciones.getSelectedRow() < frm.jTable_Capacitaciones.getRowCount()) {
            String Capacitacion = frm.jTable_Capacitaciones.getValueAt(
                    frm.jTable_Capacitaciones.getSelectedRow(), 0).toString();
            try {
                int idCapacitacion = Integer.parseInt(QueryFuctions.Capturar("capacitacion", "idCapacitacion", "nombre_Capacitacion", Capacitacion));
                DesingTabla.designTrabajadorCapacitacion(frm, idCapacitacion);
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
                DesingTabla.designCertificacion(frm, idCapacitacion);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlAreasPuestos.class
                        .getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
