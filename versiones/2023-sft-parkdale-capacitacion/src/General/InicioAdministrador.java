//Ventana Principal para la vista del Administrador
package General;

import Controller.CtrlAdministrador;
import View.FrmAdministrador;

public class InicioAdministrador {

    public static void main(String[] args) {
        //Llamamos la vista del Administrador
        FrmAdministrador frm_Administrador = new FrmAdministrador();
        //Llamamos el controlador del Login
        //Mostramos ventana
        CtrlAdministrador ctrl_Administrador = new CtrlAdministrador(frm_Administrador);
        ctrl_Administrador.iniciar();
        frm_Administrador.setVisible(true);
    }
}
