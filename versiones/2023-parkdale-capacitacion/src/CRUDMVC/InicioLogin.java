//Pantalla de Login del Sistema
//Se solicitan varios usuarios: Administrador, Capturista y Tecnico(Programador)
package CRUDMVC;

import Crontroller.CtrlLogin;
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
        CtrlLogin ctrl = new CtrlLogin(mod, modC, frm);
        ctrl.inicar();
        frm.setVisible(true);
    }
}
