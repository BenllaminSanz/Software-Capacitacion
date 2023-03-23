package Controller;

import ContextController.ContextoCapacitaciones;
import Model.Capacitacion;
import Tables.DesingTabla;
import View.IFrmCapacitaciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CtrlCapacitacion implements ActionListener {

    private final Capacitacion mod;
    private final IFrmCapacitaciones frm;
    public static PreparedStatement ps = null;
    public static ResultSet rs = null;

    //Relacionamos el controlador con la vista
    public CtrlCapacitacion(ContextoCapacitaciones contexto) {
        this.mod = contexto.modL;
        this.frm = contexto.frmL;
        this.frm.jMenuItem1.addActionListener(this);
    }

    void iniciar() {
        DesingTablas();
    }

    public void DesingTablas() {
        try {
            DesingTabla.disignCapacitacion(frm);
        } catch (ParseException ex) {
            Logger.getLogger(CtrlCapacitacion.class.getName()).log(Level.SEVERE,
                    "Error al llamar al diseño de la Tabla: ", ex);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == frm.jMenuItem1){
            
        }
    }
}
