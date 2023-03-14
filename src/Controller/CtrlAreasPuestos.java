package Controller;

import Funtions.CbBoxFuctions;
import Model.Area;
import Model.ConsultasArea;
import Model.ConsultasPuesto;
import Model.Puesto;
import Tables.DesingTabla;
import View.FrmAdministrador;
import View.IFrmAreasPuestos;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.TableModel;

public class CtrlAreasPuestos implements ListSelectionListener {
    
    private final Area modelo_Area;
    private final ConsultasArea consultas_Area;
    private final Puesto modelo_Bajas;
    private final ConsultasPuesto consultas_Bajas;
    private final IFrmAreasPuestos frame_AreaPuestos;
    private final FrmAdministrador frmA;
    
    public CtrlAreasPuestos(Area mod, ConsultasArea modC,
            Puesto mod2, ConsultasPuesto modC2,
            IFrmAreasPuestos frm, FrmAdministrador frmA) {
        this.modelo_Area = mod;
        this.consultas_Area = modC;
        this.modelo_Bajas = mod2;
        this.consultas_Bajas = modC2;
        this.frame_AreaPuestos = frm;
        this.frmA = frmA;
        this.frame_AreaPuestos.jTable_Areas.getSelectionModel().addListSelectionListener(this);
    }
    
    public void iniciar() throws ParseException {
        setWindowProperties();
        DesingTabla.disignAreas(frame_AreaPuestos);
    }
    
    private void setWindowProperties() {
        frame_AreaPuestos.setResizable(false);
        frame_AreaPuestos.setTitle("Área y Puestos");
        frame_AreaPuestos.setSize(925, 630);
    }
    
    @Override
    public void valueChanged(ListSelectionEvent e) {
        int selectedRow = frame_AreaPuestos.jTable_Areas.getSelectedRow();
        if (selectedRow != -1) {
            TableModel model = frame_AreaPuestos.jTable_Areas.getModel();
            String nombre_Area = model.getValueAt(selectedRow, 0).toString();
            try {
                int idArea = Integer.parseInt(CbBoxFuctions.Capturar("area", "idArea", "nombre_Area", nombre_Area));
                DesingTabla.disignPuestosArea(frame_AreaPuestos, idArea);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlAreasPuestos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
