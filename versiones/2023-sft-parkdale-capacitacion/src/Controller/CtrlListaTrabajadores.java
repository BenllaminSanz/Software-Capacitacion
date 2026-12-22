package Controller;

import Documents.GeneratorPDF_LBU;
import Model.Trabajador;
import Subviews.IFrmVentanaFecha;
import com.toedter.calendar.JMonthChooser;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class CtrlListaTrabajadores implements ActionListener {

    private final IFrmVentanaFecha frm;
    private final Trabajador mod;
    private final String title;
    private final String desc;

    public CtrlListaTrabajadores(Trabajador mod, IFrmVentanaFecha frm, String title, String desc) {
        this.frm = frm;
        this.mod = mod;
        this.title = title;
        this.desc = desc;
    }

    public void iniciar() {
        Date fecha = new Date();
        SimpleDateFormat formatFecha = new SimpleDateFormat("dd/MM/YYYY");
        formatFecha.format(fecha);
        Calendar date = Calendar.getInstance();
        date.setTime(fecha);
        if (title.equals("Listar Nuevos Trabajadores")) {
            frm.dc_fecha_Inicio.setCalendar(date);
            frm.dc_Mes.setVisible(false);
        } else if (title.equals("Listar Bajas de Trabajadores")) {
            frm.dc_fecha_Inicio.setVisible(false);
        }

        frm.btn_aceptar.addActionListener(this);
        frm.setTitle(title);
        frm.txt_Descriptivo.setText(desc);
        frm.txt_Descriptivo.setHorizontalAlignment(SwingConstants.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btn_aceptar && title.equals("Listar Nuevos Trabajadores")) {
            String fecha = ((JTextField) frm.dc_fecha_Inicio.getDateEditor().getUiComponent()).getText();

            mod.setFecha_Antiguedad(fecha);

            if (GeneratorPDF_LBU.Nuevos_Trabajadores(mod)) {
                
            } else {
                JOptionPane.showMessageDialog(null, "Error al generar");
            }
        } else if (e.getSource() == frm.btn_aceptar && title.equals("Listar Bajas de Trabajadores")) {
            LocalDate fecha = obtenerFechaDesdeJMonthChooser(frm.dc_Mes);
            if (GeneratorPDF_LBU.Bajas_Trabajadores(fecha)) {
                JOptionPane.showMessageDialog(null, "Archivo Bajas generado correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "Error al generar");
            }
        }
    }

    public LocalDate obtenerFechaDesdeJMonthChooser(JMonthChooser monthChooser) {
        int mesSeleccionado = monthChooser.getMonth() + 1; // Agregar 1 ya que los meses en Java se numeran de 0 a 11
        int anioActual = LocalDate.now().getYear();
        return LocalDate.of(anioActual, mesSeleccionado, 1);
    }
}
