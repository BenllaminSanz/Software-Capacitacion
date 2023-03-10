//Controlador de la vista Trabajador
//Recibe la estructura grafica de la vista Trabajador
/*Esta pantalla da una muestra genreal de los trabajares y sus datos,
permite acceder a los mismos y modificarlos, asi como hacer consultas la base
de datos de los trabajadores, asi como facilitar herramientas para adminitar de
manera eficiente estos datos*/
package Controller;

import Funtions.CbBoxFuctions;
import Funtions.ViewTools;
import Funtions.TextPrompt;
import Model.Bajas;
import Model.ConsultasBaja;
import Model.ConsultasSupervisor;
import Model.ConsultasTrabajador;
import Model.Supervisor;
import Model.Trabajador;
import Subviews.IFrmEditarBaja;
import View.FrmAdministrador;
import Subviews.IFrmEditarTrabajador;
import Subviews.IFrmVentanaFecha;
import Tables.DesingTabla;
import View.IFrmTrabajador;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

public class CtrlTrabajador implements ActionListener, KeyListener, ItemListener {

    private final Trabajador mod;
    private final ConsultasTrabajador modC;
    private final Bajas mod2;
    private final ConsultasBaja modC2;
    private final Supervisor mod3;
    private final ConsultasSupervisor modC3;
    private final IFrmTrabajador frm;

    private final FrmAdministrador frmA;
    private final JFileChooser jf = new JFileChooser();
    private File archivo;

    private final FileNameExtensionFilter filter = new FileNameExtensionFilter(
            "Archivo Excel", "xlsx", "xls");

    //Relacionamos el controlador con la vista
    public CtrlTrabajador(Trabajador mod, ConsultasTrabajador modC,
            Bajas mod2, ConsultasBaja modC2, Supervisor mod3, ConsultasSupervisor modC3,
            IFrmTrabajador frm, FrmAdministrador frmA) {
        this.mod = mod;
        this.modC = modC;
        this.mod2 = mod2;
        this.modC2 = modC2;
        this.mod3 = mod3;
        this.modC3 = modC3;
        this.frm = frm;
        this.frmA = frmA;
        this.frm.btn_AgregarTrabajador.addActionListener(this);
        this.frm.btn_RefreshTabla.addActionListener(this);
        this.frm.btn_RefreshTabla2.addActionListener(this);
        this.frm.Item_NuevoTrabajador.addActionListener(this);
        this.frm.Item_TrabajadoresExcel.addActionListener(this);
        this.frm.ItemAgregar.addActionListener(this);
        this.frm.ItemModificar.addActionListener(this);
        this.frm.ItemEliminar.addActionListener(this);
        this.frm.Item_Lista_Nuevos_Tbr.addActionListener(this);
        this.frm.Item_Lista_Bajas_Tbr.addActionListener(this);
        this.frm.ItemEliminar_Baja.addActionListener(this);
        this.frm.ItemRestaurar.addActionListener(this);
        this.frm.ItemModificar_Baja.addActionListener(this);
        this.frm.txt_buscar_Tbr.addKeyListener(this);
        this.frm.txt_buscar_bajas.addKeyListener(this);
        this.frm.cb_Area.addItemListener(this);
        this.frm.ItemAgregarS.addActionListener(this);
        this.frm.ItemModificarS.addActionListener(this);
        this.frm.ItemEliminarS.addActionListener(this);
    }

    //Funcion de inicio
    public void iniciar() throws ParseException, SQLException {
        DesingTabla.disignTrabajador(frm);
        DesingTabla.disignBajas(frm);
        DesingTabla.disignSupervisorEdit(frm);
        CbBoxFuctions.Llenar("area", "Nombre_Area", frm.cb_Area);
        setPlaceholderText();
        setWindowProperties();
        frm.txt_total.setText(String.valueOf(frm.jTable_Trabajadores.getRowCount()));
    }

    private void setPlaceholderText() {
        TextPrompt placeholder1 = new TextPrompt("Folio/Nombre", frm.txt_buscar_Tbr);
    }

    private void setWindowProperties() {
        frm.setResizable(false);
        frm.setTitle("Trabajadores en Nomina");
        frm.setSize(925, 630);
        frm.txt_total.setText(String.valueOf(frm.jTable_Trabajadores.getRowCount()));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Botones "Agregar Trabajador"
        if (e.getSource() == frm.btn_AgregarTrabajador || e.getSource() == frm.ItemAgregar
                || e.getSource() == frm.Item_NuevoTrabajador) {

            try {
                IFrmEditarTrabajador frmT = new IFrmEditarTrabajador();
                //Llamada al Controlador de trabajador
                String txtBoton = "Guardar";
                CtrlEditarTrabajador ctrl = new CtrlEditarTrabajador(mod, modC, frmT, txtBoton, null);
                ctrl.iniciar();

                ViewTools.Centrar(frmA, frmT);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

//      Refrescar la lista de trabajadores
        if (e.getSource() == frm.btn_RefreshTabla) {
            try {
                actualizar();
            } catch (ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

//        Cargar Trabajadores desde archivo Excel
        if (e.getSource() == frm.Item_TrabajadoresExcel) {
            jf.setFileFilter(filter);
            int select = jf.showOpenDialog(frm);

            if (select == JFileChooser.APPROVE_OPTION) {
                int option = JOptionPane.showConfirmDialog(null,
                        "Recuerde guardar y cerrar el Excel de consulta... \n"
                        + "¿Desea actualizar los trabajadores ya existes en la base de datos? \n"
                        + "(Esto modificara los trabajadores con la información de archivo Excel seleccionado)",
                        "Actualizar", JOptionPane.OK_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE);

                archivo = jf.getSelectedFile();
                String ruta = archivo.getAbsolutePath();
                try {
                    frm.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if (modC.cargarExcel(ruta, option)) {
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                        int registros = modC.registros;
                        JOptionPane.showMessageDialog(null,
                                "Carga de exitosa, " + registros + " registros nuevos.");
                        actualizar();
                    }
                } catch (IOException | SQLException | ParseException | InvalidFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Error al cargar archivo: " + ex);
                }
            }
        }

        //Abre la ventana para modificar el trabajador seleccionado
        if (e.getSource() == frm.ItemModificar) {
            try {
                String folio = frm.jTable_Trabajadores.getValueAt(
                        frm.jTable_Trabajadores.getSelectedRow(), 0).toString();

                IFrmEditarTrabajador frmT = new IFrmEditarTrabajador();
                //Llamada al Controlador de trabajador
                String txtBoton = "Actualizar";
                CtrlEditarTrabajador ctrl = new CtrlEditarTrabajador(mod, modC, frmT, txtBoton, folio);
                ctrl.iniciar();

                ViewTools.Centrar(frmA, frmT);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        //Elimina un trabajador seleccionado en la tabla
        if (e.getSource() == frm.ItemEliminar) {
            String folio = frm.jTable_Trabajadores.getValueAt(
                    frm.jTable_Trabajadores.getSelectedRow(), 0).toString();

            mod.setFolio_Trabajador(folio);

            int i = JOptionPane.showConfirmDialog(null, "¿Seguro de Eliminar este Trabajador?");

            if (i == 0) {
                if (modC.eliminar(mod)) {
                    JOptionPane.showMessageDialog(null, "Registro Eliminado");
                    try {
                        actualizar();
                    } catch (ParseException ex) {
                        Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Error al eliminar");
                }
            } else if (i == 1) {
            }
        }

        //Elimina un trabajador seleccionado en la tabla
        if (e.getSource() == frm.ItemRestaurar) {
            String folio = frm.jTable_Bajas.getValueAt(
                    frm.jTable_Bajas.getSelectedRow(), 0).toString();

            mod2.setFolio_Trabajador(folio);

            int i = JOptionPane.showConfirmDialog(null, "¿Seguro de restaurar este Trabajador");

            if (i == 0) {
                try {
                    if (modC2.buscar(mod2)) {
                        mod.setFolio_Trabajador(mod2.getFolio_Trabajador());
                        mod.setNombre_Trabajador(mod2.getNombre_Trabajador());
                        mod.setCURP_Trabajador(mod2.getCURP_Trabajador());
                        mod.setRFC_Trabajador(mod2.getRFC_Trabajador());
                        mod.setIMSS_Trabajador(mod2.getIMSS_Trabajador());
                        mod.setFecha_Antiguedad(mod2.getFecha_Antiguedad());
                        mod.setÁrea_Trabajador(mod2.getÁrea_Trabajador());
                        mod.setPuesto_Trabajador(mod2.getPuesto_Trabajador());
                        mod.setTurno_Trabajador(mod2.getTurno_Trabajador());
                        mod.setSalarioDiario_Trabajador(mod2.getSalarioDiario_Trabajador());
                        mod.setFecha_Cumpleaños(mod2.getFecha_Cumpleaños());
                        mod.setEmail_Trabajador(mod2.getEmail_Trabajador());
                        mod.setTel_Trabajador(mod2.getTeléfono_Trabajador());
                        mod.setComentario(mod2.getComentario());

                        if (modC.registrar(mod) && modC2.eliminar(mod2)) {
                            JOptionPane.showMessageDialog(null, "Trabajador: "
                                    + mod2.getFolio_Trabajador() + " restaurado");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al restaurar");
                    }
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }

        //Elimina un trabajador seleccionado en la tabla
        if (e.getSource() == frm.ItemEliminar_Baja) {
            String folio = frm.jTable_Bajas.getValueAt(
                    frm.jTable_Bajas.getSelectedRow(), 0).toString();

            mod2.setFolio_Trabajador(folio);

            int i = JOptionPane.showConfirmDialog(null, "¿Seguro de Eliminar este Trabajador permanentemente?");

            if (i == 0) {
                if (modC2.eliminar(mod2)) {
                    JOptionPane.showMessageDialog(null, "Registro Eliminado Permanentemente");
                    try {
                        actualizar_bajas();
                    } catch (ParseException ex) {
                        Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Error al eliminar");
                }
            }
        }

        //Modifica un trabajador seleccionado en la tabla
        if (e.getSource() == frm.ItemModificar_Baja) {
            try {
                String folio = frm.jTable_Bajas.getValueAt(
                        frm.jTable_Bajas.getSelectedRow(), 0).toString();
                mod2.setFolio_Trabajador(folio);
                IFrmEditarBaja frmT = new IFrmEditarBaja();
                //Llamada al Controlador de trabajador
                CtrlEditarBaja ctrl = new CtrlEditarBaja(mod2, modC2, frmT, folio);
                ctrl.iniciar();

                ViewTools.Centrar(frmA, frmT);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (e.getSource() == frm.Item_Lista_Nuevos_Tbr) {
            String title = "Listar Nuevos Trabajadores";
            String desc = "Selecciona la Fecha de Ingreso de los nuevos trabajadores";
            IFrmVentanaFecha frmT = new IFrmVentanaFecha();
            CtrlListaTrabajadores ctrl = new CtrlListaTrabajadores(mod, frmT, title, desc);
            ctrl.iniciar();

            ViewTools.Centrar(frmA, frmT);
        }

        if (e.getSource() == frm.Item_Lista_Bajas_Tbr) {
            String title = "Listar Bajas de Trabajadores";
            String desc = "Selecciona la Fecha de Baja de los trabajadores";
            IFrmVentanaFecha frmT = new IFrmVentanaFecha();
            CtrlListaTrabajadores ctrl = new CtrlListaTrabajadores(mod, frmT, title, desc);
            ctrl.iniciar();

            ViewTools.Centrar(frmA, frmT);
        }

        if (e.getSource() == frm.btn_RefreshTabla2) {
            try {
                actualizar_bajas();
            } catch (ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == frm.txt_buscar_Tbr) {
            String texto = frm.txt_buscar_Tbr.getText();
            if (texto.equals("")) {
                try {
                    DesingTabla.disignTrabajador(frm);
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                try {
                    DesingTabla.disignTrabajadorB(frm, texto);
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }

        if (e.getSource() == frm.txt_buscar_bajas) {
            String texto = frm.txt_buscar_bajas.getText();
            if (texto.equals("")) {
                try {
                    DesingTabla.disignBajas(frm);
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                try {
                    DesingTabla.disignBajasB(frm, texto);
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }

//        //Elimina un trabajador seleccionado en la tabla
//        if (e.getSource() == frm.ItemAgregarS) {
//            try {
//                String folio = frm.jTable_Supervisores.getValueAt(
//                        frm.jTable_Supervisores.getSelectedRow(), 0).toString();
//                
//                mod3.setId_supervisor(
//                        CbBoxFuctions.Capturar("supervisor", "idSupervisor", "Nombre_Supervisor", folio));
//                
//                if (modC3.buscar(mod3)) {
//                    frm.txt_NombreSupervisor.setText(mod3.getNombre_supervisor());
//                    frm.cb_Area.setSelectedItem(mod3.getNombre_area());
//                }
//            } catch (SQLException ex) {
//                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            if (frm.cb_Area.getSelectedIndex() >= 0) {
                try {
                    DesingTabla.disignPuestoSupervisorEdit(frm);
                } catch (ParseException | SQLException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    public void limpiar() {
        frm.txt_buscar_Tbr.setText(null);
    }

    public void actualizar() throws ParseException {
        DesingTabla.disignTrabajador(frm);
        frm.txt_total.setText(String.valueOf(frm.jTable_Trabajadores.getRowCount()));
        limpiar();
    }

    public void actualizar_bajas() throws ParseException {
        DesingTabla.disignBajas(frm);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }
}
