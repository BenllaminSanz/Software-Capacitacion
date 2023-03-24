//Contexto de las clases que se instancian para el controlado la ventana Editar Capacitacion
package ContextController;

import Model.Capacitacion;
import Querys.ConsultasCapacitacion;
import Subviews.IFrmEditarCapacitacion;

public class ContextoEditarCapacitacion {

    public Capacitacion mod;
    public ConsultasCapacitacion modC;
    public IFrmEditarCapacitacion frm;
    public String texto = null;
    public String folio = null;

    public ContextoEditarCapacitacion(String boton, String folioCapacitacion) {
        this.mod = new Capacitacion();
        this.modC = new ConsultasCapacitacion();
        this.frm = new IFrmEditarCapacitacion();
        texto = boton;
        folio = folioCapacitacion;
    }
}
