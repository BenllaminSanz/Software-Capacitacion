//Controlador de la vista Trabajador
//Recibe la estructura grafica de la vista Trabajador
/*Esta pantalla da una muestra genreal de los trabajares y sus datos,
permite acceder a los mismos y modificarlos, asi como hacer consultas la base
de datos de los trabajadores, asi como facilitar herramientas para adminitar de
manera eficiente estos datos*/
package Controller;

import ContextController.ContextoEditarBaja;
import ContextController.ContextoEditarTrabajador;
import ContextController.ContextoTrabajador;
import Funtions.QueryFuctions;
import Funtions.ViewTools;
import Funtions.TextPrompt;
import Model.Bajas;
import Querys.ConsultasBaja;
import Querys.ConsultasSupervisor;
import Model.Supervisor;
import Model.Trabajador;
import Model.Turno;
import Querys.ConsultasTrabajador;
import View.FrmAdministrador;
import Subviews.IFrmVentanaFecha;
import Tables.DesignTabla;
import View.IFrmTrabajador;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class CtrlTrabajador implements ActionListener, KeyListener, MouseListener {

    private final Trabajador modTrabajador;
    private final ConsultasTrabajador conTrabajador;
    private final Bajas modBajas;
    private final ConsultasBaja conBajas;
    private final Supervisor modSupervisor;
    private final ConsultasSupervisor conSupervisor;
    private final IFrmTrabajador frmTrabajador;
    private final FrmAdministrador frmAdministrador;

    //Variables para escoger un archivi Excel para cargar trabajadores
    private final JFileChooser fileChooser = new JFileChooser();
    private File archivo;
    private final FileNameExtensionFilter filtro = new FileNameExtensionFilter(
            "Archivo Excel", "xlsx", "xls");

    //Relacionamos el controlador con la vista
    public CtrlTrabajador(ContextoTrabajador contexto) {
        this.modTrabajador = contexto.modeloTrabajador;
        this.conTrabajador = contexto.consultasTrabajador;
        this.modBajas = contexto.modeloBaja;
        this.conBajas = contexto.consultasBaja;
        this.modSupervisor = contexto.modeloSupervisor;
        this.conSupervisor = contexto.consultasSupervisor;
        this.frmTrabajador = contexto.ventanaTrabajador;
        this.frmAdministrador = contexto.ventanaAdministrador;
        this.frmTrabajador.btn_AgregarTrabajador.addActionListener(this);
        this.frmTrabajador.btn_RefreshTabla.addActionListener(this);
        this.frmTrabajador.btn_RefreshTabla2.addActionListener(this);
        this.frmTrabajador.Item_NuevoTrabajador.addActionListener(this);
        this.frmTrabajador.Item_TrabajadoresExcel.addActionListener(this);
        this.frmTrabajador.Item_TrabajadoresExcel_NO.addActionListener(this);
        this.frmTrabajador.ItemAgregar.addActionListener(this);
        this.frmTrabajador.ItemModificar.addActionListener(this);
        this.frmTrabajador.ItemEliminar.addActionListener(this);
        this.frmTrabajador.Item_Lista_Nuevos_Tbr.addActionListener(this);
        this.frmTrabajador.Item_Lista_Bajas_Tbr.addActionListener(this);
        this.frmTrabajador.ItemEliminar_Baja.addActionListener(this);
        this.frmTrabajador.ItemRestaurar.addActionListener(this);
        this.frmTrabajador.ItemModificar_Baja.addActionListener(this);
        this.frmTrabajador.txt_buscar_Tbr.addKeyListener(this);
        this.frmTrabajador.txt_buscar_bajas.addKeyListener(this);
        this.frmTrabajador.ItemAgregarS.addActionListener(this);
        this.frmTrabajador.ItemModificarS.addActionListener(this);
        this.frmTrabajador.ItemEliminarS.addActionListener(this);
        this.frmTrabajador.btn_guardar_sup.addActionListener(this);
        this.frmTrabajador.btn_limpiar.addActionListener(this);
        this.frmTrabajador.MenuEstado.addMouseListener(this);
        this.frmTrabajador.CheckActivo.addActionListener(this);
        this.frmTrabajador.CheckBajaTentativa.addActionListener(this);
        this.frmTrabajador.CheckIncapacidad.addActionListener(this);
        this.frmTrabajador.CheckMaternidad.addActionListener(this);
        this.frmTrabajador.CheckLactancia.addActionListener(this);
        this.frmTrabajador.CheckPromoción.addActionListener(this);
        this.frmTrabajador.CheckNoListado.addActionListener(this);
        this.frmTrabajador.btn1.addActionListener(this);
        this.frmTrabajador.btn2.addActionListener(this);
        this.frmTrabajador.btn_incapacidad3.addActionListener(this);
        this.frmTrabajador.btn_incapacidad4.addActionListener(this);
        this.frmTrabajador.btn_incapacidad5.addActionListener(this);
        this.frmTrabajador.btn_incapacidad6.addActionListener(this);
    }

    //Funcion de inicio
    public void iniciar() throws ParseException {
        //Llamado a los metodos de diseño de los paneles
        DesignTabla.designTrabajador(frmTrabajador);
        DesignTabla.designBajas(frmTrabajador);
        DesingSupervisor();
        setPlaceholderText();

        //Caracterisitcas de la Ventana y componentes
        setWindowProperties();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Accion para los botones que abren la ventana Areas y Puestos
        List<Object> validSourcesAgregarTrabajador = Arrays.asList(frmTrabajador.btn_AgregarTrabajador, frmTrabajador.ItemAgregar, frmTrabajador.Item_NuevoTrabajador);
        if (validSourcesAgregarTrabajador.contains(e.getSource())) {
            try {
                String txtBoton = "Guardar";
                ContextoEditarTrabajador contexto = new ContextoEditarTrabajador(txtBoton, null);
                CtrlEditarTrabajador ctrl = new CtrlEditarTrabajador(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmAdministrador, contexto.ventanaEditarTrabajador);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE,
                        "Error al llamar el metodo EditarTrabajador: ", ex);
            }
        }

        //Accion para Cargar Trabajadores desde archivo Excel
        List<Object> validSourcesAgregarTrabajadorExcel = Arrays.asList(frmTrabajador.Item_TrabajadoresExcel, frmTrabajador.Item_TrabajadoresExcel_NO);
        if (validSourcesAgregarTrabajadorExcel.contains(e.getSource())) {
            fileChooser.setFileFilter(filtro);
            fileChooser.showOpenDialog(frmTrabajador);
            if (fileChooser.showOpenDialog(frmTrabajador) == JFileChooser.APPROVE_OPTION) {
                int option = JOptionPane.showConfirmDialog(frmTrabajador,
                        "Recuerde guardar y cerrar el Excel de consulta\n"
                        + "¿Desea actualizar los trabajadores ya existentes en la base de datos?\n"
                        + "Esto modificara los trabajadores con la información de archivo Excel seleccionado.",
                        "Actualizar", JOptionPane.OK_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE);

                archivo = fileChooser.getSelectedFile();
                String ruta = archivo.getAbsolutePath();

                frmTrabajador.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                if (conTrabajador.cargarExcel(ruta, option)) {
                    frmTrabajador.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    int registros = conTrabajador.registros;
                    JOptionPane.showMessageDialog(null,
                            "Carga de exitosa, " + registros + " trabajadores nuevos.");
                    actualizarVistaTrabajador();
                    DesignTabla.designTrabajador(frmTrabajador);
                }
            }
        }

        //Abre la ventana para modificar el trabajador seleccionado
        if (e.getSource() == frmTrabajador.ItemModificar) {
            try {
                String folio = frmTrabajador.jTable_Trabajadores.getValueAt(
                        frmTrabajador.jTable_Trabajadores.getSelectedRow(), 0).toString();
                String txtBoton = "Actualizar";
                ContextoEditarTrabajador contexto = new ContextoEditarTrabajador(txtBoton, folio);
                CtrlEditarTrabajador ctrl = new CtrlEditarTrabajador(contexto);
                ctrl.iniciar();
                ViewTools.Centrar(frmAdministrador, contexto.ventanaEditarTrabajador);
            } catch (SQLException | ParseException ex) {
                Logger.getLogger(CtrlTrabajador.class.getName()).log(Level.SEVERE,
                        "Error al llamar el metodo EditarTrabajador: ", ex);
            }
        }

        //Elimina un trabajador seleccionado en la tabla Trabajador
        if (e.getSource() == frmTrabajador.ItemEliminar) {
            String folio = frmTrabajador.jTable_Trabajadores.getValueAt(
                    frmTrabajador.jTable_Trabajadores.getSelectedRow(), 0).toString();
            modTrabajador.setFolio_Trabajador(folio);

            int option = JOptionPane.showConfirmDialog(null, "¿Seguro de dar de baja este Trabajador?");
            if (option == JOptionPane.OK_OPTION) {
                if (conTrabajador.eliminar(modTrabajador)) {
                    JOptionPane.showMessageDialog(null, "Baja de trabajador realizada");
                    actualizarVistaTrabajador();
                    DesignTabla.designBajas(frmTrabajador);
                }
            }
        }

        //Restaura un trabajador seleccionado en la tabla Bajas
        if (e.getSource() == frmTrabajador.ItemRestaurar) {
            String folio = frmTrabajador.jTable_Bajas.getValueAt(
                    frmTrabajador.jTable_Bajas.getSelectedRow(), 0).toString();
            modBajas.setFolio_Trabajador(folio);
            if (JOptionPane.showConfirmDialog(null, "¿Seguro de restaurar este Trabajador") == JOptionPane.OK_OPTION) {
                if (conBajas.buscar(modBajas)) {
                    modTrabajador.setFolio_Trabajador(modBajas.getFolio_Trabajador());
                    modTrabajador.setNombre_Trabajador(modBajas.getNombre_Trabajador());
                    modTrabajador.setCURP_Trabajador(modBajas.getCURP_Trabajador());
                    modTrabajador.setRFC_Trabajador(modBajas.getRFC_Trabajador());
                    modTrabajador.setIMSS_Trabajador(modBajas.getIMSS_Trabajador());
                    modTrabajador.setFecha_Antiguedad(modBajas.getFecha_Antiguedad());
                    modTrabajador.setÁrea_Trabajador(modBajas.getÁrea_Trabajador());
                    modTrabajador.setPuesto_Trabajador(modBajas.getPuesto_Trabajador());
                    modTrabajador.setTurno_Trabajador(modBajas.getTurno_Trabajador());
                    modTrabajador.setSalarioDiario_Trabajador(modBajas.getSalarioDiario_Trabajador());
                    modTrabajador.setFecha_Cumpleaños(modBajas.getFecha_Cumpleaños());
                    modTrabajador.setEmail_Trabajador(modBajas.getEmail_Trabajador());
                    modTrabajador.setTel_Trabajador(modBajas.getTeléfono_Trabajador());
                    modTrabajador.setComentario(modBajas.getComentario());

                    if (conTrabajador.registrar(modTrabajador) && conBajas.eliminar(modBajas)) {
                        JOptionPane.showMessageDialog(null, "Trabajador: "
                                + modBajas.getFolio_Trabajador() + " restaurado");
                        actualizarVistaTrabajador();
                        DesignTabla.designTrabajador(frmTrabajador);
                        DesignTabla.designBajas(frmTrabajador);
                    }
                }
            }
        }

        //Elimina un trabajador seleccionado en la tabla baja permanentemente
        if (e.getSource() == frmTrabajador.ItemEliminar_Baja) {
            String folio = frmTrabajador.jTable_Bajas.getValueAt(
                    frmTrabajador.jTable_Bajas.getSelectedRow(), 0).toString();
            modBajas.setFolio_Trabajador(folio);

            int option = JOptionPane.showConfirmDialog(null,
                    "¿Seguro de eliminar este trabajador permanentemente?");
            if (option == JOptionPane.OK_OPTION) {
                if (conBajas.eliminar(modBajas)) {
                    JOptionPane.showMessageDialog(null, "Trabajador eliminado permanentemente");
                    actualizarVistaTrabajador();
                    DesignTabla.designBajas(frmTrabajador);
                }
            }
        }

        //Modifica una baja seleccionado en la tabla Baja
        if (e.getSource() == frmTrabajador.ItemModificar_Baja) {
            String folio = frmTrabajador.jTable_Bajas.getValueAt(
                    frmTrabajador.jTable_Bajas.getSelectedRow(), 0).toString();
            ContextoEditarBaja contexto = new ContextoEditarBaja(folio);
            CtrlEditarBaja ctrl = new CtrlEditarBaja(contexto);
            ctrl.iniciar();
            ViewTools.Centrar(frmAdministrador, contexto.ventanaEditarBaja);
        }

        //Accion para abrir la ventana que genera la lista de trabajadores nuevos
        if (e.getSource() == frmTrabajador.Item_Lista_Nuevos_Tbr) {
            String title = "Listar Nuevos Trabajadores";
            String desc = "Selecciona la Fecha de Ingreso de los nuevos trabajadores";
            IFrmVentanaFecha frmT = new IFrmVentanaFecha();
            CtrlListaTrabajadores ctrl = new CtrlListaTrabajadores(modTrabajador, frmT, title, desc);
            ctrl.iniciar();
            ViewTools.Centrar(frmAdministrador, frmT);
        }

        //Accion para abrir la ventana que genera la lista de bajas
        if (e.getSource() == frmTrabajador.Item_Lista_Bajas_Tbr) {
            String title = "Listar Bajas de Trabajadores";
            String desc = "Selecciona la Fecha de Baja de los trabajadores";
            IFrmVentanaFecha frmT = new IFrmVentanaFecha();
            CtrlListaTrabajadores ctrl = new CtrlListaTrabajadores(modTrabajador, frmT, title, desc);
            ctrl.iniciar();
            ViewTools.Centrar(frmAdministrador, frmT);
        }

        //Boton que llama al metodo actualizar tabla trabajador
        if (e.getSource() == frmTrabajador.btn_RefreshTabla) {
            frmTrabajador.txt_buscar_Tbr.setText(null);
            DesignTabla.designTrabajador(frmTrabajador);
        }

        //Boton que llama al metodo actualizar tabla bajas
        if (e.getSource() == frmTrabajador.btn_RefreshTabla2) {
            DesignTabla.designBajas(frmTrabajador);
        }

        //
        if (e.getSource() == frmTrabajador.ItemModificarS) {
            limpiarRBSupervisor();
            String nombreS = frmTrabajador.jTable_Supervisores.getValueAt(
                    frmTrabajador.jTable_Supervisores.getSelectedRow(), 0).toString();
            modSupervisor.setNombre_supervisor(nombreS);
            List<Supervisor> supervisoresEncontrados = conSupervisor.buscar(modSupervisor);
            for (Supervisor supervisor : supervisoresEncontrados) {
                frmTrabajador.txt_NombreSupervisor.setText(supervisor.getNombre_supervisor());
                frmTrabajador.txt_Propuesto.setText(String.valueOf(supervisor.getPropuesto_trabajadores()));
                int index = supervisor.getArea_idarea();
                frmTrabajador.cb_Area.setSelectedIndex(index - 1);
                switch (supervisor.getNombre_turno()) {
                    case "A":
                        frmTrabajador.btn_A.setSelected(true);
                        break;
                    case "B":
                        frmTrabajador.btn_B.setSelected(true);
                        break;
                    case "C":
                        frmTrabajador.btn_C.setSelected(true);
                        break;
                    case "D":
                        frmTrabajador.btn_D.setSelected(true);
                        break;
                    case "LV":
                        frmTrabajador.btn_LV.setSelected(true);
                        break;
                    case "LS":
                        frmTrabajador.btn_LS.setSelected(true);
                        break;
                }
            }
            frmTrabajador.btn_guardar_sup.setText("Actualizar");
        }

        if (e.getSource() == frmTrabajador.btn_guardar_sup) {
            if (frmTrabajador.btn_guardar_sup.getText().equals("Guardar")) {
                modSupervisor.setNombre_supervisor(frmTrabajador.txt_NombreSupervisor.getText());
                String idArea = QueryFuctions.CapturaCondicional("area", "idArea", "nombre_Area",
                        frmTrabajador.cb_Area.getSelectedItem().toString());
                modSupervisor.setArea_idarea(Integer.parseInt(idArea));
                obtenerTurnosSeleccionados();
                if (conSupervisor.insertar(modSupervisor, obtenerTurnosSeleccionados())) {
                    JOptionPane.showMessageDialog(null, "Registro de Supervisor Existoso");
                    limpiarSupervisor();
                }
            } else if (frmTrabajador.btn_guardar_sup.getText().equals("Actualizar")) {
                modSupervisor.setNombre_supervisor(frmTrabajador.txt_NombreSupervisor.getText());
                String idArea = QueryFuctions.CapturaCondicional("area", "idArea", "nombre_Area",
                        frmTrabajador.cb_Area.getSelectedItem().toString());
                modSupervisor.setArea_idarea(Integer.parseInt(idArea));
                modSupervisor.setPropuesto_trabajadores(Integer.parseInt(frmTrabajador.txt_Propuesto.getText()));
                obtenerTurnosSeleccionados();
                if (conSupervisor.modificar(modSupervisor, obtenerTurnosSeleccionados())) {
                    JOptionPane.showMessageDialog(null, "Registro de Supervisor Existoso");
                    limpiarSupervisor();
                }
            }
        }

        if (e.getSource() == frmTrabajador.ItemEliminarS) {
            String folio = frmTrabajador.jTable_Supervisores.getValueAt(
                    frmTrabajador.jTable_Supervisores.getSelectedRow(), 0).toString();
            modSupervisor.setNombre_supervisor(folio);
            int option = JOptionPane.showConfirmDialog(null, "¿Seguro de dar de baja este Supervisor?");
            if (option == JOptionPane.OK_OPTION) {
                if (conSupervisor.eliminar(modSupervisor)) {
                    JOptionPane.showMessageDialog(frmTrabajador, "Supervisor Eliminado");
                }
            }
        }

        List<Object> validSourcesAgregarSupervisor = Arrays.asList(frmTrabajador.btn_limpiar, frmTrabajador.ItemAgregarS);
        if (validSourcesAgregarSupervisor.contains(e.getSource())) {
            limpiarSupervisor();
        }

        List<Object> validSourcesStatus = Arrays.asList(frmTrabajador.CheckActivo, frmTrabajador.CheckIncapacidad, frmTrabajador.CheckBajaTentativa,
                frmTrabajador.CheckMaternidad, frmTrabajador.CheckLactancia, frmTrabajador.CheckPromoción, frmTrabajador.CheckNoListado);
        if (validSourcesStatus.contains(e.getSource())) {
            String folio = frmTrabajador.jTable_Trabajadores.getValueAt(
                    frmTrabajador.jTable_Trabajadores.getSelectedRow(), 0).toString();
            String status = frmTrabajador.grupoStatus.getSelection().getActionCommand();
            modTrabajador.setFolio_Trabajador(folio);
            System.out.println(status);
            conTrabajador.modificarStatus(modTrabajador, status);
            DesignTabla.designTrabajador(frmTrabajador);
            actualizarVistaTrabajador();
        }

        if (e.getSource() == frmTrabajador.btn1) {
            int cont = Integer.parseInt(QueryFuctions.CapturaCondicional(
                    "trabajador", "count(*)", "status_trabajador", "Incapacidad"));
            if (cont > 0) {
                DesignTabla.designTrabajadorBStatus(frmTrabajador, "Incapacidad");
            }
        }

        if (e.getSource() == frmTrabajador.btn2) {
            int cont = Integer.parseInt(QueryFuctions.CapturaCondicional(
                    "trabajador", "count(*)", "status_trabajador", "Baja Tentativa"));
            if (cont > 0) {
                DesignTabla.designTrabajadorBStatus(frmTrabajador, "Baja tentativa");
            }
        }

        if (e.getSource() == frmTrabajador.btn_incapacidad3) {
            int cont = Integer.parseInt(QueryFuctions.CapturaCondicional(
                    "trabajador", "count(*)", "status_trabajador", "Maternidad"));
            if (cont > 0) {
                DesignTabla.designTrabajadorBStatus(frmTrabajador, "Maternidad");
            }
        }

        if (e.getSource() == frmTrabajador.btn_incapacidad4) {
            int cont = Integer.parseInt(QueryFuctions.CapturaCondicional(
                    "trabajador", "count(*)", "status_trabajador", "Lactancia"));
            if (cont > 0) {
                DesignTabla.designTrabajadorBStatus(frmTrabajador, "Lactancia");
            }
        }
        if (e.getSource() == frmTrabajador.btn_incapacidad5) {
            int cont = Integer.parseInt(QueryFuctions.CapturaCondicional(
                    "trabajador", "count(*)", "status_trabajador", "Promoción"));
            if (cont > 0) {
                DesignTabla.designTrabajadorBStatus(frmTrabajador, "Promoción");
            }
        }

        if (e.getSource() == frmTrabajador.btn_incapacidad6) {
            int cont = Integer.parseInt(QueryFuctions.CapturaCondicional(
                    "trabajador", "count(*)", "status_trabajador", "No listado"));
            if (cont > 0) {
                DesignTabla.designTrabajadorBStatus(frmTrabajador, "No listado");
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == frmTrabajador.txt_buscar_Tbr) {
            String texto = frmTrabajador.txt_buscar_Tbr.getText();
            if (texto.equals("")) {
                DesignTabla.designTrabajador(frmTrabajador);
            } else {
                DesignTabla.designTrabajadorB(frmTrabajador, texto);
            }
        }

        if (e.getSource() == frmTrabajador.txt_buscar_bajas) {
            String texto = frmTrabajador.txt_buscar_bajas.getText();
            if (texto.equals("")) {
                DesignTabla.designBajas(frmTrabajador);
            } else {
                DesignTabla.designBajasB(frmTrabajador, texto);
            }
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if (e.getSource() == frmTrabajador.MenuEstado) {
            String folio = frmTrabajador.jTable_Trabajadores.getValueAt(
                    frmTrabajador.jTable_Trabajadores.getSelectedRow(), 0).toString();
            String status = conTrabajador.consultarStatus(folio);
            switch (status) {
                case "Activo":
                    frmTrabajador.CheckActivo.setSelected(true);
                    break;
                case "Incapacidad":
                    frmTrabajador.CheckIncapacidad.setSelected(true);
                    break;
                case "Baja Tentativa":
                    frmTrabajador.CheckBajaTentativa.setSelected(true);
                    break;
                case "Maternidad":
                    frmTrabajador.CheckMaternidad.setSelected(true);
                    break;
                case "Lactancia":
                    frmTrabajador.CheckLactancia.setSelected(true);
                    break;
                case "Promoción":
                    frmTrabajador.CheckPromoción.setSelected(true);
                    break;
                case "No Listado":
                    frmTrabajador.CheckPromoción.setSelected(true);
                    break;
                default:
                    break;
            }
        }
    }

    // Método que devuelve una lista con los turnos seleccionados
    public List<Turno> obtenerTurnosSeleccionados() {
        List<Turno> turnos = new ArrayList<>();
        if (frmTrabajador.btn_A.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(1);
            tbr.setNombre_Turno("A");
            turnos.add(tbr);
        }
        if (frmTrabajador.btn_B.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(2);
            tbr.setNombre_Turno("B");
            turnos.add(tbr);
        }
        if (frmTrabajador.btn_C.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(3);
            tbr.setNombre_Turno("C");
            turnos.add(tbr);
        }
        if (frmTrabajador.btn_D.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(4);
            tbr.setNombre_Turno("D");
            turnos.add(tbr);
        }
        if (frmTrabajador.btn_LV.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(5);
            tbr.setNombre_Turno("LV");
            turnos.add(tbr);
        }
        if (frmTrabajador.btn_LS.isSelected()) {
            Turno tbr = new Turno();
            tbr.setIdTurno(6);
            tbr.setNombre_Turno("LS");
            turnos.add(tbr);
        }
        return turnos;
    }

    public void limpiar() {
        frmTrabajador.txt_buscar_Tbr.setText(null);
    }

    public void limpiarSupervisor() {
        frmTrabajador.txt_NombreSupervisor.setText(null);
        frmTrabajador.cb_Area.setSelectedIndex(0);
        frmTrabajador.txt_Propuesto.setText(null);
        frmTrabajador.btn_guardar_sup.setText("Guardar");
        DesingSupervisor();
        limpiarRBSupervisor();
    }

    public void limpiarRBSupervisor() {
        frmTrabajador.btn_A.setSelected(false);
        frmTrabajador.btn_B.setSelected(false);
        frmTrabajador.btn_C.setSelected(false);
        frmTrabajador.btn_D.setSelected(false);
        frmTrabajador.btn_LV.setSelected(false);
        frmTrabajador.btn_LS.setSelected(false);
    }

    public void actualizarVistaTrabajador() {
        frmTrabajador.txt_total.setText(String.valueOf(conTrabajador.contar()));
        frmTrabajador.txt1.setText("En Incapacidad: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "Incapacidad"));
        frmTrabajador.txt2.setText("En Baja Tentativa: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "Baja Tentativa"));
        frmTrabajador.txt_baja1.setText("En Maternidad: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "Maternidad"));
        frmTrabajador.txt_baja2.setText("En Lactancia: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "Lactancia"));
        frmTrabajador.txt_baja3.setText("En Promoción: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "Promoción"));
        frmTrabajador.txt_baja4.setText("No Listado: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "No Listado"));
        limpiar();
    }

    public void DesingSupervisor() {
        DesignTabla.designSupervisorEdit(frmTrabajador);
        QueryFuctions.LlenarComboBox("area", "Nombre_Area", frmTrabajador.cb_Area);
    }

    private void setPlaceholderText() {
        TextPrompt placeholder1 = new TextPrompt("Folio/Nombre", frmTrabajador.txt_buscar_Tbr);
    }

    private void setWindowProperties() {
        frmTrabajador.setResizable(false);
        frmTrabajador.setTitle("Trabajadores y Supervisores en Nomina");
        frmTrabajador.setSize(930, 615);
        frmTrabajador.txt_total.setText(String.valueOf(conTrabajador.contar()));
        frmTrabajador.txt1.setText("En Incapacidad: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "Incapacidad"));
        frmTrabajador.txt2.setText("En Baja Tentativa: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "Baja Tentativa"));
        frmTrabajador.txt_baja1.setText("En Maternidad: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "Maternidad"));
        frmTrabajador.txt_baja2.setText("En Lactancia: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "Lactancia"));
        frmTrabajador.txt_baja3.setText("En Promoción: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "Promoción"));
        frmTrabajador.txt_baja4.setText("No Listado: "
                + QueryFuctions.CapturaCondicional("trabajador", "count(*)", "status_trabajador", "No Listado"));
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }
}
