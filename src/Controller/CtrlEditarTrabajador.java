//Controlador de la ventana Editar Trabajador
//Recibe la estructura grafica de Frame EditarTrabajador
/*Esta pantalla debe permitir al administrador modificar el aspecto general 
del trabajador, todas sus caractersiticas y relaciones con la empresa con 
respecto a la estructura marcada en la base de datos*/
package Controller;

import Funtions.TextBtn;
import Funtions.CbBoxFuctions;
import Model.ConsultasTrabajador;
import Model.Trabajador;
import Subviews.IFrmEditarTrabajador;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class CtrlEditarTrabajador implements ActionListener {

    private final Trabajador mod;
    private final ConsultasTrabajador modC;
    private final IFrmEditarTrabajador frm;
    private String texto = null;
    private String folio = null;

    //Relacionamos el controlador con la vista
    public CtrlEditarTrabajador(
            Trabajador mod, ConsultasTrabajador modC, IFrmEditarTrabajador frm, String texto, String folio) {
        this.mod = mod;
        this.modC = modC;
        this.frm = frm;
        this.texto = texto;
        this.folio = folio;
        this.frm.btn_guardar.addActionListener(this);
        this.frm.btn_limpiar.addActionListener(this);
        this.frm.btn_cancelar.addActionListener(this);
    }

    //Funcion de inicio
    public void iniciar() throws SQLException, ParseException {
        //Caracteristicas de la ventana
        frm.setTitle("Trabajador");
        frm.setSize(720, 600);

        //Metodo para asignar texto al boton
        TextBtn.TxtBtnTrabajador(texto, folio, frm, mod, modC);
    }

    //Acciones de los botones 
    @Override
    public void actionPerformed(ActionEvent e) {
        //Función del botón Guardar
        if (e.getSource() == frm.btn_guardar && frm.btn_guardar.getText().equals("Guardar")) {
            try {
                //Capturamos los datos de la ventana en la instacia del objeto Trabajador
                mod.setFolio_Trabajador(frm.txt_Folio.getText());
                mod.setNombre_Trabajador(frm.txt_Nombre.getText());
                mod.setCURP_Trabajador(frm.txt_Curp.getText());
                mod.setRFC_Trabajador(frm.txt_RFC.getText());
                mod.setIMSS_Trabajador(frm.txt_IMSS.getText());

                //Convertir la entrada de tipo java.util.date a un String
                String fecha = ((JTextField) frm.dt_Ingreso.getDateEditor().getUiComponent()).getText();
                mod.setFecha_Antiguedad(fecha);

                String area = frm.txt_area.getSelectedItem().toString();
                mod.setÁrea_Trabajador(Integer.parseInt(CbBoxFuctions.Capturar(
                        "area", "idArea", "Nombre_Area", area)));

                String turno = frm.txt_turno.getSelectedItem().toString();
                mod.setTurno_Trabajador(Integer.parseInt(CbBoxFuctions.Capturar(
                        "turno", "idturno", "nombre_turno", turno)));

                String puesto = frm.txt_puesto.getSelectedItem().toString();
                mod.setPuesto_Trabajador(Integer.parseInt(CbBoxFuctions.Capturar(
                        "puesto", "idPuesto", "Nombre_Puesto", puesto)));

                mod.setSalarioDiario_Trabajador(Double.valueOf(frm.txt_salario.getText()));

                String fecha1 = ((JTextField) frm.dt_Cumpleaños.getDateEditor().getUiComponent()).getText();
                mod.setFecha_Cumpleaños(fecha1);

                mod.setEmail_Trabajador(frm.txt_Email.getText());
                mod.setTel_Trabajador(frm.txt_tel.getText());
                mod.setComentario(frm.txtA_Com.getText());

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
            } catch (NumberFormatException er) {
                JOptionPane.showMessageDialog(null, "No deje espacios en blanco");
                System.err.println(" Error en la entrada de Datos" + er);
            } catch (SQLException ex) {
                Logger.getLogger(CtrlEditarTrabajador.class.getName()).log(Level.SEVERE, null,
                        "Erro al ingresar datos a la base de datos: " + ex);
            } catch (ParseException ex) {
                Logger.getLogger(CtrlEditarTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        //Función del botón Modificar
        if (e.getSource() == frm.btn_guardar && frm.btn_guardar.getText().equals("Actualizar")) {
            try {
                //Capturamos los datos de la ventana en la instacia del objeto Trabajador
                mod.setFolio_Trabajador(frm.txt_Folio.getText());
                mod.setNombre_Trabajador(frm.txt_Nombre.getText());
                mod.setCURP_Trabajador(frm.txt_Curp.getText());
                mod.setRFC_Trabajador(frm.txt_RFC.getText());
                mod.setIMSS_Trabajador(frm.txt_IMSS.getText());

                //Convertir la entrada de tipo java.util.date a un String
                String fecha = ((JTextField) frm.dt_Ingreso.getDateEditor().getUiComponent()).getText();
                mod.setFecha_Antiguedad(fecha);

                String area = frm.txt_area.getSelectedItem().toString();
                mod.setÁrea_Trabajador(Integer.parseInt(CbBoxFuctions.Capturar(
                        "area", "idArea", "Nombre_Area", area)));

                String turno = frm.txt_turno.getSelectedItem().toString();
                mod.setTurno_Trabajador(Integer.parseInt(CbBoxFuctions.Capturar(
                        "turno", "idturno", "nombre_turno", turno)));

                String puesto = frm.txt_puesto.getSelectedItem().toString();
                mod.setPuesto_Trabajador(Integer.parseInt(CbBoxFuctions.Capturar(
                        "puesto", "idPuesto", "Nombre_Puesto", puesto)));

                mod.setSalarioDiario_Trabajador(Double.valueOf(frm.txt_salario.getText()));

                String fecha1 = ((JTextField) frm.dt_Cumpleaños.getDateEditor().getUiComponent()).getText();
                mod.setFecha_Cumpleaños(fecha1);

                mod.setEmail_Trabajador(frm.txt_Email.getText());
                mod.setTel_Trabajador(frm.txt_tel.getText());
                mod.setComentario(frm.txtA_Com.getText());

                //Llamada a la funcion de modificar enviando los datos guardados en la instacia
                if (modC.modificar(mod, folio)) {
                    JOptionPane.showMessageDialog(null, "Registro Modificado");
                    limpiar();
                } else {
                    JOptionPane.showMessageDialog(null, "Error al modificar");
                }
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlEditarTrabajador.class.getName()).log(Level.SEVERE, null, ex);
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
        frm.txt_Folio.setText(null);
        frm.txt_Nombre.setText(null);
        frm.txt_Curp.setText(null);
        frm.txt_RFC.setText(null);
        frm.txt_IMSS.setText(null);
        frm.dt_Ingreso.setCalendar(null);
        frm.txt_area.setSelectedIndex(0);
        frm.txt_turno.setSelectedIndex(0);
        frm.txt_puesto.setSelectedIndex(0);
        frm.txt_salario.setText(null);
        frm.dt_Cumpleaños.setCalendar(null);
        frm.txt_Email.setText(null);
        frm.txt_tel.setText(null);
        frm.txtA_Com.setText(null);
    }
}
