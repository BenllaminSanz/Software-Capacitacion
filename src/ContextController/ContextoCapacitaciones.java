//Contexto de las clases que se instancian para el controlado la ventana Capacitaciones
package ContextController;

import Model.Capacitacion;
import Model.Trabajador;
import Querys.ConsultasCapacitacion;
import Querys.ConsultasTrabajador;
import View.FrmAdministrador;
import View.IFrmCapacitaciones;

public class ContextoCapacitaciones {

    public Trabajador modT;
    public ConsultasTrabajador modTC;
    public Capacitacion modC;
    public ConsultasCapacitacion modCC;
    public IFrmCapacitaciones frmL;
    public FrmAdministrador frame;

    public ContextoCapacitaciones(FrmAdministrador frm) {
        this.modT = new Trabajador();
        this.modTC = new ConsultasTrabajador();
        this.modC = new Capacitacion();
        this.modCC = new ConsultasCapacitacion();
        frmL = new IFrmCapacitaciones();
        frame = frm;
    }
}
