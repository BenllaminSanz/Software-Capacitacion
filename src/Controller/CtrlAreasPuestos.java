package Controller;

import ContextController.ContextoAreasPuestos;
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
    
    public CtrlAreasPuestos(ContextoAreasPuestos contexto) {
        this.modelo_Area = contexto.mod;
        this.consultas_Area = contexto.modC;
        this.modelo_Bajas = contexto.mod2;
        this.consultas_Bajas = contexto.modC2;
        this.frame_AreaPuestos = contexto.frmT;
        this.frmA = contexto.frame;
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
