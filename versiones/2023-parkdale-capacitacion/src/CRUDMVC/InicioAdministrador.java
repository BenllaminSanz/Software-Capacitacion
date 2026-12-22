package CRUDMVC;

import Crontroller.CtrlAdministrador;
import View.FrmAdministrador;

public class InicioAdministrador {

    public static void main(String[] args) {
        //Llamamos la vista del Administrador
        FrmAdministrador frm = new FrmAdministrador();

        //Llamaos el controlador del Login
        //Mostramos ventana
        CtrlAdministrador ctrl = new CtrlAdministrador(frm);
        ctrl.iniciar();
        frm.setVisible(true);
    }
}
