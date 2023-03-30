package Controller;

import ContextController.ContextoLBU;
import Documents.Generator_PDF;
import Funtions.CargarDatosTask;
import Funtions.QueryFuctions;
import Querys.Conexion;
import Model.LBU;
import Tables.DesingTabla;
import View.IFrmLBU;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CtrlLBUGeneral implements ActionListener {

    private final LBU mod;
    private final IFrmLBU frm;
    public static PreparedStatement ps = null;
    public static ResultSet rs = null;

    //Relacionamos el controlador con la vista
    public CtrlLBUGeneral(ContextoLBU contexto) {
        this.mod = contexto.modL;
        this.frm = contexto.frmL;
        this.frm.btn_Consultar.addActionListener(this);
        this.frm.btn_RefreshTabla.addActionListener(this);
        this.frm.btn_Imprimir.addActionListener(this);
        this.frm.itemRptLBU_PDF.addActionListener(this);
        this.frm.itemRptSup_PDF.addActionListener(this);
    }

    //Funcion de inicio
    public void iniciar() {
        //Llamado a los metodos de diseño de los paneles
        DesingTablas();
        //Funciones de Arranque
        setWindowProperties();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btn_Imprimir) {
            String area = frm.cb_area.getSelectedItem().toString();
            String puesto = frm.cb_puesto.getSelectedItem().toString();
            String turno = frm.cb_turno.getSelectedItem().toString();
            frm.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

            try {
                if (area.equals("Todas las áreas...") && puesto.equals("Todos...") && turno.equals("Todos...")) {
                    if (Generator_PDF.LBUGeneral()) {
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }
                } else if (puesto.equals("Todos...") && turno.equals("Todos...")) {
                    mod.setNombre_Area(area);
                    if (Generator_PDF.LBUOperativoArea(mod)) {
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }
                } else if (turno.equals("Todos...")) {
                    mod.setNombre_Area(area);
                    mod.setNombre_Puesto(puesto);
                    if (Generator_PDF.LBUOperativoPuesto(mod)) {
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }
                } else if (puesto.equals("Todos...")) {
                    mod.setNombre_Area(area);
                    mod.setNombre_Turno(turno);
                    if (Generator_PDF.LBUOperativoTurno(mod)) {
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }
                } else {
                    mod.setNombre_Area(area);
                    mod.setNombre_Puesto(puesto);
                    mod.setNombre_Turno(turno);
                    if (Generator_PDF.LBUOperativoSelecto(mod)) {
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }
                }
            } catch (Exception ex) {
                Logger.getLogger(CtrlEditarTrabajador.class.getName()).log(Level.SEVERE,
                        "Error para las funciones Generator_PDF: ", ex);
            }
        }

        if (e.getSource() == frm.btn_Consultar) {
            String area = frm.cb_area.getSelectedItem().toString();
            String puesto = frm.cb_puesto.getSelectedItem().toString();
            String turno = frm.cb_turno.getSelectedItem().toString();

            try {
                if (puesto.equals("Todos...") && turno.equals("Todos...")) {
                    mod.setId_Area(Integer.parseInt(QueryFuctions.Capturar(
                            "area", "idArea", "Nombre_Area", area)));

                    DesingTabla.designLBUB(frm, mod, 1);
                } else if (puesto.equals("Todos...")) {
                    mod.setId_Area(Integer.parseInt(QueryFuctions.Capturar(
                            "area", "idArea", "Nombre_Area", area)));

                    mod.setId_Turno(Integer.parseInt(QueryFuctions.Capturar(
                            "turno", "idturno", "nombre_turno", turno)));
                    DesingTabla.designLBUB(frm, mod, 2);
                } else if (turno.equals("Todos...")) {
                    mod.setId_Area(Integer.parseInt(QueryFuctions.Capturar(
                            "area", "idArea", "Nombre_Area", area)));

                    mod.setId_Puesto(Integer.parseInt(QueryFuctions.Capturar(
                            "puesto", "idPuesto", "Nombre_Puesto", puesto)));

                    DesingTabla.designLBUB(frm, mod, 3);
                } else {
                    mod.setId_Area(Integer.parseInt(QueryFuctions.Capturar(
                            "area", "idArea", "Nombre_Area", area)));

                    mod.setId_Turno(Integer.parseInt(QueryFuctions.Capturar(
                            "turno", "idturno", "nombre_turno", turno)));

                    mod.setId_Puesto(Integer.parseInt(QueryFuctions.Capturar(
                            "puesto", "idPuesto", "Nombre_Puesto", puesto)));

                    DesingTabla.designLBUB(frm, mod, 4);
                }
            } catch (SQLException ex) {
                Logger.getLogger(CtrlEditarTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        List<Object> validSourcesActualizarTabla = Arrays.asList(frm.btn_RefreshTabla, frm.btn_Imprimir);
        if (validSourcesActualizarTabla.contains(e.getSource())) {
            actualizar();
        }

        if (e.getSource() == frm.itemRptLBU_PDF) {
            frm.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try {
                Generator_PDF.LBUGeneral();
                frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            } catch (Exception ex) {
                Logger.getLogger(CtrlEditarTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            }
        }

        if (e.getSource() == frm.itemRptSup_PDF) {
            frm.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try {
                Generator_PDF.LBUResumenSupervisor(mod);
                frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            } catch (Exception ex) {
                Logger.getLogger(CtrlEditarTrabajador.class.getName()).log(Level.SEVERE, null, ex);
                frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            }
        }
    }

    private void CargarLBU() {
        CargarDatosTask task = new CargarDatosTask(frm, mod);
        task.addPropertyChangeListener((evt) -> {
            if ("progress".equals(evt.getPropertyName())) {
                int progress = (Integer) evt.getNewValue();
                frm.jProgressBar.setValue(progress);
            }
        });
        // Establecer el valor máximo de la barra de progreso
        frm.jProgressBar.setMaximum(100);
        task.execute();
        frm.jProgressBar.setVisible(true);
    }

    public void actualizar() {
        frm.cb_area.setSelectedIndex(0);
        frm.cb_puesto.setSelectedIndex(0);
        frm.cb_turno.setSelectedIndex(0);
        DesingTabla.designLBU(frm, mod);
    }

    public void CargarLBU_Total() {
        Conexion con = new Conexion();
        Connection conn = con.getConnection();

        String sql = "SELECT * FROM view_lbu_total";

        try {
            ps = conn.prepareStatement(sql);

            rs = ps.executeQuery();

            if (rs.next()) {
                frm.lbPropuesto.setText(String.valueOf(rs.getInt("Total_P")));
                if (rs.getInt("Total_D") == 0) {
                    frm.lbDiferencia.setText(String.valueOf(rs.getInt("Total_D")));
                    frm.lbDiferencia.setFont(new Font(null, Font.BOLD, 12));
                } else if (rs.getInt("Total_D") < 0) {
                    frm.lbDiferencia.setText(String.valueOf(rs.getInt("Total_D")));
                    frm.lbDiferencia.setFont(new Font(null, Font.BOLD, 12));
                    frm.lbDiferencia.setForeground(Color.red);
                } else {
                    frm.lbDiferencia.setText(String.valueOf(rs.getInt("Total_D")));
                    frm.lbDiferencia.setFont(new Font(null, Font.BOLD, 12));
                    frm.lbDiferencia.setForeground(new Color(0, 153, 0));
                }
                frm.lbPlantilla.setText(String.valueOf(rs.getInt("Total_Pl")));
                frm.lbA.setText(String.valueOf(rs.getInt("A")));
                frm.lbB.setText(String.valueOf(rs.getInt("B")));
                frm.lbC.setText(String.valueOf(rs.getInt("C")));
                frm.lbD.setText(String.valueOf(rs.getInt("D")));
                frm.lbLV.setText(String.valueOf(rs.getInt("LV")));
            }
        } catch (SQLException e) {
            System.err.println(e);
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }

    }

    public void DesingTablas() {
        try {
            DesingTabla.designLBU(frm, mod);
            DesingTabla.designSupervisor(frm);
            CargarLBU();
            CargarLBU_Total();
        } catch (ParseException ex) {
            Logger.getLogger(CtrlLBUGeneral.class.getName()).log(Level.SEVERE,
                    "Error en el metodo disignSupervisor: ", ex);
        }
    }

    private void setWindowProperties() {
        frm.setTitle("LBU Operativo");
        frm.cb_area.addItem("Todas las áreas...");
        frm.cb_puesto.addItem("Todos...");
        frm.cb_turno.addItem("Todos...");
        QueryFuctions.Llenar("area", "Nombre_Area", frm.cb_area);
        QueryFuctions.Llenar("puesto", "Nombre_Puesto", frm.cb_puesto);
        QueryFuctions.Llenar("turno", "Nombre_Turno", frm.cb_turno);
        frm.lbName.setHorizontalAlignment(0);
        frm.lbPropuesto.setHorizontalAlignment(0);
        frm.lbDiferencia.setHorizontalAlignment(0);
        frm.lbPlantilla.setHorizontalAlignment(0);
        frm.lbA.setHorizontalAlignment(0);
        frm.lbB.setHorizontalAlignment(0);
        frm.lbC.setHorizontalAlignment(0);
        frm.lbD.setHorizontalAlignment(0);
        frm.lbLV.setHorizontalAlignment(0);
    }

}
