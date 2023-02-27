//Ventana Principal para la vista del Administrador
//Se solicitan varios usuarios: Administrador, Capturista y Tecnico(Programador)
package General;

import Controller.CtrlLogin;
import Model.ConsultasLogin;
import Model.Usuario;
import View.FrmLogin;

public class InicioLogin {
    public static void main(String[] args) {
        //Llamamos la vista del Login
        Usuario mod = new Usuario();
        ConsultasLogin modC = new ConsultasLogin();
        FrmLogin frm = new FrmLogin();

        //Llamaos el controlador del Login
        //Mostramos ventana
        CtrlLogin ctrl = new CtrlLogin(mod, modC, frm) {};
        ctrl.iniciar();
        frm.setVisible(true);
    }
}
