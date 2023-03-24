package ContextController;

import Model.Capacitacion;
import Querys.ConsultasCapacitacion;
import View.FrmAdministrador;
import View.IFrmCapacitaciones;

public class ContextoCapacitaciones {

    public Capacitacion modL;
    public ConsultasCapacitacion modC;
    public IFrmCapacitaciones frmL;
    public FrmAdministrador frame;

    public ContextoCapacitaciones(FrmAdministrador frm) {
        modL = new Capacitacion();
        modC = new ConsultasCapacitacion();
        frmL = new IFrmCapacitaciones();
        frame = frm;
    }
}
