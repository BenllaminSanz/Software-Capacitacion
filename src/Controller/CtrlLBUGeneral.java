package Controller;

import Documents.Generator_PDF;
import Funtions.CbBoxFuctions;
import Model.LBU;
import Model.Puesto;
import Subviews.MenuItem;
import Subviews.SubMenuItem;
import Tables.CargarTabla;
import View.FrmAdministrador;
import View.IFrmLBU;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class CtrlLBUGeneral implements ActionListener {

    private final LBU mod;
    private final IFrmLBU frm;
    private final FrmAdministrador frmA;

    public static PreparedStatement ps = null;
    public static ResultSet rs = null;

//    Relacionamos el controlador con la vista
    public CtrlLBUGeneral(LBU mod, IFrmLBU frm, FrmAdministrador frmA) {
        this.mod = mod;
        this.frm = frm;
        this.frmA = frmA;
        this.frm.jButton1.addActionListener(this);
        this.frm.btn_RefreshTabla.addActionListener(this);
    }

    public void iniciar() {
        frm.setResizable(false);
        frm.setTitle("LBU Operativo");
        frm.cb_area.addItem("Todas las áreas...");
        frm.cb_puesto.addItem("Todos...");
        frm.cb_turno.addItem("Todos...");
        CbBoxFuctions.Llenar("area", "Nombre_Area", frm.cb_area);
        CbBoxFuctions.Llenar("puesto", "Nombre_Puesto", frm.cb_puesto);
        CbBoxFuctions.Llenar("turno", "Nombre_Turno", frm.cb_turno);
        frm.jButton1.addActionListener(this);
        frm.btn_RefreshTabla.addActionListener(this);
        frm.btn_Imprimir.addActionListener(this);
        CargarTabla.disignLBU(frm, mod);
        execute();
        frm.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btn_Imprimir) {
            String area = frm.cb_area.getSelectedItem().toString();
            String puesto = frm.cb_puesto.getSelectedItem().toString();
            String turno = frm.cb_turno.getSelectedItem().toString();

            if (area.equals("Todas las áreas...") && puesto.equals("Todos...") && turno.equals("Todos...")) {
                try {

                    if (Generator_PDF.LBUGenereal()) {

                    } else {
                        JOptionPane.showMessageDialog(null, "Error al generar documento");
                    }
                } catch (ParseException ex) {
                    Logger.getLogger(CtrlListaNuevosTrabajadores.class.getName()).log(Level.SEVERE, null, ex);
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

                    CargarTabla.disignLBUB(frm, mod, 1);
                } else if (puesto.equals("Todos...")) {
                    mod.setId_Area(Integer.parseInt(CbBoxFuctions.Capturar(
                            "area", "idArea", "Nombre_Area", area)));

                    mod.setId_Turno(Integer.parseInt(CbBoxFuctions.Capturar(
                            "turno", "idturno", "nombre_turno", turno)));
                    CargarTabla.disignLBUB(frm, mod, 2);
                } else if (turno.equals("Todos...")) {
                    mod.setId_Area(Integer.parseInt(CbBoxFuctions.Capturar(
                            "area", "idArea", "Nombre_Area", area)));

                    mod.setId_Puesto(Integer.parseInt(CbBoxFuctions.Capturar(
                            "puesto", "idPuesto", "Nombre_Puesto", puesto)));

                    CargarTabla.disignLBUB(frm, mod, 3);
                } else {
                    mod.setId_Area(Integer.parseInt(CbBoxFuctions.Capturar(
                            "area", "idArea", "Nombre_Area", area)));

                    mod.setId_Turno(Integer.parseInt(CbBoxFuctions.Capturar(
                            "turno", "idturno", "nombre_turno", turno)));

                    mod.setId_Puesto(Integer.parseInt(CbBoxFuctions.Capturar(
                            "puesto", "idPuesto", "Nombre_Puesto", puesto)));

                    CargarTabla.disignLBUB(frm, mod, 4);
                }
            } catch (SQLException ex) {
                Logger.getLogger(CtrlEditarTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }

        }

        if (e.getSource() == frm.btn_RefreshTabla) {
            actualizar();
        }
    }
    
    private void execute() {
    List<LBU> lbu = CargarTabla.cargarTablaLBUResumen();
    for (LBU l : lbu) {
        mod.setId_Supervisor(l.getId_Supervisor());
        List<Puesto> lbuP = CargarTabla.cargarTablaPuesto(mod);

        List<SubMenuItem> submenus = new ArrayList<>();
        for (Puesto p : lbuP) {
            submenus.add(createSubMenuItem(p, l.getId_Supervisor()));
        }
        SubMenuItem[] submenuArray = submenus.toArray(new SubMenuItem[0]);

        MenuItem menu = new MenuItem(l.getSupervisor(), l.getSupervisor_Propuesto(), l.getSupervisor_Diferencia(),
                l.getSupervisor_Plantilla(), l.getTurnoA(), l.getTurnoB(), l.getTurnoC(),
                l.getTurnoD(), l.getTurnoLV(), null, submenuArray);
        addMenu(menu);
    }
}

    private void addMenu(MenuItem... menu) {
        for (int i = 0; i < menu.length; i++) {
            frm.jPanel1.add(menu[i]);
            ArrayList<SubMenuItem> subMenu = menu[i].getSubMenu();
            for (SubMenuItem m : subMenu) {
                addSubMenu(m);
            }
        }
        frm.jPanel1.revalidate();
    }

    private void addSubMenu(SubMenuItem... menu) {
        for (int i = 0; i < menu.length; i++) {
            frm.jPanel1.add(menu[i]);
        }
        frm.jPanel1.revalidate();
    }

    private SubMenuItem createSubMenuItem(Puesto puesto, int supervisorId) {
        
        return new SubMenuItem(puesto.getNombre_Puesto(),
                puesto.getPropuesto_Turno(),
                puesto.getDiferencia_Trabajadores(),
                puesto.getPlantilla_Trabajadores(),
                puesto.getTurnoA(), puesto.getTurnoB(),
                puesto.getTurnoC(), puesto.getTurnoD(),
                puesto.getTurnoLV(), supervisorId,
                puesto.getIdPuesto(), null);
    }

    public void actualizar() {
        frm.cb_area.setSelectedIndex(0);
        frm.cb_puesto.setSelectedIndex(0);
        frm.cb_turno.setSelectedIndex(0);
        CargarTabla.disignLBU(frm, mod);
    }
}
