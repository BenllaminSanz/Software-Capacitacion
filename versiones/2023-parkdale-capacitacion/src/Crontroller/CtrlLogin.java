//Controlador de la vista Login
package Crontroller;

import Model.ConsultasLogin;
import Model.Usuario;
import View.FrmAdministrador;
import View.FrmLogin;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class CtrlLogin implements ActionListener {

    private final Usuario mod;
    private final ConsultasLogin modC;
    private final FrmLogin frm;
    private String user = "";
    private String password = "";

    //Relacionamos el controlador con la vista
    public CtrlLogin(Usuario mod, ConsultasLogin modC, FrmLogin frm) {
        this.mod = mod;
        this.modC = modC;
        this.frm = frm;
        this.frm.btn_Access.addActionListener(this);
    }

    //LLamamos  a la  ventana y definimos sus caracteristicas
    public void inicar() {
        frm.setSize(400, 250);
        frm.setResizable(false);
        frm.setTitle("Acceso al sistema");
        frm.setLocationRelativeTo(null);

        //Agregar Logo como imagen en JLabel
        ImageIcon wallpaper_logo = new ImageIcon("src/imagenes/LogoParkdale.png");
        Icon icono_logo = new ImageIcon(wallpaper_logo.getImage().getScaledInstance(
                frm.jLabel1_Logo.getWidth(), frm.jLabel1_Logo.getHeight(), Image.SCALE_DEFAULT));

        frm.jLabel1_Logo.setIcon(icono_logo);
        frm.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btn_Access) {
            user = frm.txt_User.getText().trim();
            password = frm.txt_password.getText().trim();

            //Mensaje para campos en blanco
            //Funcional 19/01/2023
            if (!user.equals("") || !password.equals("")) {
                try {
                    mod.setUsername(user);
                    mod.setPassword(password);

                    if (modC.iniciar(mod)) {
                        if (mod.getTipo_nivel().equalsIgnoreCase("Administrador")
                                && mod.getStatus().equalsIgnoreCase("Activo")) {
                            frm.dispose();
                            new FrmAdministrador().setVisible(true);
                        } else if (mod.getTipo_nivel().equalsIgnoreCase("Capturista")
                                && mod.getStatus().equalsIgnoreCase("Activo")) {
                            frm.dispose();
//                            new FrmAdministrador().setVisible(true);
                        } else if (mod.getTipo_nivel().equalsIgnoreCase("Tecnico")
                                && mod.getStatus().equalsIgnoreCase("Activo")) {
                            frm.dispose();
//                            new FrmAdministrador().setVisible(true);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Datos de acceso incorrectos");
                        frm.txt_User.setText("");
                        frm.txt_password.setText("");
                    }
                } catch (HeadlessException ex) {
                    JOptionPane.showMessageDialog(null, "Error al iniciar sesión");
                    System.err.print(ex);
                }
            } else {
                JOptionPane.showMessageDialog(null, "No deje espacios en blanco");
            }
        }
    }
}
