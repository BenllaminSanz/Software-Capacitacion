package Crontroller;

import Model.ConsultasTrabajador;
import Model.Trabajador;
import View.FrmTrabajador;
import View.IFrameTrabajador;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class CtrlTrabajador implements ActionListener {

    //Variables para el uso de las clases
    private final Trabajador mod;
    private final ConsultasTrabajador modC;
    private final FrmTrabajador frm;

    //Inicializacion del controlador, clases y botones
    public CtrlTrabajador(Trabajador mod, ConsultasTrabajador modC, FrmTrabajador frm) {
        this.mod = mod;
        this.modC = modC;
        this.frm = frm;
        this.frm.btnGuardar.addActionListener(this);
        this.frm.btnModificar.addActionListener(this);
        this.frm.btnBorrar.addActionListener(this);
        this.frm.btnLimpiar.addActionListener(this);
        this.frm.btnBuscar.addActionListener(this);
        this.frm.btnCargar.addActionListener(this);
    }

    //Ejecucion de la ventana
    public void iniciar() {
        frm.setSize(980,530);
        frm.setTitle("Prueba Conexion");
        frm.setLocation(0,0);
    }

    
    //Acciones de los botones 
    @Override
    public void actionPerformed(ActionEvent e) {

        //Función del botón Guardar
        if (e.getSource() == frm.btnGuardar) {
            mod.setFolio_Trabajador(frm.jtfFolio.getText());
            mod.setNombre_Trabajador(frm.jtfNombre.getText());
            mod.setCURP_Trabajador(frm.jtfCurp.getText());
            mod.setRFC_Trabajador(frm.jtfRFC.getText());

            //Convertir la entrada de tipo java.util.date a un String
            String fecha = ((JTextField) frm.jdcFecha.getDateEditor().getUiComponent()).getText();
            
            try {
                mod.setFecha_Antiguedad(Date.valueOf(cmbFecha(fecha)));
            } catch (ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
            mod.setÁrea_Trabajador(frm.jtfArea.getText());
            mod.setTurno_Trabajador(frm.jtfTurno.getText());
            mod.setPuesto_Trabajador(frm.jtfPuesto.getText());
            mod.setSalarioDiario_Trabajador(Double.valueOf(frm.jtfSalario.getText()));

            if (modC.registrar(mod)) {
                JOptionPane.showMessageDialog(null, "Registro Existoso");
                limpiar();
            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar");
            }
        }

        //Función del botón Modificar
        if (e.getSource() == frm.btnModificar) {
            mod.setFolio_Trabajador(frm.jtfFolio.getText());
            mod.setNombre_Trabajador(frm.jtfNombre.getText());
            mod.setCURP_Trabajador(frm.jtfCurp.getText());
            mod.setRFC_Trabajador(frm.jtfRFC.getText());

            //Convertir la entrada de tipo java.util.date a un String
            String fecha = ((JTextField) frm.jdcFecha.getDateEditor().getUiComponent()).getText();
            
            try {
                mod.setFecha_Antiguedad(Date.valueOf(cmbFecha(fecha)));
            } catch (ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
            mod.setÁrea_Trabajador(frm.jtfArea.getText());
            mod.setTurno_Trabajador(frm.jtfTurno.getText());
            mod.setPuesto_Trabajador(frm.jtfPuesto.getText());
            mod.setSalarioDiario_Trabajador(Double.valueOf(frm.jtfSalario.getText()));

            if (modC.modificar(mod)) {
                JOptionPane.showMessageDialog(null, "Registro Modificado");
            } else {
                JOptionPane.showMessageDialog(null, "Error al modificar");
            }
        }

        //Función del botón Borrar
        if (e.getSource() == frm.btnBorrar) {
            mod.setFolio_Trabajador(frm.jtfFolio.getText());

            if (modC.eliminar(mod)) {
                JOptionPane.showMessageDialog(null, "Registro Eliminado");
                limpiar();
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar");
            }
        }

        //Función del botón Buscar
        if (e.getSource() == frm.btnBuscar) {
            mod.setFolio_Trabajador(frm.jtfFolio.getText());

            if (modC.buscar(mod)) {
                frm.jtfNombre.setText(mod.getNombre_Trabajador());
                frm.jtfCurp.setText(mod.getCURP_Trabajador());
                frm.jtfRFC.setText(mod.getRFC_Trabajador());
                frm.jdcFecha.setDate(mod.getFecha_Antiguedad());
                frm.jtfArea.setText(mod.getÁrea_Trabajador());
                frm.jtfTurno.setText(mod.getTurno_Trabajador());
                frm.jtfPuesto.setText(mod.getPuesto_Trabajador());
                frm.jtfSalario.setText(mod.getSalarioDiario_Trabajador().toString());
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro el registro");
                limpiar();
            }

            if (e.getSource() == frm.btnLimpiar) {
                limpiar();
            }
        }

        //Cargar Traajadores desde archivo Excel
        if (e.getSource() == frm.btnCargar) {
            try {
                if (modC.Cargar()) {
                    JOptionPane.showMessageDialog(null, "Registro Existoso");
                }
            } catch (IOException | SQLException | ParseException ex) {
                JOptionPane.showMessageDialog(null, "Error en el registro" + ex);
            }
        }

        //Función del botón Limpiar
        if (e.getSource() == frm.btnLimpiar) {
            limpiar();
        }
    }

    //Metodo para limpiar las casillas
    public void limpiar() {
        frm.jtfFolio.setText(null);
        frm.jtfNombre.setText(null);
        frm.jtfCurp.setText(null);
        frm.jtfRFC.setText(null);
        frm.jdcFecha.setCalendar(null);
        frm.jtfArea.setText(null);
        frm.jtfTurno.setText(null);
        frm.jtfPuesto.setText(null);
        frm.jtfSalario.setText(null);
    }

    //Metodo de coversión de fechas Excel a MySQL
    private static String cmbFecha(String fecha) throws ParseException {
        SimpleDateFormat prs = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat frm = new SimpleDateFormat("yyyy-MM-dd");
        
        java.util.Date date = prs.parse(fecha);
        String fechaA = frm.format(date);
        return fechaA;
    }
}
