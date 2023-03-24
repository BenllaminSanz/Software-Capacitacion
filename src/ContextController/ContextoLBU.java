//Contexto de las clases que se instancian para el controlado la ventana LBU Operativo
package ContextController;

import Model.LBU;
import View.FrmAdministrador;
import View.IFrmLBU;

public class ContextoLBU {

    public LBU modL;
    public IFrmLBU frmL;
    public FrmAdministrador frame;

    public ContextoLBU(FrmAdministrador frm) {
        modL = new LBU();
        frmL = new IFrmLBU();
        frame = frm;
    }
}
