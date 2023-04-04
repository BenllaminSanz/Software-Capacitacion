//Contexto de las clases que se instancian para el controlado la ventana 
//Capacitacion Trabajador, que agrega a los trabajadores en un Capacitación
package ContextController;

import Model.Capacitacion;
import Model.Trabajador;
import Querys.ConsultasCapacitacion;
import Querys.ConsultasTrabajador;
import Subviews.IFrmTrabajadorCapacitacion;

public class ContextoCapacitacionTrabajador {

    public Trabajador modeloTrabajador;
    public ConsultasTrabajador consultasTrabajador;
    public Capacitacion modeloCapacitacion;
    public ConsultasCapacitacion consultasCapacitacion;
    public IFrmTrabajadorCapacitacion ventanaTrabajadorCapacitacion;

    public ContextoCapacitacionTrabajador(Capacitacion modCapacitacion) {
        this.modeloTrabajador = new Trabajador();
        this.consultasTrabajador = new ConsultasTrabajador();
        this.modeloCapacitacion = modCapacitacion;
        this.consultasCapacitacion = new ConsultasCapacitacion();
        this.ventanaTrabajadorCapacitacion = new IFrmTrabajadorCapacitacion();
    }
}
