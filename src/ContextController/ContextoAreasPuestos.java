//Contexto de las clases que se instancian para el controlado la ventana Areas y Puestos
package ContextController;

import Model.Area;
import Querys.ConsultasArea;
import Querys.ConsultasPuesto;
import Model.Puesto;
import View.FrmAdministrador;
import View.IFrmAreasPuestos;

public class ContextoAreasPuestos {
    public Area mod;
    public ConsultasArea modC;
    public Puesto mod2;
    public ConsultasPuesto modC2;
    public IFrmAreasPuestos frmT;
    public FrmAdministrador frame;

    public ContextoAreasPuestos(FrmAdministrador frm) {
        mod = new Area();
        modC = new ConsultasArea();
        mod2 = new Puesto();
        modC2 = new ConsultasPuesto();
        frmT = new IFrmAreasPuestos();
        frame = frm;
    }
}
