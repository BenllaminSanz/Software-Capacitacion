package Controller;

import Documents.Generator_PDF;
import Model.Trabajador;
import Subviews.IFrmVentanaFechaListaTrabajador;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class CtrlListaNuevosTrabajadores implements ActionListener {

    private final IFrmVentanaFechaListaTrabajador frm;
    private final Trabajador mod;

    public CtrlListaNuevosTrabajadores(Trabajador mod, IFrmVentanaFechaListaTrabajador frm) {
        this.frm = frm;
        this.mod = mod;
    }

    public void iniciar() {
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd/MM/YYYY");
        formatFecha.format(fecha);
        Calendar date = Calendar.getInstance();
        date.setTime(fecha);
        frm.dc_fechaingreso.setCalendar(date);
        frm.btn_aceptar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btn_aceptar) {
            String fecha = ((JTextField) frm.dc_fechaingreso.getDateEditor().getUiComponent()).getText();

            mod.setFecha_Antiguedad(fecha);

            try {
                if (Generator_PDF.Nuevos_Trabajadores(mod)) {
                    
                } else {
                    JOptionPane.showMessageDialog(null, "Error al generar");
                }
            } catch (ParseException ex) {
                Logger.getLogger(CtrlListaNuevosTrabajadores.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
