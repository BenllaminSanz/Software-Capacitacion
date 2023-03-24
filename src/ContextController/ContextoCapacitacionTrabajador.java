package ContextController;

import Model.Capacitacion;
import Model.Trabajador;
import Querys.ConsultasCapacitacion;
import Querys.ConsultasTrabajador;
import Subviews.IFrmTrabajadorCapacitacion;

public class ContextoCapacitacionTrabajador {

    public Trabajador modT;
    public ConsultasTrabajador modTC;
    public Capacitacion modC;
    public ConsultasCapacitacion modCC;
    public IFrmTrabajadorCapacitacion frm;

    public ContextoCapacitacionTrabajador(Capacitacion modC) {
        this.modT = new Trabajador();
        this.modTC = new ConsultasTrabajador();
        this.modC = modC;
        this.modCC = new ConsultasCapacitacion();
        this.frm = new IFrmTrabajadorCapacitacion();
    }
}
