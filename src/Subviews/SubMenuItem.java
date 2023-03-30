/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Subviews;

import Tables.DesingTabla;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

/**
 *
 * @author RavenPC
 */
public class SubMenuItem extends javax.swing.JPanel {

    public void setShowing(boolean showing) {
        this.showing = showing;
    }

    public ArrayList<SubMenuItem> getSubMenu() {
        return subMenu;
    }

    private final ArrayList<SubMenuItem> subMenu = new ArrayList<>();
    private ActionListener act;

    public SubMenuItem(String menuName, String nameIngles, int propuesto, int diferencia, int plantilla,
            int A, int B, int C, int D, int LV, int Sup, int Pt, ActionListener act) {
        initComponents();
        lbName.setText(menuName);
        lbName1.setText(nameIngles);
        setLabel(lbPropuesto, String.valueOf(propuesto));
        setLabel(lbDiferencia, String.valueOf(diferencia));
        setDiferenciaColor(lbDiferencia, diferencia);
        setLabel(lbPlantilla, String.valueOf(plantilla));
        setNegrita(lbA, A);
        setNegrita(lbB, B);
        setNegrita(lbC, C);
        setNegrita(lbD, D);
        setNegrita(lbLV, LV);

        DesingTabla.designLBUTrabajadorArea(this, Sup, Pt);
        if (act != null) {
            this.act = act;
        }
        this.setSize(new Dimension(Integer.MAX_VALUE, 50));
        this.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        this.setMinimumSize(new Dimension(Integer.MAX_VALUE, 50));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PopMenu_Trabajador = new javax.swing.JPopupMenu();
        ItemAgregar = new javax.swing.JMenuItem();
        ItemModificar = new javax.swing.JMenuItem();
        ItemEliminar = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        lbName = new javax.swing.JLabel();
        lbPropuesto = new javax.swing.JLabel();
        lbPlantilla = new javax.swing.JLabel();
        lbA = new javax.swing.JLabel();
        lbB = new javax.swing.JLabel();
        lbC = new javax.swing.JLabel();
        lbD = new javax.swing.JLabel();
        lbLV = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        jSeparator7 = new javax.swing.JSeparator();
        jSeparator8 = new javax.swing.JSeparator();
        jSeparator9 = new javax.swing.JSeparator();
        Icon = new javax.swing.JLabel();
        lbDiferencia = new javax.swing.JLabel();
        lbName1 = new javax.swing.JLabel();
        jSeparator10 = new javax.swing.JSeparator();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_Trabajadores_Supervisor = new javax.swing.JTable();

        ItemAgregar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        ItemAgregar.setText("Agregar");
        PopMenu_Trabajador.add(ItemAgregar);

        ItemModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconEdit.png"))); // NOI18N
        ItemModificar.setText("Modificar");
        PopMenu_Trabajador.add(ItemModificar);

        ItemEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconMinus.png"))); // NOI18N
        ItemEliminar.setText("Eliminar");
        PopMenu_Trabajador.add(ItemEliminar);

        setBackground(new java.awt.Color(175, 196, 174));
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                formMousePressed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(175, 196, 174));
        jPanel1.setPreferredSize(new java.awt.Dimension(288, 50));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbName.setText("Supervisor...");
        jPanel1.add(lbName, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 210, -1));

        lbPropuesto.setText("Num..");
        jPanel1.add(lbPropuesto, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 30, 70, -1));

        lbPlantilla.setText("Num..");
        jPanel1.add(lbPlantilla, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 30, 70, -1));

        lbA.setText("Num..");
        jPanel1.add(lbA, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 30, 70, -1));

        lbB.setText("Num...");
        jPanel1.add(lbB, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 30, 60, -1));

        lbC.setText("Num...");
        jPanel1.add(lbC, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 30, 60, -1));

        lbD.setText("Num...");
        jPanel1.add(lbD, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 30, 70, -1));

        lbLV.setText("Num...");
        jPanel1.add(lbLV, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 30, 70, -1));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 750, 9));

        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel1.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 30, 10, 20));

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel1.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 30, 10, 20));

        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel1.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 30, 10, 20));

        jSeparator5.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel1.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 30, 10, 20));

        jSeparator6.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel1.add(jSeparator6, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 30, 10, 20));

        jSeparator7.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel1.add(jSeparator7, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 30, 10, 20));

        jSeparator8.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel1.add(jSeparator8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 30, 10, 20));

        jSeparator9.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel1.add(jSeparator9, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 30, 10, 20));
        jPanel1.add(Icon, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 7, -1, -1));

        lbDiferencia.setText("Num..");
        jPanel1.add(lbDiferencia, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 30, 70, -1));

        lbName1.setText("Supervisor...");
        jPanel1.add(lbName1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 210, -1));
        jPanel1.add(jSeparator10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 750, 9));

        jPanel2.setBackground(new java.awt.Color(175, 196, 174));

        jTable_Trabajadores_Supervisor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable_Trabajadores_Supervisor);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 758, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 153, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    public boolean showing = false;
    private void formMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMousePressed
        if (showing) {
            hideMenu();
            this.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        } else {
            this.setMaximumSize(new Dimension(Integer.MAX_VALUE, jTable_Trabajadores_Supervisor.getHeight() + 95));
            showMenu();
        }
        if (act != null) {
            act.actionPerformed(null);
        }
    }//GEN-LAST:event_formMousePressed

    public void showMenu() {
        new Thread(() -> {
            for (int i = 0; i < subMenu.size(); i++) {
                sleep();
                subMenu.get(i).setVisible(true);
            }
            showing = true;
            getParent().repaint();
            getParent().revalidate();
        }).start();
    }

    public void hideMenu() {
        new Thread(() -> {
            for (int i = subMenu.size() - 1; i >= 0; i--) {
                sleep();
                subMenu.get(i).setVisible(false);
                subMenu.get(i).hideMenu();
            }
            getParent().repaint();
            getParent().revalidate();
            showing = false;
        }).start();
    }

    private void sleep() {
        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
        }
    }

    private void setLabel(JLabel label, String text) {
        label.setText(text);
        label.setHorizontalAlignment(SwingConstants.CENTER);
    }

    private void setDiferenciaColor(JLabel label, int diferencia) {
        if (diferencia == 0) {
            label.setFont(label.getFont().deriveFont(Font.BOLD));
        } else if (diferencia < 0) {
            label.setFont(label.getFont().deriveFont(Font.BOLD));
            label.setForeground(Color.RED);
        } else {
            label.setFont(label.getFont().deriveFont(Font.BOLD));
            label.setForeground(new Color(0, 153, 0));
        }
    }
    
    private void setNegrita(JLabel label, int turno) {
        if (turno > 0) {
            label.setText(String.valueOf(turno));
            label.setFont(label.getFont().deriveFont(Font.BOLD));
            label.setHorizontalAlignment(SwingConstants.CENTER);
        } else {
            setLabel(label, String.valueOf(turno));
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel Icon;
    public javax.swing.JMenuItem ItemAgregar;
    public javax.swing.JMenuItem ItemEliminar;
    public javax.swing.JMenuItem ItemModificar;
    public javax.swing.JPopupMenu PopMenu_Trabajador;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator10;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JSeparator jSeparator9;
    public javax.swing.JTable jTable_Trabajadores_Supervisor;
    public javax.swing.JLabel lbA;
    public javax.swing.JLabel lbB;
    public javax.swing.JLabel lbC;
    public javax.swing.JLabel lbD;
    public javax.swing.JLabel lbDiferencia;
    public javax.swing.JLabel lbLV;
    private javax.swing.JLabel lbName;
    private javax.swing.JLabel lbName1;
    public javax.swing.JLabel lbPlantilla;
    public javax.swing.JLabel lbPropuesto;
    // End of variables declaration//GEN-END:variables
}
