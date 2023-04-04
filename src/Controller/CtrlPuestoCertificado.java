package Controller;

import ContextController.ContextoPuestoCertificado;
import Funtions.QueryFuctions;
import Model.Certificado;
import Model.Puesto;
import Querys.ConsultasCertificado;
import Subviews.IFrmEditarCertificado;
import Subviews.IFrmPuestoCertificado;
import Tables.DesignTabla;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class CtrlPuestoCertificado implements ActionListener {

    private final Puesto modP;
    private final Certificado mod;
    private final ConsultasCertificado modC;
    private final IFrmEditarCertificado frmE;
    private final IFrmPuestoCertificado frm;

    public CtrlPuestoCertificado(ContextoPuestoCertificado contexto) {
        this.mod = contexto.modeloCertificado;
        this.modP = contexto.modeloPuesto;
        this.modC = contexto.consultasCertificado;
        this.frmE = contexto.ventanaEditarCertificado;
        this.frm = contexto.ventanaAdministrador;
        this.frm.btn_AgregarPuesto.addActionListener(this);
        this.frm.btn_RefreshTabla.addActionListener(this);
        this.frm.btn_filtrar.addActionListener(this);
        this.frm.btn_cancelar.addActionListener(this);
    }

    void iniciar() {
        DesignTabla.designPuestoCertificadoAgregar(frm, modP.getIdPuesto());
        QueryFuctions.Llenar("area", "Nombre_Area", frm.Cb_area);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btn_AgregarPuesto) {
            int[] selectedRows = frm.jTable_Trabajadores.getSelectedRows();
            List<String> rows = new ArrayList<>();

            for (int i = 0; i < selectedRows.length; i++) {
                try {
                    String pt = frm.jTable_Trabajadores.getValueAt(selectedRows[i], 1).toString();
                    String idPt = QueryFuctions.Capturar("puesto", "idPuesto", "Nombre_Puesto", pt);
                    rows.add(idPt);
                } catch (SQLException ex) {
                    Logger.getLogger(CtrlPuestoCertificado.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

            if (modC.registrarPuesto(mod, rows)) {
                DesignTabla.designPuestoCertificadoAgregar(frm, mod.getIdcertificacion());
                DesignTabla.designPuestoCertificado(frmE, mod.getIdcertificacion());
                JOptionPane.showMessageDialog(frm, "Puestos relacionados");
            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar");
            }
        }

        if (e.getSource() == frm.btn_filtrar) {
            try {
                String area = frm.Cb_area.getSelectedItem().toString();
                int idarea = Integer.parseInt(QueryFuctions.Capturar("area", "idArea", "nombre_Area", area));
                DesignTabla.designPuestoCertificadoAgregarFiltrado(frm, mod.getIdcertificacion(),idarea);
            } catch (SQLException ex) {
                Logger.getLogger(CtrlPuestoCertificado.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (e.getSource() == frm.btn_RefreshTabla) {
            DesignTabla.designPuestoCertificadoAgregar(frm, mod.getIdcertificacion());
        }

        //Función del botón Cancelar
        if (e.getSource() == frm.btn_cancelar) {
            frm.dispose();
        }
    }
}
