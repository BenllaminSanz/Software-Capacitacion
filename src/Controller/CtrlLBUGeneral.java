package Controller;

import Documents.Generator_PDF;
import Funtions.CargarDatosTask;
import Funtions.CbBoxFuctions;
import Model.Conexion;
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
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class CtrlLBUGeneral implements ActionListener {

    private final LBU mod;
    private final IFrmLBU frm;

    public static PreparedStatement ps = null;
    public static ResultSet rs = null;

    public CtrlLBUGeneral(LBU mod, IFrmLBU frm) {
        this.mod = mod;
        this.frm = frm;
        this.frm.jButton1.addActionListener(this);
        this.frm.btn_RefreshTabla.addActionListener(this);
        this.frm.btn_Imprimir.addActionListener(this);
        this.frm.itemRptLBU_PDF.addActionListener(this);
    }

    public void iniciar() throws ParseException {
        setWindowProperties();
        setWindowUIDesing();
        DesingTabla.disignLBU(frm, mod);
        DesingTabla.disignSupervisor(frm);
        CargarLBU();
        CargarLBU_Total();
    }

    private void setWindowProperties() {
        frm.setResizable(false);
        frm.setTitle("LBU Operativo");
    }

    private void setWindowUIDesing() {
        frm.cb_area.addItem("Todas las áreas...");
        frm.cb_puesto.addItem("Todos...");
        frm.cb_turno.addItem("Todos...");
        CbBoxFuctions.Llenar("area", "Nombre_Area", frm.cb_area);
        CbBoxFuctions.Llenar("puesto", "Nombre_Puesto", frm.cb_puesto);
        CbBoxFuctions.Llenar("turno", "Nombre_Turno", frm.cb_turno);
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

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btn_Imprimir) {
            String area = frm.cb_area.getSelectedItem().toString();
            String puesto = frm.cb_puesto.getSelectedItem().toString();
            String turno = frm.cb_turno.getSelectedItem().toString();
            frm.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

            if (area.equals("Todas las áreas...") && puesto.equals("Todos...") && turno.equals("Todos...")) {
                try {
                    if (Generator_PDF.LBUGeneral()) {
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al generar documento");
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }
                } catch (ParseException | SQLException ex) {
                    System.out.println("Error al generar documento en: " + ex);
                }

            } else if (puesto.equals("Todos...") && turno.equals("Todos...")) {
                try {
                    mod.setNombre_Area(area);

                    if (Generator_PDF.LBUOperativoArea(mod)) {
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al generar documento");
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }
                } catch (SQLException ex) {
                    System.out.println("Error al generar documento en: " + ex);
                }
            } else if (turno.equals("Todos...")) {
                mod.setNombre_Area(area);
                mod.setNombre_Puesto(puesto);
                try {
                    if (Generator_PDF.LBUOperativoPuesto(mod)) {
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al generar documento");
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }
                } catch (SQLException ex) {
                    System.out.println("Error al generar documento en: " + ex);
                }

            } else if (puesto.equals("Todos...")) {
                mod.setNombre_Area(area);
                mod.setNombre_Turno(turno);
                try {
                    if (Generator_PDF.LBUOperativoTurno(mod)) {
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al generar documento");
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }
                } catch (SQLException ex) {
                    System.out.println("Error al generar documento en: " + ex);
                }
            } else {
                mod.setNombre_Area(area);
                mod.setNombre_Puesto(puesto);
                mod.setNombre_Turno(turno);
                try {
                    if (Generator_PDF.LBUOperativoSelecto(mod)) {
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al generar documento");
                        frm.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                    }
                } catch (SQLException ex) {
                    System.out.println("Error al generar documento en: " + ex);
                }
            }
        }

        if (e.getSource() == frm.jButton1) {
            String area = frm.cb_area.getSelectedItem().toString();
            String puesto = frm.cb_puesto.getSelectedItem().toString();
            String turno = frm.cb_turno.getSelectedItem().toString();

            try {
                if (puesto.equals("Todos...") && turno.equals("Todos...")) {
                    mod.setId_Area(Integer.parseInt(CbBoxFuctions.Capturar(
                            "area", "idArea", "Nombre_Area", area)));

                    DesingTabla.disignLBUB(frm, mod, 1);
                } else if (puesto.equals("Todos...")) {
                    mod.setId_Area(Integer.parseInt(CbBoxFuctions.Capturar(
                            "area", "idArea", "Nombre_Area", area)));

                    mod.setId_Turno(Integer.parseInt(CbBoxFuctions.Capturar(
                            "turno", "idturno", "nombre_turno", turno)));
                    DesingTabla.disignLBUB(frm, mod, 2);
                } else if (turno.equals("Todos...")) {
                    mod.setId_Area(Integer.parseInt(CbBoxFuctions.Capturar(
                            "area", "idArea", "Nombre_Area", area)));

                    mod.setId_Puesto(Integer.parseInt(CbBoxFuctions.Capturar(
                            "puesto", "idPuesto", "Nombre_Puesto", puesto)));

                    DesingTabla.disignLBUB(frm, mod, 3);
                } else {
                    mod.setId_Area(Integer.parseInt(CbBoxFuctions.Capturar(
                            "area", "idArea", "Nombre_Area", area)));

                    mod.setId_Turno(Integer.parseInt(CbBoxFuctions.Capturar(
                            "turno", "idturno", "nombre_turno", turno)));

                    mod.setId_Puesto(Integer.parseInt(CbBoxFuctions.Capturar(
                            "puesto", "idPuesto", "Nombre_Puesto", puesto)));

                    DesingTabla.disignLBUB(frm, mod, 4);
                }
            } catch (SQLException ex) {
                Logger.getLogger(CtrlEditarTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (e.getSource() == frm.btn_RefreshTabla) {
            actualizar();
        }

        if (e.getSource() == frm.itemRptLBU_PDF) {
            try {
                Generator_PDF.LBUGeneral();
            } catch (ParseException | SQLException ex) {
                Logger.getLogger(CtrlLBUGeneral.class.getName()).log(Level.SEVERE, null, ex);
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
        DesingTabla.disignLBU(frm, mod);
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
                    frm.lbDiferencia.setForeground(Color.red);
                } else {
                    frm.lbDiferencia.setText(String.valueOf(rs.getInt("Total_D")));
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

}
