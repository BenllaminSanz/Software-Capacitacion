/*Funciones dentro del programa para modificar segun la necesidad el texto 
de los botones de las ventanas asi como asignar datos dentro de los parametros
obtenidos entre las base de datos y la vista*/
package Funtions;

import Model.ConsultasTrabajador;
import Model.Trabajador;
import Subviews.IFrmEditarTrabajador;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class TextBtn {

    /*Metodo creado para asignar los valores dentro de los componentes de la 
    vista editar trabajador respecto a la seleccion echa en la vista trabajador*/
    public static void TxtBtnTrabajador(
            String texto, String folio, IFrmEditarTrabajador frm, Trabajador mod, ConsultasTrabajador modC) throws SQLException, ParseException {
        if (texto.equals("Guardar")) {
            frm.btn_guardar.setText(texto);
            frm.txt_area.addItem("Seleccionar Area");
            llenarComboBoxes(frm);
            frm.repaint();
        } else if (texto.equals("Actualizar")) {
            frm.btn_guardar.setText(texto);
            mod.setFolio_Trabajador(folio);
            if (modC.buscar(mod)) {
                try {
                    frm.txt_Folio.setText(mod.getFolio_Trabajador());
                    frm.txt_Nombre.setText(mod.getNombre_Trabajador());
                    frm.txt_Curp.setText(mod.getCURP_Trabajador());
                    frm.txt_RFC.setText(mod.getRFC_Trabajador());
                    frm.txt_IMSS.setText(mod.getIMSS_Trabajador());
                    frm.dt_Ingreso.setDate(DateTools.StringtoDatePDF(mod.getFecha_Antiguedad()));
                    String idx2 = CbBoxFuctions.Capturar("area", "idArea",
                            "Nombre_Area", mod.getNombre_Area());
                    CbBoxFuctions.Llenar("area", "Nombre_Area", frm.txt_area);
                    frm.txt_area.setSelectedIndex(Integer.parseInt(idx2) - 1);

                    String idx1 = CbBoxFuctions.Capturar("puesto", "idPuesto",
                            "Nombre_Puesto", mod.getNombre_Puesto());
                    
                    CbBoxFuctions.Llenar("puesto", "Nombre_Puesto", frm.txt_puesto);
                    frm.txt_puesto.setSelectedIndex(Integer.parseInt(idx1) - 1);
                    
                    String idx3 = CbBoxFuctions.Capturar("turno", "idTurno",
                            "nombre_turno", mod.getNombre_Turno());
                    CbBoxFuctions.Llenar("turno", "nombre_turno", frm.txt_turno);
                    frm.txt_turno.setSelectedIndex(Integer.parseInt(idx3) - 1);

                    frm.txt_salario.setText(String.valueOf(mod.getSalarioDiario_Trabajador()));
                    
                    if (mod.getFecha_Cumpleaños() != null) {
                        frm.dt_Cumpleaños.setDate(DateTools.StringtoDatePDF(mod.getFecha_Cumpleaños()));
                    }
                    
                    frm.txt_Email.setText(mod.getEmail_Trabajador());
                    frm.txt_tel.setText(mod.getTel_Trabajador());
                    frm.txtA_Com.setText(mod.getComentario());
                } catch (ParseException ex) {
                    Logger.getLogger(TextBtn.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                JOptionPane.showMessageDialog(null,
                        "Error al Cargar Datos, Consulte con el programador");
            }
        }
    }

    private static void llenarComboBoxes(IFrmEditarTrabajador frm) {
        CbBoxFuctions.Llenar("area", "Nombre_Area", frm.txt_area);
        CbBoxFuctions.Llenar("puesto", "Nombre_Puesto", frm.txt_puesto);
        CbBoxFuctions.Llenar("turno", "Nombre_Turno", frm.txt_turno);
    }
}
