//Ventana Principal para la vista del Administrador
package General;

import Controller.CtrlAdministrador;
import View.FrmAdministrador;

public class InicioAdministrador {

    public static void main(String[] args) {
        //Llamamos la vista del Administrador
        FrmAdministrador frm = new FrmAdministrador();
        //Llamamos el controlador del Login
        //Mostramos ventana
        CtrlAdministrador ctrl = new CtrlAdministrador(frm);
        ctrl.iniciar();
        frm.setVisible(true);
    }
}
