//Controlador de la ventana Admistrador
//Recibe la estructura grafica de Frame Administrador
/*Esta vista en la pantalla principal del sistema donde se requiere tener todas
las funciones del programa sin mas restricciones que las necesarias para que el 
programa funcine correctamente, esta ventana será la que use el administrador 
del sistema*/
package Controller;

import Funtions.DateTools;
import Funtions.ViewTools;
import Model.Area;
import Model.Bajas;
import Model.Conexion;
import Model.ConsultasArea;
import Model.ConsultasBaja;
import Model.ConsultasPuesto;
import Model.ConsultasSupervisor;
import Model.ConsultasTrabajador;
import Model.LBU;
import Model.Puesto;
import Model.Supervisor;
import Model.Trabajador;
import View.FrmAdministrador;
import View.IFrmAreasPuestos;
import View.IFrmLBU;
import View.IFrmTrabajador;
import java.awt.Cursor;
import static java.awt.Frame.MAXIMIZED_BOTH;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class CtrlAdministrador implements ActionListener {

    private final FrmAdministrador frame;

    //Relación Controlador-Vista
    public CtrlAdministrador(FrmAdministrador frame) {
        this.frame = frame;
        this.frame.btn_Trabajadores.addActionListener(this);
        this.frame.btn_LBU.addActionListener(this);
        this.frame.btn_Certificaciones.addActionListener(this);
        this.frame.btn_AreasPuestos.addActionListener(this);
        this.frame.itm_Trabajdores.addActionListener(this);
        this.frame.itm_LBU.addActionListener(this);
        this.frame.itm_CmbTurnos.addActionListener(this);
        this.frame.itm_AreasPuestos.addActionListener(this);
    }

    public void iniciar() {
        setLookAndFeel();
        setLogo();
        setWindowProperties();

        cambioTurnoFecha();
    }

    private void setLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException | ClassNotFoundException ex) {
            Logger.getLogger(CtrlLogin.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void setLogo() {
        ImageIcon logo = new ImageIcon(ClassLoader.getSystemResource("Images/LogoParkdale.png"));
        Icon icon = new ImageIcon(logo.getImage().getScaledInstance(
                frame.jLabel_Logo.getWidth(), frame.jLabel_Logo.getHeight(), Image.SCALE_SMOOTH));
        frame.jLabel_Logo.setIcon(icon);
    }

    private void setWindowProperties() {
        frame.setTitle("Vista Administrador");
        frame.setSize(1000, 750);
        frame.setExtendedState(MAXIMIZED_BOTH);
        frame.setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Botón para iniciar la pantalla Trabajador
        if (e.getSource() == frame.btn_AreasPuestos || e.getSource() == frame.itm_AreasPuestos) {
            String x = IFrmTrabajador.x;
            frame.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            if (x == null) {
                //Llamamos las clases necesarias para trabajador
                Area modT = new Area();
                ConsultasArea modC = new ConsultasArea();
                Puesto mod2 = new Puesto();
                ConsultasPuesto modC2 = new ConsultasPuesto();
                IFrmAreasPuestos frmT = new IFrmAreasPuestos();
                //Llamada al Controlador de trabajador
                CtrlAreasPuestos ctrl = new CtrlAreasPuestos(modT, modC, mod2, modC2, frmT, frame);
                try {
                    ctrl.iniciar();
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlAdministrador.class.getName()).log(Level.SEVERE, null, ex);
                }
                frame.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                //LLamado de la vista Trabajador
                ViewTools.Centrar(frame, frmT);
            }
        }
        
        //Botón para iniciar la pantalla Trabajador
        if (e.getSource() == frame.btn_Trabajadores || e.getSource() == frame.itm_Trabajdores) {
            String x = IFrmTrabajador.x;
            frame.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            if (x == null) {
                //Llamamos las clases necesarias para trabajador
                Trabajador modT = new Trabajador();
                ConsultasTrabajador modC = new ConsultasTrabajador();
                Bajas mod2 = new Bajas();
                ConsultasBaja modC2 = new ConsultasBaja();
                Supervisor mod3 = new Supervisor();
                ConsultasSupervisor modC3 = new ConsultasSupervisor();
                IFrmTrabajador frmT = new IFrmTrabajador();
                //Llamada al Controlador de trabajador
                CtrlTrabajador ctrl = new CtrlTrabajador(modT, modC, mod2, modC2, mod3, modC3, frmT, frame);
                try {
                    ctrl.iniciar();
                    frame.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                } catch (ParseException | SQLException ex) {
                    Logger.getLogger(CtrlAdministrador.class.getName()).log(Level.SEVERE,
                            null, "Error al cargar ventana trabajador" + ex);
                    frame.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                }

                //LLamado de la vista Trabajador
                ViewTools.Centrar(frame, frmT);
            }
        }

        //Botón del LBU
        if (e.getSource() == frame.btn_LBU || e.getSource() == frame.itm_LBU) {
            String x = IFrmLBU.x;
            frame.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            if (x == null) {
                //Llamamos las clases necesarias para trabajador
                LBU modL = new LBU();
                IFrmLBU frmL = new IFrmLBU();
                //Llamada al Controlador de trabajador
                CtrlLBUGeneral ctrl = new CtrlLBUGeneral(modL, frmL);
                try {
                    ctrl.iniciar();
                    frame.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlAdministrador.class.getName()).log(Level.SEVERE,
                            null, "Error al cargar la pantalla LBU Operativo" + ex);
                    frame.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                }

                //LLamado de la vista Trabajador
                ViewTools.Centrar(frame, frmL);
            }
        }

        if (e.getSource() == frame.itm_CmbTurnos) {
            try {
                cambioTurnoManual();
            } catch (SQLException ex) {
                Logger.getLogger(CtrlAdministrador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private void cambioTurnoFecha() {
        LocalDateTime fechaActual = LocalDateTime.now();
        int mesActual = fechaActual.getMonthValue();
        int diaActual = fechaActual.getDayOfMonth();

        if (diaActual == 6 && (mesActual % 3) == 0) {
            String message = "Hoy es día " + diaActual + " de " + DateTools.obtenerNombreMes(mesActual)
                    + ". ¿Desea autorizar el cambio de turno?";
            int opcion = JOptionPane.showConfirmDialog(frame, message,
                    "Cambio de turno", JOptionPane.YES_NO_OPTION);

            if (opcion == JOptionPane.YES_OPTION) {
                frame.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                Conexion con = new Conexion();
                Connection conn = con.getConnection();
                CallableStatement cs = null;
                String sql = "{CALL sistema_capacitacion.cambiar_turnos_fecha()}";

                try {
                    cs = conn.prepareCall(sql);
                    cs.execute();
                    JOptionPane.showConfirmDialog(frame, "Cambio Exitoso de Turno",
                            "Cambio de turno", JOptionPane.CLOSED_OPTION);
                    frame.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

                } catch (SQLException e) {
                    JOptionPane.showConfirmDialog(frame,
                            "Cambio Exitoso de Fallido. Contacte con el programador.",
                            "Cambio de turno", JOptionPane.CLOSED_OPTION);
                    frame.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    System.err.println(e);
                } finally {
                    try {
                        if (cs != null) {
                            cs.close();
                        }
                        if (conn != null) {
                            conn.close();
                        }
                    } catch (SQLException e) {
                        System.err.println(e);
                    }
                }
            }
        }
    }

    private void cambioTurnoManual() throws SQLException {
        LocalDateTime fechaActual = LocalDateTime.now();
        int mesActual = fechaActual.getMonthValue();
        int diaActual = fechaActual.getDayOfMonth();

        String message = "Hoy es día " + diaActual + " de " + DateTools.obtenerNombreMes(mesActual)
                + ". ¿Desea autorizar el cambio de turno manualmente?";
        int opcion = JOptionPane.showConfirmDialog(frame, message,
                "Cambio de turno", JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            frame.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            Conexion con = new Conexion();
            Connection conn = con.getConnection();
            CallableStatement cs = null;
            String sql = "{CALL sistema_capacitacion.cambiar_turnos()}";

            try {
                cs = conn.prepareCall(sql);
                cs.execute();
                JOptionPane.showConfirmDialog(frame, "Cambio Exitoso de Turno",
                        "Cambio de turno", JOptionPane.CLOSED_OPTION);
                frame.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

            } catch (SQLException e) {
                JOptionPane.showConfirmDialog(frame,
                        "Cambio Exitoso de Fallido. Contacte con el programador.",
                        "Cambio de turno", JOptionPane.CLOSED_OPTION);
                frame.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                System.err.println(e);
            } finally {
                try {
                    if (cs != null) {
                        cs.close();
                    }
                    if (conn != null) {
                        conn.close();
                    }
                } catch (SQLException e) {
                    System.err.println(e);
                }
            }
        }
    }
}
