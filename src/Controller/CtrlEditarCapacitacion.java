package Controller;

import ContextController.ContextoEditarCapacitacion;
import Funtions.ButtonFunctions;
import Model.Capacitacion;
import Querys.ConsultasCapacitacion;
import Subviews.IFrmEditarCapacitacion;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class CtrlEditarCapacitacion implements ActionListener, ItemListener {

    private final Capacitacion mod;
    private final ConsultasCapacitacion modC;
    private final IFrmEditarCapacitacion frm;
    private String texto = null;
    private String folio = null;

    //Relacionamos el controlador con la vista
    public CtrlEditarCapacitacion(ContextoEditarCapacitacion contexto) {
        this.mod = contexto.mod;
        this.modC = contexto.modC;
        this.frm = contexto.frm;
        this.texto = contexto.texto;
        this.folio = contexto.folio;
        this.frm.btn_guardar.addActionListener(this);
        this.frm.btn_limpiar.addActionListener(this);
        this.frm.btn_cancelar.addActionListener(this);
        this.frm.jComboBox1.addItemListener(this);
    }

    void iniciar() throws SQLException, ParseException {
        ButtonFunctions.TxtBtnCapacitacion(texto, folio, frm, mod, modC);
        frm.setTitle("Modificar Curso");
        frm.txt_PersonalA.setEditable(false);
        frm.txt_HorasH.setEditable(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Función del botón Guardar
        if (e.getSource() == frm.btn_guardar && frm.btn_guardar.getText().equals("Guardar")) {
            try {
                //Capturamos los datos de la ventana en la instacia del objeto Trabajador
                mod.setNombre_capacitacion(frm.txt_Capacitacion.getText());
                mod.setDescripcion(frm.txt_Descripcion.getText());
                String fecha1 = ((JTextField) frm.dt_Inicio.getDateEditor().getUiComponent()).getText();
                mod.setFecha_inicio(fecha1);
                String fecha2 = ((JTextField) frm.dt_Cierre.getDateEditor().getUiComponent()).getText();
                mod.setFecha_cierre(fecha2);
                mod.setNum_horas(Double.parseDouble(frm.txt_HorasC.getText()));
                mod.setNum_personas(Integer.parseInt(frm.txt_PersonalE.getText()));
                //Variable para determinar confrmación del usuario
                int i = JOptionPane.showConfirmDialog(null,
                        "¿Seguro de agregar este Trabajador?");

                //Condicion de confirmacion
                if (i == 0) {
                    //Llamada a la funcion de registrar enviando los datos guardados en la instacia
                    if (modC.registrar(mod)) {
                        JOptionPane.showMessageDialog(null, "Registro Existoso");
                        limpiar();
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al guardar");
                    }
                }
            } catch (NumberFormatException | ParseException ex) {
                JOptionPane.showMessageDialog(null, "No deje espacios en blanco");
                System.err.println(" Error en la entrada de Datos: " + ex);
            }
        }

        //Función del botón Modificar
        if (e.getSource() == frm.btn_guardar && frm.btn_guardar.getText().equals("Actualizar")) {
            try {
                //Capturamos los datos de la ventana en la instacia del objeto Trabajador
                mod.setNombre_capacitacion(frm.txt_Capacitacion.getText());
                mod.setDescripcion(frm.txt_Descripcion.getText());
                String fecha1 = ((JTextField) frm.dt_Inicio.getDateEditor().getUiComponent()).getText();
                mod.setFecha_inicio(fecha1);
                String fecha2 = ((JTextField) frm.dt_Cierre.getDateEditor().getUiComponent()).getText();
                mod.setFecha_cierre(fecha2);
                mod.setNum_horas(Double.parseDouble(frm.txt_HorasC.getText()));
                mod.setNum_personas(Integer.parseInt(frm.txt_PersonalE.getText()));
                //Llamada a la funcion de modificar enviando los datos guardados en la instacia
                if (modC.modificar(mod, folio)) {
                    JOptionPane.showMessageDialog(null, "Registro Modificado");
                    frm.dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Error al modificar");
                }
            } catch (ParseException ex) {
                Logger.getLogger(CtrlEditarCapacitacion.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        //Función del botón Cancelar
        if (e.getSource() == frm.btn_cancelar) {
            frm.dispose();
        }

        //Función del botón Limpiar
        if (e.getSource() == frm.btn_limpiar) {
            limpiar();
        }
    }

    //Metodo para limpiar las casillas
    public void limpiar() {
        frm.txt_Capacitacion.setText(null);
        frm.txt_Descripcion.setText(null);
        frm.dt_Inicio.setCalendar(null);
        frm.dt_Cierre.setCalendar(null);
        frm.txt_HorasC.setText(null);
        frm.txt_HorasH.setText(null);
        frm.txt_PersonalE.setText(null);
        frm.txt_PersonalA.setText(null);

    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
             String selectedItem = (String) e.getItem();
            if (selectedItem.equals("Operativo")) {
            }
        }
    }
}
