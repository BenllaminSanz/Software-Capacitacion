package Crontroller;

import View.FrmAdministrador;
import View.IFrameTrabajador;
import java.awt.event.ActionEvent;

public class CtrlAdministrador {

    private final FrmAdministrador frm;

    //Relacionamos el controlador con la vista
    public CtrlAdministrador(FrmAdministrador frm) {
        this.frm = frm;
    }

    public void iniciar() {
        //Tamaño de la ventana
        frm.setSize(1000, 600);
        frm.setResizable(false);
        frm.setTitle("Vista Administrador");
        frm.setLocationRelativeTo(null);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btn_Trabajador) {
            IFrameTrabajador iFT = new IFrameTrabajador();
            
            frm.desktop_administrador.add(iFT);
            iFT.show();
        }
    }
}
