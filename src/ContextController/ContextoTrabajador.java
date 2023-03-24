//Contexto de las clases que se instancian para el controlado la ventana Trabajador
package ContextController;

import Model.Bajas;
import Querys.ConsultasBaja;
import Querys.ConsultasSupervisor;
import Querys.ConsultasTrabajador;
import Model.Supervisor;
import Model.Trabajador;
import View.FrmAdministrador;
import View.IFrmTrabajador;

public class ContextoTrabajador {
    public Trabajador modT;
    public ConsultasTrabajador modC;
    public Bajas mod2;
    public ConsultasBaja modC2;
    public Supervisor mod3;
    public ConsultasSupervisor modC3;
    public IFrmTrabajador frmT;
    public FrmAdministrador frame;

    public ContextoTrabajador(FrmAdministrador frm) {
        modT = new Trabajador();
        modC = new ConsultasTrabajador();
        mod2 = new Bajas();
        modC2 = new ConsultasBaja();
        mod3 = new Supervisor();
        modC3 = new ConsultasSupervisor();
        frmT = new IFrmTrabajador();
        frame =  frm;
    }
}
