/*Funciones dentro del programa para modificar segun la necesidad el texto 
de los botones de las ventanas asi como asignar datos dentro de los parametros
obtenidos entre las base de datos y la vista*/
package Funtions;

import Model.Area;
import Model.Capacitacion;
import Model.Certificado;
import Querys.ConsultasArea;
import Querys.ConsultasPuesto;
import Querys.ConsultasTrabajador;
import Model.Puesto;
import Model.Trabajador;
import Querys.ConsultasCapacitacion;
import Querys.ConsultasCertificado;
import Subviews.IFrmEditarArea;
import Subviews.IFrmEditarCapacitacion;
import Subviews.IFrmEditarCertificado;
import Subviews.IFrmEditarPuesto;
import Subviews.IFrmEditarTrabajador;
import Tables.DesignTabla;
import java.sql.SQLException;
import java.text.ParseException;

public class ButtonFunctions {

    /*Metodo creado para asignar los valores dentro de los componentes de la 
    vista editar trabajador respecto a la seleccion echa en la vista trabajador*/
    public static void TxtBtnTrabajador(String texto, String folio, IFrmEditarTrabajador frm, Trabajador mod, ConsultasTrabajador modC) throws SQLException, ParseException {
        switch (texto) {
            case "Guardar":
                frm.btn_guardar.setText(texto);
                frm.txt_area.addItem("Seleccionar Area");
                llenarComboBoxesTrabajador(frm);
                frm.repaint();
                break;
            case "Actualizar":
                frm.btn_guardar.setText(texto);
                mod.setFolio_Trabajador(folio);
                if (modC.buscar(mod)) {
                    frm.txt_Folio.setText(mod.getFolio_Trabajador());
                    frm.txt_Nombre.setText(mod.getNombre_Trabajador());
                    frm.txt_Curp.setText(mod.getCURP_Trabajador());
                    frm.txt_RFC.setText(mod.getRFC_Trabajador());
                    frm.txt_IMSS.setText(mod.getIMSS_Trabajador());
                    frm.dt_Ingreso.setDate(DateTools.StringtoDatePDF(mod.getFecha_Antiguedad()));

                    String idx2 = QueryFuctions.Capturar("area", "idArea",
                            "Nombre_Area", mod.getNombre_Area());
                    QueryFuctions.Llenar("area", "Nombre_Area", frm.txt_area);
                    frm.txt_area.setSelectedIndex(Integer.parseInt(idx2) - 1);

                    String idx = QueryFuctions.Capturar("area", "idArea",
                            "Nombre_Area", frm.txt_area.getSelectedItem().toString());
                    QueryFuctions.LlenarAnidado("puesto", "area", "area_idArea", "idArea",
                            idx, "Nombre_Puesto", frm.txt_puesto);

                    String puesto = mod.getNombre_Puesto();
                    frm.txt_puesto.setSelectedItem(puesto);

                    String idx3 = QueryFuctions.Capturar("turno", "idTurno",
                            "nombre_turno", mod.getNombre_Turno());
                    QueryFuctions.Llenar("turno", "nombre_turno", frm.txt_turno);
                    frm.txt_turno.setSelectedIndex(Integer.parseInt(idx3) - 1);

                    frm.txt_salario.setText(String.valueOf(mod.getSalarioDiario_Trabajador()));

                    if (mod.getFecha_Cumpleaños() != null) {
                        frm.dt_Cumpleaños.setDate(DateTools.StringtoDatePDF(mod.getFecha_Cumpleaños()));
                    }

                    frm.txt_Email.setText(mod.getEmail_Trabajador());
                    frm.txt_tel.setText(mod.getTel_Trabajador());
                    frm.txtA_Com.setText(mod.getComentario());
                    frm.repaint();
                    break;
                }
        }
    }

    public static void TxtBtnArea(String texto, int folio, IFrmEditarArea frm, Area mod, ConsultasArea modC) throws SQLException, ParseException {
        switch (texto) {
            case "Guardar":
                frm.btn_guardar.setText(texto);
                frm.repaint();
                break;
            case "Actualizar":
                frm.btn_guardar.setText(texto);
                mod.setIdArea(folio);
                if (modC.buscar(mod)) {
                    frm.txt_Folio.setText(mod.getNombre_Area());
                    frm.repaint();
                    break;
                }
        }
    }

    public static void TxtBtnPuesto(String texto, int folio, IFrmEditarPuesto frm, Puesto mod, ConsultasPuesto modC) throws SQLException, ParseException {
        switch (texto) {
            case "Guardar":
                frm.cb_AreaPuesto.addItem("Seleccionar Area");
                llenarComboBoxesPuesto(frm);
                frm.btn_guardar.setText(texto);
                frm.repaint();
                break;
            case "Actualizar":
                frm.btn_guardar.setText(texto);
                mod.setIdPuesto(folio);
                if (modC.buscar(mod)) {
                    frm.txt_Puesto.setText(mod.getNombre_Puesto());
                    frm.txt_PuestoIngles.setText(mod.getNombre_Puesto_Ingles());
                    QueryFuctions.Llenar("area", "Nombre_Area", frm.cb_AreaPuesto);
                    String puesto = QueryFuctions.Capturar("area", "Nombre_Area", "idArea", String.valueOf(mod.getArea_idArea()));
                    frm.cb_AreaPuesto.setSelectedItem(puesto);
                    frm.txt_nivel.setText(mod.getNivel());
                    frm.txt_centrocosto.setText(String.valueOf(mod.getCentro_de_Costo()));
                    frm.txt_totaltbr.setText(String.valueOf(mod.getPropuesto_Trabajadores()));
                    frm.txt_totalturno_tbr.setText(String.valueOf(mod.getPropuesto_Turno()));
                    frm.repaint();
                    break;
                }
        }
    }

    public static void TxtBtnCapacitacion(String texto, String folio, IFrmEditarCapacitacion frm, Capacitacion mod, ConsultasCapacitacion modC) throws SQLException, ParseException {
        switch (texto) {
            case "Guardar":
                frm.btn_guardar.setText(texto);
                frm.repaint();
                frm.setSize(384, 595);
                break;
            case "Actualizar":
                frm.btn_guardar.setText(texto);
                mod.setIdcapacitacion(Integer.parseInt(folio));
                if (modC.buscar(mod)) {
                    frm.txt_Capacitacion.setText(mod.getNombre_capacitacion());
                    frm.txt_Descripcion.setText(mod.getDescripcion());
                    frm.dt_Inicio.setDate(DateTools.StringtoDatePDF(mod.getFecha_inicio()));
                    frm.dt_Cierre.setDate(DateTools.StringtoDatePDF(mod.getFecha_cierre()));
                    frm.txt_HorasC.setText(String.valueOf(mod.getNum_horas()));
                    frm.txt_HorasH.setText(String.valueOf(mod.getHoras_persona()));
                    frm.txt_PersonalE.setText(String.valueOf(mod.getNum_personas()));
                    frm.txt_PersonalA.setText(String.valueOf(mod.getAsistencia()));
                    frm.repaint();
                    break;
                }
        }
    }

    public static void TxtBtnCertificado(String texto, IFrmEditarCertificado frm, Certificado mod, ConsultasCertificado modC) {
        switch (texto) {
            case "Guardar":
                frm.setTitle("Agregar Certificado");
                frm.btn_guardar.setText(texto);
                frm.repaint();
                break;

            case "Actualizar":
                frm.btn_guardar.setText(texto);
                if (modC.buscar(mod)) {
                    frm.txt_Capacitacion.setText(mod.getNombre_certificacion());
                    frm.txtA_Desc.setText(mod.getDescripcion_certificado());
                    DesignTabla.designPuestoCertificado(frm, mod.getIdcertificacion());
                    frm.repaint();
                }
                break;
        }
    }

    private static void llenarComboBoxesTrabajador(IFrmEditarTrabajador frm) {
        QueryFuctions.Llenar("area", "Nombre_Area", frm.txt_area);
        QueryFuctions.Llenar("puesto", "Nombre_Puesto", frm.txt_puesto);
        QueryFuctions.Llenar("turno", "Nombre_Turno", frm.txt_turno);
    }

    private static void llenarComboBoxesPuesto(IFrmEditarPuesto frm) {
        QueryFuctions.Llenar("area", "Nombre_Area", frm.cb_AreaPuesto);
    }
}
