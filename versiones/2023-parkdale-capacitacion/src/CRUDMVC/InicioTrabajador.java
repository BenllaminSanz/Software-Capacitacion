//Main del programa general
//sujeta a agregar un menú y mas componentes coexistentes
package CRUDMVC;

import Crontroller.CtrlTrabajador;
import Model.ConsultasTrabajador;
import Model.Trabajador;
import View.FrmTrabajador;

public class InicioTrabajador {
    public static void main(String[] args){
        //Lllamamos a las clases necesarias para iniciar con la pantalla
        //para el manejo de los datos de los trabajadores
        
        //Cargamos Modelos y vista
        Trabajador mod = new Trabajador();
        ConsultasTrabajador modC = new ConsultasTrabajador();
        FrmTrabajador frm = new FrmTrabajador();
        
        //Control de trabajador
        CtrlTrabajador ctrl = new CtrlTrabajador(mod, modC, frm);
        ctrl.iniciar();
        //Mostramos ventana
        frm.setVisible(true);
    }
}
