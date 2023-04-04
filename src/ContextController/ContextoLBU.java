//Contexto de las clases que se instancian para el controlado la ventana LBU Operativo
package ContextController;

import Model.LBU;
import View.FrmAdministrador;
import View.IFrmLBU;

public class ContextoLBU {

    public LBU modeloLBU;
    public IFrmLBU ventanaLBU;
    public FrmAdministrador ventanaAdministrador;

    public ContextoLBU(FrmAdministrador frmAdministrador) {
        modeloLBU = new LBU();
        ventanaLBU = new IFrmLBU();
        ventanaAdministrador = frmAdministrador;
    }
}
