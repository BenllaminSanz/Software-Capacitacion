/*Funciones dentro del programa para modificar segun la necesidad el texto 
de los botones de las ventanas asi como asignar datos dentro de los parametros
obtenidos entre las base de datos y la vista*/
package Funtions;

import Model.Area;
import Model.Curso;
import Model.HistorialCurso;
import Querys.ConsultasArea;
import Querys.ConsultasPuesto;
import Querys.ConsultasTrabajador;
import Model.Puesto;
import Model.RequerimientosCurso;
import Model.Trabajador;
import Querys.ConsultasCurso;
import Querys.ConsultasHistorialCurso;
import Querys.ConsultasRequerimientosCurso;
import Subviews.IFrmEditarArea;
import Subviews.IFrmEditarCurso;
import Subviews.IFrmEditarRequerimiento;
import Subviews.IFrmEditarHistorialCurso;
import Subviews.IFrmEditarPuesto;
import Subviews.IFrmEditarTrabajador;

public class ButtonFunctions {

    /*Metodo creado para asignar los valores dentro de los componentes de la 
    vista editar trabajador respecto a la seleccion echa en la vista trabajador*/
    public static void TxtBtnTrabajador(String texto, String folio, IFrmEditarTrabajador frm, Trabajador mod, ConsultasTrabajador modC) {
        switch (texto) {
            case "Guardar":
                frm.setTitle("Agregar Trabajador");
                frm.btn_guardar.setText(texto);
                frm.txt_area.addItem("Seleccionar Área...");
                frm.txt_puesto.addItem("Seleccionar Puesto...");
                frm.txt_turno.addItem("Seleccionar Turno...");
                llenarComboBoxesTrabajador(frm);
                frm.repaint();
                break;
            case "Actualizar":
                frm.setTitle("Mofificar Trabajador");
                frm.btn_guardar.setText(texto);
                mod.setFolio_Trabajador(folio);
                if (modC.buscar(mod)) {
                    frm.txt_Folio.setText(mod.getFolio_Trabajador());
                    frm.txt_Nombre.setText(mod.getNombre_Trabajador());
                    frm.txt_Curp.setText(mod.getCURP_Trabajador());
                    frm.txt_RFC.setText(mod.getRFC_Trabajador());
                    frm.txt_IMSS.setText(mod.getIMSS_Trabajador());
                    frm.dt_Ingreso.setDate(DateTools.StringtoDatePDF(mod.getFecha_Antiguedad()));
                    String idx2 = QueryFuctions.CapturaCondicional("area", "idArea",
                            "Nombre_Area", mod.getNombre_Area());
                    QueryFuctions.LlenarComboBox("area", "Nombre_Area", frm.txt_area);
                    frm.txt_area.setSelectedIndex(Integer.parseInt(idx2) - 1);
                    String idx = QueryFuctions.CapturaCondicional("area", "idArea",
                            "Nombre_Area", frm.txt_area.getSelectedItem().toString());
                    QueryFuctions.LlenarComboBoxAnidado("puesto", "area", "area_idArea", "idArea",
                            idx, "Nombre_Puesto", frm.txt_puesto);
                    String puesto = mod.getNombre_Puesto();
                    frm.txt_puesto.setSelectedItem(puesto);
                    String idx3 = QueryFuctions.CapturaCondicional("turno", "idTurno",
                            "nombre_turno", mod.getNombre_Turno());
                    QueryFuctions.LlenarComboBox("turno", "nombre_turno", frm.txt_turno);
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

    public static void TxtBtnArea(String texto, int folio, IFrmEditarArea frm, Area mod, ConsultasArea modC) {
        switch (texto) {
            case "Guardar":
                frm.setTitle("Agregar Área");
                frm.btn_guardar.setText(texto);
                frm.repaint();
                break;
            case "Actualizar":
                frm.setTitle("Moficar Área");
                frm.btn_guardar.setText(texto);
                mod.setIdArea(folio);
                if (modC.buscar(mod)) {
                    frm.txt_Folio.setText(mod.getNombre_Area());
                    frm.txt_descripcion.setText(mod.getDescripcion());
                    frm.repaint();
                    break;
                }
        }
    }

    public static void TxtBtnPuesto(String texto, int folio, IFrmEditarPuesto frm, Puesto mod, ConsultasPuesto modC) {
        switch (texto) {
            case "Guardar":
                frm.setTitle("Agregar Puesto");
                frm.cb_AreaPuesto.addItem("Seleccionar Área...");
                llenarComboBoxesPuesto(frm);
                frm.btn_guardar.setText(texto);
                frm.repaint();
                break;
            case "Actualizar":
                frm.setTitle("Modificar Puesto");
                frm.btn_guardar.setText(texto);
                mod.setIdPuesto(folio);
                if (modC.buscar(mod)) {
                    frm.txt_Puesto.setText(mod.getNombre_Puesto());
                    frm.txt_PuestoIngles.setText(mod.getNombre_Puesto_Ingles());
                    frm.txt_descPuesto.setText(mod.getDescripcion());
                    QueryFuctions.LlenarComboBox("area", "Nombre_Area", frm.cb_AreaPuesto);
                    String puesto = QueryFuctions.CapturaCondicional("area", "Nombre_Area", "idArea", String.valueOf(mod.getArea_idArea()));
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

    public static void TxtBtnCurso(String texto, String folio, IFrmEditarCurso frm, Curso mod, ConsultasCurso modC) {
        switch (texto) {
            case "Guardar":
                frm.setTitle("Agregar Curso");
                frm.btn_agregarCurso.setText(texto);
                QueryFuctions.LlenarComboBox("tipo_curso", "nombre_tipo", frm.cb_tipoCurso);
                QueryFuctions.LlenarComboBox("certificado", "nombre_certificado", frm.jComboBox1);
                frm.repaint();
                break;

            case "Actualizar":
                frm.setTitle("Modificar Curso");
                frm.btn_agregarCurso.setText(texto);
                QueryFuctions.LlenarComboBox("tipo_curso", "nombre_tipo", frm.cb_tipoCurso);
                QueryFuctions.LlenarComboBox("certificado", "nombre_certificado", frm.jComboBox1);
                int id = Integer.parseInt(QueryFuctions.CapturaCondicional(
                        "curso", "idCurso", "nombre_curso", folio));
                mod.setIdCurso(id);
                if (modC.buscar(mod)) {
                    frm.txt_nombreCurso.setText(mod.getNombre_Curso());
                    frm.cb_tipoCurso.setSelectedItem(
                            QueryFuctions.CapturaCondicional(
                                    "tipo_curso", "nombre_tipo", "idtipo_curso",
                                    String.valueOf(mod.getIdTipo_Curso())));
                    frm.jComboBox1.setSelectedItem(
                            QueryFuctions.CapturaCondicional(
                                    "certificado", "nombre_certificado", "idcertificado",
                                    String.valueOf(mod.getIdCertificado())));
                    frm.txt_objetivo.setText(mod.getObjetivo_curso());
                    System.out.println(mod.getIdCertificado());
                    if(mod.getIdCertificado()!= 0){
                        frm.jCheckBox1.setSelected(true);
                        frm.jLabel3.setVisible(true);
                        frm.jComboBox1.setVisible(true);
                        frm.jButton1.setVisible(true);
                    } else{
                        frm.jLabel3.setVisible(false);
                        frm.jComboBox1.setVisible(false);
                        frm.jButton1.setVisible(false);
                    }
                    frm.repaint();
                }
                break;
        }
    }

    private static void llenarComboBoxesTrabajador(IFrmEditarTrabajador frm) {
        QueryFuctions.LlenarComboBox("area", "Nombre_Area", frm.txt_area);
        QueryFuctions.LlenarComboBox("puesto", "Nombre_Puesto", frm.txt_puesto);
        QueryFuctions.LlenarComboBox("turno", "Nombre_Turno", frm.txt_turno);
    }

    private static void llenarComboBoxesPuesto(IFrmEditarPuesto frm) {
        QueryFuctions.LlenarComboBox("area", "Nombre_Area", frm.cb_AreaPuesto);
    }

    public static void TxtBtnHistorialCurso(String texto, String folio, IFrmEditarHistorialCurso frm, HistorialCurso mod, ConsultasHistorialCurso modC) {
        switch (texto) {
            case "Guardar":
                frm.setTitle("Agregar registro del Curso");
                frm.btn_guardar.setText(texto);
                frm.setSize(430, 320);
                frm.repaint();
                break;

            case "Actualizar":
                frm.setTitle("Modificar registro del Curso");
                frm.btn_guardar.setText(texto);
                mod.setIdHistorialCurso(Integer.parseInt(folio));
                if (modC.buscar(mod)) {
                    frm.cb_curso.setSelectedItem(mod.getNombre_Curso());
                    frm.dc_inicio.setDate(DateTools.StringtoDatePDF(mod.getFecha_inicio()));
                    frm.dc_estimado.setDate(DateTools.StringtoDatePDF(mod.getFecha_estimada()));
                    frm.txt_asistentes.setText(String.valueOf(mod.getAsistentes_estimados()));
                    frm.txt_duracion.setText(String.valueOf(mod.getTiempo_estimado()));
                }
                break;
        }
    }

    public static void TxtBtnRequerimiento(String texto, String folio, IFrmEditarRequerimiento frm, RequerimientosCurso mod, ConsultasRequerimientosCurso modC) {
        switch (texto) {
            case "Guardar":
                frm.setTitle("Agregar requerimiento al Curso");
                frm.btn_guardar.setText(texto);
                frm.repaint();
                break;

            case "Actualizar":
                frm.setTitle("Modificar requerimiento del Curso");
                frm.btn_guardar.setText(texto);
                mod.setIdRequerimiento(Integer.parseInt(folio));
                if (modC.buscar(mod)) {
                    String curso = QueryFuctions.CapturaCondicional("curso", "nombre_curso", "idCurso", 
                            String.valueOf(mod.getIdCurso()));
                    frm.cb_cursos.setSelectedItem(curso);
                    frm.txt_requerimiento.setText(mod.getNombre_requerimiento());
                    frm.txt_descripcion.setText(mod.getDescp_requerimiento());
                    frm.txt_documento.setText(mod.getNombre_archivo());
                }
                break;
        }
    }
}
