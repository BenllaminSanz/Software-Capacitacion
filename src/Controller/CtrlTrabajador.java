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
import Model.Turno;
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
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

public class CtrlTrabajador implements ActionListener, KeyListener, ItemListener {

    private final Trabajador modelo_Trabajador;
    private final ConsultasTrabajador consultas_Trabajador;
    private final Bajas modelo_Bajas;
    private final ConsultasBaja consultas_Bajas;
    private final Supervisor modelo_Supervisor;
    private final ConsultasSupervisor consultas_Supervisor;
    private final IFrmTrabajador frame_Trabajador;

    private final FrmAdministrador frmA;
    private final JFileChooser jf = new JFileChooser();
    private File archivo;

    private final FileNameExtensionFilter filter = new FileNameExtensionFilter(
            "Archivo Excel", "xlsx", "xls");

    //Relacionamos el controlador con la vista
    public CtrlTrabajador(Trabajador mod, ConsultasTrabajador modC,
            Bajas mod2, ConsultasBaja modC2, Supervisor mod3, ConsultasSupervisor modC3,
            IFrmTrabajador frm, FrmAdministrador frmA) {
        this.modelo_Trabajador = mod;
        this.consultas_Trabajador = modC;
        this.modelo_Bajas = mod2;
        this.consultas_Bajas = modC2;
        this.modelo_Supervisor = mod3;
        this.consultas_Supervisor = modC3;
        this.frame_Trabajador = frm;
        this.frmA = frmA;
        this.frame_Trabajador.btn_AgregarTrabajador.addActionListener(this);
        this.frame_Trabajador.btn_RefreshTabla.addActionListener(this);
        this.frame_Trabajador.btn_RefreshTabla2.addActionListener(this);
        this.frame_Trabajador.Item_NuevoTrabajador.addActionListener(this);
        this.frame_Trabajador.Item_TrabajadoresExcel.addActionListener(this);
        this.frame_Trabajador.Item_TrabajadoresExcel_NO.addActionListener(this);
        this.frame_Trabajador.ItemAgregar.addActionListener(this);
        this.frame_Trabajador.ItemModificar.addActionListener(this);
        this.frame_Trabajador.ItemEliminar.addActionListener(this);
        this.frame_Trabajador.Item_Lista_Nuevos_Tbr.addActionListener(this);
        this.frame_Trabajador.Item_Lista_Bajas_Tbr.addActionListener(this);
        this.frame_Trabajador.ItemEliminar_Baja.addActionListener(this);
        this.frame_Trabajador.ItemRestaurar.addActionListener(this);
        this.frame_Trabajador.ItemModificar_Baja.addActionListener(this);
        this.frame_Trabajador.txt_buscar_Tbr.addKeyListener(this);
        this.frame_Trabajador.txt_buscar_bajas.addKeyListener(this);
        this.frame_Trabajador.cb_Area.addItemListener(this);
        this.frame_Trabajador.ItemModificarS.addActionListener(this);
        this.frame_Trabajador.ItemEliminarS.addActionListener(this);
        this.frame_Trabajador.btn_guardar_sup.addActionListener(this);
        this.frame_Trabajador.btn_limpiar.addActionListener(this);
    }

    //Funcion de inicio
    public void iniciar() throws ParseException, SQLException {
        DesingTabla.disignTrabajador(frame_Trabajador);
        DesingTabla.disignBajas(frame_Trabajador);
        DesingTabla.disignSupervisorEdit(frame_Trabajador);
        CbBoxFuctions.Llenar("area", "Nombre_Area", frame_Trabajador.cb_Area);
        setPlaceholderText();
        setWindowProperties();
        frame_Trabajador.txt_total.setText(String.valueOf(frame_Trabajador.jTable_Trabajadores.getRowCount()));
    }

    private void setPlaceholderText() {
        TextPrompt placeholder1 = new TextPrompt("Folio/Nombre", frame_Trabajador.txt_buscar_Tbr);
    }

    private void setWindowProperties() {
        frame_Trabajador.setResizable(false);
        frame_Trabajador.setTitle("Trabajadores en Nomina");
        frame_Trabajador.setSize(925, 630);
        frame_Trabajador.txt_total.setText(String.valueOf(frame_Trabajador.jTable_Trabajadores.getRowCount()));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Botones "Agregar Trabajador"
        if (e.getSource() == frame_Trabajador.btn_AgregarTrabajador || e.getSource() == frame_Trabajador.ItemAgregar
                || e.getSource() == frame_Trabajador.Item_NuevoTrabajador) {

            try {
                IFrmEditarTrabajador frmT = new IFrmEditarTrabajador();
                //Llamada al Controlador de trabajador
                String txtBoton = "Guardar";
                CtrlEditarTrabajador ctrl = new CtrlEditarTrabajador(
                        modelo_Trabajador, consultas_Trabajador, frmT, txtBoton, null);
                ctrl.iniciar();

                ViewTools.Centrar(frmA, frmT);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

//      Refrescar la lista de trabajadores
        if (e.getSource() == frame_Trabajador.btn_RefreshTabla) {
            try {
                actualizar();
            } catch (ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

//        Cargar Trabajadores desde archivo Excel
        if (e.getSource() == frame_Trabajador.Item_TrabajadoresExcel) {
            jf.setFileFilter(filter);
            int select = jf.showOpenDialog(frame_Trabajador);

            if (select == JFileChooser.APPROVE_OPTION) {
                int option = JOptionPane.showConfirmDialog(null,
                        "Recuerde guardar y cerrar el Excel de consulta... \n"
                        + "¿Desea actualizar los trabajadores ya existes en la base de datos? \n"
                        + "(Esto modificara los trabajadores con la información de archivo Excel seleccionado)",
                        "Actualizar", JOptionPane.OK_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE);

                archivo = jf.getSelectedFile();
                String ruta = archivo.getAbsolutePath();
                try {
                    frame_Trabajador.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if (consultas_Trabajador.cargarExcel(ruta, option)) {
                        frame_Trabajador.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                        int registros = consultas_Trabajador.registros;
                        JOptionPane.showMessageDialog(null,
                                "Carga de exitosa, " + registros + " registros nuevos.");
                        actualizar();
                    } else {
                        frame_Trabajador.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }

                } catch (IOException | SQLException | ParseException | InvalidFormatException ex) {
                    System.err.println(ex);
                }
            }
        }
        
        if (e.getSource() == frame_Trabajador.Item_TrabajadoresExcel_NO) {
            jf.setFileFilter(filter);
            int select = jf.showOpenDialog(frame_Trabajador);

            if (select == JFileChooser.APPROVE_OPTION) {
                int option = JOptionPane.showConfirmDialog(null,
                        "Recuerde guardar y cerrar el Excel de consulta... \n"
                        + "¿Desea actualizar los trabajadores ya existes en la base de datos? \n"
                        + "(Esto modificara los trabajadores con la información de archivo Excel seleccionado)",
                        "Actualizar", JOptionPane.OK_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE);

                archivo = jf.getSelectedFile();
                String ruta = archivo.getAbsolutePath();
                try {
                    frame_Trabajador.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if (consultas_Trabajador.cargarExcelNO(ruta, option)) {
                        frame_Trabajador.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                        int registros = consultas_Trabajador.registros;
                        JOptionPane.showMessageDialog(null,
                                "Carga de exitosa, " + registros + " registros nuevos.");
                        actualizar();
                    } else {
                        frame_Trabajador.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }
                } catch (IOException | SQLException | ParseException | InvalidFormatException ex) {
                    System.err.println(ex);
                }
            }
        }

        //Abre la ventana para modificar el trabajador seleccionado
        if (e.getSource() == frame_Trabajador.ItemModificar) {
            try {
                String folio = frame_Trabajador.jTable_Trabajadores.getValueAt(
                        frame_Trabajador.jTable_Trabajadores.getSelectedRow(), 0).toString();

                IFrmEditarTrabajador frmT = new IFrmEditarTrabajador();
                //Llamada al Controlador de trabajador
                String txtBoton = "Actualizar";
                CtrlEditarTrabajador ctrl = new CtrlEditarTrabajador(
                        modelo_Trabajador, consultas_Trabajador, frmT, txtBoton, folio);
                ctrl.iniciar();
                ViewTools.Centrar(frmA, frmT);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        //Elimina un trabajador seleccionado en la tabla
        if (e.getSource() == frame_Trabajador.ItemEliminar) {
            String folio = frame_Trabajador.jTable_Trabajadores.getValueAt(
                    frame_Trabajador.jTable_Trabajadores.getSelectedRow(), 0).toString();

            modelo_Trabajador.setFolio_Trabajador(folio);

            int i = JOptionPane.showConfirmDialog(null, "¿Seguro de dar de baja este Trabajador?");

            if (i == 0) {
                if (consultas_Trabajador.eliminar(modelo_Trabajador)) {
                    JOptionPane.showMessageDialog(null, "Baja de trabajador realizada");
                    try {
                        actualizar();
                        actualizar_bajas();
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
        if (e.getSource() == frame_Trabajador.ItemRestaurar) {
            String folio = frame_Trabajador.jTable_Bajas.getValueAt(
                    frame_Trabajador.jTable_Bajas.getSelectedRow(), 0).toString();

            modelo_Bajas.setFolio_Trabajador(folio);

            int i = JOptionPane.showConfirmDialog(null, "¿Seguro de restaurar este Trabajador");

            if (i == 0) {
                try {
                    if (consultas_Bajas.buscar(modelo_Bajas)) {
                        modelo_Trabajador.setFolio_Trabajador(modelo_Bajas.getFolio_Trabajador());
                        modelo_Trabajador.setNombre_Trabajador(modelo_Bajas.getNombre_Trabajador());
                        modelo_Trabajador.setCURP_Trabajador(modelo_Bajas.getCURP_Trabajador());
                        modelo_Trabajador.setRFC_Trabajador(modelo_Bajas.getRFC_Trabajador());
                        modelo_Trabajador.setIMSS_Trabajador(modelo_Bajas.getIMSS_Trabajador());
                        modelo_Trabajador.setFecha_Antiguedad(modelo_Bajas.getFecha_Antiguedad());
                        modelo_Trabajador.setÁrea_Trabajador(modelo_Bajas.getÁrea_Trabajador());
                        modelo_Trabajador.setPuesto_Trabajador(modelo_Bajas.getPuesto_Trabajador());
                        modelo_Trabajador.setTurno_Trabajador(modelo_Bajas.getTurno_Trabajador());
                        modelo_Trabajador.setSalarioDiario_Trabajador(modelo_Bajas.getSalarioDiario_Trabajador());
                        modelo_Trabajador.setFecha_Cumpleaños(modelo_Bajas.getFecha_Cumpleaños());
                        modelo_Trabajador.setEmail_Trabajador(modelo_Bajas.getEmail_Trabajador());
                        modelo_Trabajador.setTel_Trabajador(modelo_Bajas.getTeléfono_Trabajador());
                        modelo_Trabajador.setComentario(modelo_Bajas.getComentario());

                        if (consultas_Trabajador.registrar(modelo_Trabajador) && consultas_Bajas.eliminar(modelo_Bajas)) {
                            JOptionPane.showMessageDialog(null, "Trabajador: "
                                    + modelo_Bajas.getFolio_Trabajador() + " restaurado");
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
        if (e.getSource() == frame_Trabajador.ItemEliminar_Baja) {
            String folio = frame_Trabajador.jTable_Bajas.getValueAt(
                    frame_Trabajador.jTable_Bajas.getSelectedRow(), 0).toString();

            modelo_Bajas.setFolio_Trabajador(folio);

            int i = JOptionPane.showConfirmDialog(null,
                    "¿Seguro de Eliminar este Trabajador permanentemente?");

            if (i == 0) {
                if (consultas_Bajas.eliminar(modelo_Bajas)) {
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
        if (e.getSource() == frame_Trabajador.ItemModificar_Baja) {
            try {
                String folio = frame_Trabajador.jTable_Bajas.getValueAt(
                        frame_Trabajador.jTable_Bajas.getSelectedRow(), 0).toString();
                modelo_Bajas.setFolio_Trabajador(folio);
                IFrmEditarBaja frmT = new IFrmEditarBaja();
                //Llamada al Controlador de trabajador
                CtrlEditarBaja ctrl = new CtrlEditarBaja(modelo_Bajas, consultas_Bajas, frmT, folio);
                ctrl.iniciar();

                ViewTools.Centrar(frmA, frmT);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (e.getSource() == frame_Trabajador.Item_Lista_Nuevos_Tbr) {
            String title = "Listar Nuevos Trabajadores";
            String desc = "Selecciona la Fecha de Ingreso de los nuevos trabajadores";
            IFrmVentanaFecha frmT = new IFrmVentanaFecha();
            CtrlListaTrabajadores ctrl = new CtrlListaTrabajadores(modelo_Trabajador, frmT, title, desc);
            ctrl.iniciar();

            ViewTools.Centrar(frmA, frmT);
        }

        if (e.getSource() == frame_Trabajador.Item_Lista_Bajas_Tbr) {
            String title = "Listar Bajas de Trabajadores";
            String desc = "Selecciona la Fecha de Baja de los trabajadores";
            IFrmVentanaFecha frmT = new IFrmVentanaFecha();
            CtrlListaTrabajadores ctrl = new CtrlListaTrabajadores(modelo_Trabajador, frmT, title, desc);
            ctrl.iniciar();

            ViewTools.Centrar(frmA, frmT);
        }

        if (e.getSource() == frame_Trabajador.btn_RefreshTabla2) {
            try {
                actualizar_bajas();
            } catch (ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (e.getSource() == frame_Trabajador.ItemModificarS) {
            limpiarRBSupervisor();
            try {
                String folio = frame_Trabajador.jTable_Supervisores.getValueAt(
                        frame_Trabajador.jTable_Supervisores.getSelectedRow(), 0).toString();
                modelo_Supervisor.setNombre_supervisor(folio);
                List<Supervisor> supervisoresEncontrados = consultas_Supervisor.buscar(modelo_Supervisor);

                for (Supervisor supervisor : supervisoresEncontrados) {
                    int index = supervisor.getArea_idarea();
                    switch (supervisor.getNombre_turno()) {
                        case "A":
                            frame_Trabajador.btn_A.setSelected(true);
                            frame_Trabajador.txt_NombreSupervisor.setText(modelo_Supervisor.getNombre_supervisor());
                            frame_Trabajador.cb_Area.setSelectedIndex(index - 1);
                            break;
                        case "B":
                            frame_Trabajador.btn_B.setSelected(true);
                            frame_Trabajador.txt_NombreSupervisor.setText(modelo_Supervisor.getNombre_supervisor());
                            frame_Trabajador.cb_Area.setSelectedIndex(index - 1);
                            break;
                        case "C":
                            frame_Trabajador.btn_C.setSelected(true);
                            frame_Trabajador.txt_NombreSupervisor.setText(modelo_Supervisor.getNombre_supervisor());
                            frame_Trabajador.cb_Area.setSelectedIndex(index - 1);
                            break;
                        case "D":
                            frame_Trabajador.btn_D.setSelected(true);
                            frame_Trabajador.txt_NombreSupervisor.setText(modelo_Supervisor.getNombre_supervisor());
                            frame_Trabajador.cb_Area.setSelectedIndex(index - 1);
                            break;
                        case "LV":
                            frame_Trabajador.btn_LV.setSelected(true);
                            frame_Trabajador.txt_NombreSupervisor.setText(modelo_Supervisor.getNombre_supervisor());
                            frame_Trabajador.cb_Area.setSelectedIndex(index - 1);
                            break;
                        case "LS":
                            frame_Trabajador.btn_LS.setSelected(true);
                            frame_Trabajador.txt_NombreSupervisor.setText(modelo_Supervisor.getNombre_supervisor());
                            frame_Trabajador.cb_Area.setSelectedIndex(index - 1);
                            break;
                    }
                }
                frame_Trabajador.btn_guardar_sup.setText("Actualizar");

            } catch (SQLException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (e.getSource() == frame_Trabajador.btn_limpiar) {
            limpiarSupervisor();
        }

        if (e.getSource() == frame_Trabajador.btn_guardar_sup) {
            if (frame_Trabajador.btn_guardar_sup.getText().equals("Guardar")) {
                modelo_Supervisor.setNombre_supervisor(frame_Trabajador.txt_NombreSupervisor.getText());
                modelo_Supervisor.setArea_idarea(frame_Trabajador.cb_Area.getSelectedIndex() + 1);
                obtenerTurnosSeleccionados();
                try {
                    consultas_Supervisor.insertar(modelo_Supervisor, obtenerTurnosSeleccionados());

                } catch (SQLException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }

        if (e.getSource() == frame_Trabajador.ItemEliminarS) {
            String folio = frame_Trabajador.jTable_Supervisores.getValueAt(
                    frame_Trabajador.jTable_Supervisores.getSelectedRow(), 0).toString();
            modelo_Supervisor.setNombre_supervisor(folio);
            if (consultas_Supervisor.eliminar(modelo_Supervisor)) {
                JOptionPane.showMessageDialog(frame_Trabajador, "Supervisor Eliminado");
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == frame_Trabajador.txt_buscar_Tbr) {
            String texto = frame_Trabajador.txt_buscar_Tbr.getText();
            if (texto.equals("")) {
                try {
                    DesingTabla.disignTrabajador(frame_Trabajador);
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                try {
                    DesingTabla.disignTrabajadorB(frame_Trabajador, texto);
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }

        if (e.getSource() == frame_Trabajador.txt_buscar_bajas) {
            String texto = frame_Trabajador.txt_buscar_bajas.getText();
            if (texto.equals("")) {
                try {
                    DesingTabla.disignBajas(frame_Trabajador);
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                try {
                    DesingTabla.disignBajasB(frame_Trabajador, texto);
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            if (frame_Trabajador.cb_Area.getSelectedIndex() >= 0) {
                try {
                    DesingTabla.disignPuestoSupervisorEdit(frame_Trabajador);
                } catch (ParseException | SQLException ex) {
                    Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    // Método que devuelve una lista con los turnos seleccionados
    public List<Turno> obtenerTurnosSeleccionados() {
        List<Turno> turnos = new ArrayList<>();
        if (frame_Trabajador.btn_A.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(1);
            tbr.setNombre_Turno("A");
            turnos.add(tbr);
        }
        if (frame_Trabajador.btn_B.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(2);
            tbr.setNombre_Turno("B");
            turnos.add(tbr);
        }
        if (frame_Trabajador.btn_C.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(3);
            tbr.setNombre_Turno("C");
            turnos.add(tbr);
        }
        if (frame_Trabajador.btn_D.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(4);
            tbr.setNombre_Turno("D");
            turnos.add(tbr);
        }
        if (frame_Trabajador.btn_LV.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(5);
            tbr.setNombre_Turno("LV");
            turnos.add(tbr);
        }
        if (frame_Trabajador.btn_LS.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(6);
            tbr.setNombre_Turno("LS");
            turnos.add(tbr);
        }
        return turnos;
    }

    public void limpiar() {
        frame_Trabajador.txt_buscar_Tbr.setText(null);
    }

    public void limpiarSupervisor() {
        frame_Trabajador.txt_NombreSupervisor.setText(null);
        frame_Trabajador.cb_Area.setSelectedIndex(0);
        frame_Trabajador.btn_guardar_sup.setText("Guardar");
        limpiarRBSupervisor();
    }

    public void limpiarRBSupervisor() {
        frame_Trabajador.btn_A.setSelected(false);
        frame_Trabajador.btn_B.setSelected(false);
        frame_Trabajador.btn_C.setSelected(false);
        frame_Trabajador.btn_D.setSelected(false);
        frame_Trabajador.btn_LV.setSelected(false);
        frame_Trabajador.btn_LS.setSelected(false);
    }

    public void actualizar() throws ParseException {
        DesingTabla.disignTrabajador(frame_Trabajador);
        frame_Trabajador.txt_total.setText(String.valueOf(frame_Trabajador.jTable_Trabajadores.getRowCount()));
        limpiar();
    }

    public void actualizar_bajas() throws ParseException {
        DesingTabla.disignBajas(frame_Trabajador);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }
}
