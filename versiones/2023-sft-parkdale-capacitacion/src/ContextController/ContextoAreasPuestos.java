//Contexto de las clases que se instancian para el controlado la ventana Areas y Puestos
package ContextController;

import Model.Area;
import Querys.ConsultasArea;
import Querys.ConsultasPuesto;
import Model.Puesto;
import View.FrmAdministrador;
import View.IFrmAreasPuestos;

public class ContextoAreasPuestos {
    public Area modeloArea;
    public ConsultasArea consultasArea;
    public Puesto modeloPuesto;
    public ConsultasPuesto consultasPuesto;
    public IFrmAreasPuestos ventanaAreasPuestos;
    public FrmAdministrador ventanaAdministrador;

    public ContextoAreasPuestos(FrmAdministrador frmAdministrador) {
        modeloArea = new Area();
        consultasArea = new ConsultasArea();
        modeloPuesto = new Puesto();
        consultasPuesto = new ConsultasPuesto();
        ventanaAreasPuestos = new IFrmAreasPuestos();
        ventanaAdministrador = frmAdministrador;
    }
}
