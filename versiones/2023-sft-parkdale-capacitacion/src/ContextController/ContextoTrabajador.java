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
    public Trabajador modeloTrabajador;
    public ConsultasTrabajador consultasTrabajador;
    public Bajas modeloBaja;
    public ConsultasBaja consultasBaja;
    public Supervisor modeloSupervisor;
    public ConsultasSupervisor consultasSupervisor;
    public IFrmTrabajador ventanaTrabajador;
    public FrmAdministrador ventanaAdministrador;

    public ContextoTrabajador(FrmAdministrador frmAdministrador) {
        modeloTrabajador = new Trabajador();
        consultasTrabajador = new ConsultasTrabajador();
        modeloBaja = new Bajas();
        consultasBaja = new ConsultasBaja();
        modeloSupervisor = new Supervisor();
        consultasSupervisor = new ConsultasSupervisor();
        ventanaTrabajador = new IFrmTrabajador();
        ventanaAdministrador =  frmAdministrador;
    }
}
