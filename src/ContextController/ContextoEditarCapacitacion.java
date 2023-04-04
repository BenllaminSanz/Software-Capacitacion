//Contexto de las clases que se instancian para el controlado la ventana Editar Capacitacion
package ContextController;

import Model.Capacitacion;
import Querys.ConsultasCapacitacion;
import Subviews.IFrmEditarCapacitacion;

public class ContextoEditarCapacitacion {

    public Capacitacion modeloCapacitacion;
    public ConsultasCapacitacion consultasCapacitacion;
    public IFrmEditarCapacitacion ventanaEditarCapacitacion;
    public String texto = null;
    public String folio = null;

    public ContextoEditarCapacitacion(String textoBotón, String folioCapacitacion) {
        this.modeloCapacitacion = new Capacitacion();
        this.consultasCapacitacion = new ConsultasCapacitacion();
        this.ventanaEditarCapacitacion = new IFrmEditarCapacitacion();
        texto = textoBotón;
        folio = folioCapacitacion;
    }
}
