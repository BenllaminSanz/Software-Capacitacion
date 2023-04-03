package View;

import Funtions.QueryFuctions;
import java.awt.event.ItemEvent;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;

public class IFrmLBU extends javax.swing.JInternalFrame {

    public static String x;
    ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("Images/IconParkdale.png"));

    public IFrmLBU() {
        initComponents();
        x = "x";
        this.setFrameIcon(icon);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        View_Entregable = new javax.swing.JTabbedPane();
        View_Resúmen = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jProgressBar = new javax.swing.JProgressBar();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        View_LBU = new javax.swing.JPanel();
        TbLBU = new javax.swing.JPanel();
        cb_area = new javax.swing.JComboBox<>();
        cb_puesto = new javax.swing.JComboBox<>();
        cb_turno = new javax.swing.JComboBox<>();
        btn_Consultar = new javax.swing.JButton();
        btn_RefreshTabla = new javax.swing.JButton();
        btn_Imprimir = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable_LBU = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        Panel_Resumen_LBU = new javax.swing.JPanel();
        lbName = new javax.swing.JLabel();
        lbPropuesto = new javax.swing.JLabel();
        lbDiferencia = new javax.swing.JLabel();
        lbPlantilla = new javax.swing.JLabel();
        lbA = new javax.swing.JLabel();
        lbB = new javax.swing.JLabel();
        lbC = new javax.swing.JLabel();
        lbD = new javax.swing.JLabel();
        lbLV = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        jSeparator7 = new javax.swing.JSeparator();
        jSeparator8 = new javax.swing.JSeparator();
        jSeparator9 = new javax.swing.JSeparator();
        Bar_LBU = new javax.swing.JMenuBar();
        itemReporte = new javax.swing.JMenu();
        itemLBU = new javax.swing.JMenu();
        itemRptLBU_PDF = new javax.swing.JMenuItem();
        itemRptLBU_Excel = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        itemRptSup_PDF = new javax.swing.JMenuItem();
        itemRptSup_Excel = new javax.swing.JMenuItem();

        setClosable(true);
        setIconifiable(true);
        addInternalFrameListener(new javax.swing.event.InternalFrameListener() {
            public void internalFrameActivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosed(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent evt) {
                formInternalFrameClosing(evt);
            }
            public void internalFrameDeactivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeiconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameIconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameOpened(javax.swing.event.InternalFrameEvent evt) {
            }
        });

        jPanel2.setBackground(new java.awt.Color(36, 109, 45));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Supervisor");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Propuesto");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Diferencia");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Plantilla");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Turno B");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Turno A");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Turno C");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Turno D");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Turno LV");

        jProgressBar.setForeground(new java.awt.Color(0, 51, 255));
        jProgressBar.setPreferredSize(new java.awt.Dimension(146, 10));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(89, 89, 89)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addGap(27, 27, 27)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addGap(73, 73, 73))
            .addComponent(jProgressBar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addGap(1, 1, 1)
                .addComponent(jProgressBar, javax.swing.GroupLayout.PREFERRED_SIZE, 7, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jScrollPane1.setBackground(new java.awt.Color(193, 193, 193));
        jScrollPane1.setBorder(null);

        jPanel1.setLayout(new javax.swing.BoxLayout(jPanel1, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane1.setViewportView(jPanel1);

        javax.swing.GroupLayout View_ResúmenLayout = new javax.swing.GroupLayout(View_Resúmen);
        View_Resúmen.setLayout(View_ResúmenLayout);
        View_ResúmenLayout.setHorizontalGroup(
            View_ResúmenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 830, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        View_ResúmenLayout.setVerticalGroup(
            View_ResúmenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(View_ResúmenLayout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 442, Short.MAX_VALUE)
                .addContainerGap())
        );

        View_Entregable.addTab("Resúmen", View_Resúmen);

        TbLBU.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        cb_area.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cb_areaItemStateChanged(evt);
            }
        });
        TbLBU.add(cb_area, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 25, 200, -1));

        TbLBU.add(cb_puesto, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 25, 200, -1));

        TbLBU.add(cb_turno, new org.netbeans.lib.awtextra.AbsoluteConstraints(415, 25, 110, -1));

        btn_Consultar.setText("Consultar");
        TbLBU.add(btn_Consultar, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 25, 100, 21));

        btn_RefreshTabla.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconRefresh.png"))); // NOI18N
        TbLBU.add(btn_RefreshTabla, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 20, 30, 30));

        btn_Imprimir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPrint.png"))); // NOI18N
        TbLBU.add(btn_Imprimir, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 20, 30, 30));

        jLabel10.setText("Turno:");
        TbLBU.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(414, 10, 40, -1));

        jLabel11.setText("Área:");
        TbLBU.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel12.setText("Puesto:");
        TbLBU.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 10, -1, -1));

        jTable_LBU.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane3.setViewportView(jTable_LBU);

        javax.swing.GroupLayout View_LBULayout = new javax.swing.GroupLayout(View_LBU);
        View_LBU.setLayout(View_LBULayout);
        View_LBULayout.setHorizontalGroup(
            View_LBULayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, View_LBULayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(View_LBULayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3)
                    .addComponent(TbLBU, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        View_LBULayout.setVerticalGroup(
            View_LBULayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(View_LBULayout.createSequentialGroup()
                .addComponent(TbLBU, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 423, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        View_Entregable.addTab("LBU Operativo", View_LBU);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 830, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 481, Short.MAX_VALUE))
        );

        View_Entregable.addTab("Supervisores", jPanel3);

        Panel_Resumen_LBU.setBackground(new java.awt.Color(36, 109, 45));
        Panel_Resumen_LBU.setForeground(new java.awt.Color(255, 255, 255));
        Panel_Resumen_LBU.setPreferredSize(new java.awt.Dimension(288, 50));
        Panel_Resumen_LBU.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbName.setForeground(new java.awt.Color(255, 255, 255));
        lbName.setText("Totales");
        Panel_Resumen_LBU.add(lbName, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 210, -1));

        lbPropuesto.setForeground(new java.awt.Color(255, 255, 255));
        lbPropuesto.setText("Num...");
        Panel_Resumen_LBU.add(lbPropuesto, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 70, -1));

        lbDiferencia.setForeground(new java.awt.Color(255, 255, 255));
        lbDiferencia.setText("Num...");
        Panel_Resumen_LBU.add(lbDiferencia, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 10, 70, -1));

        lbPlantilla.setForeground(new java.awt.Color(255, 255, 255));
        lbPlantilla.setText("Num..");
        Panel_Resumen_LBU.add(lbPlantilla, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 10, 70, -1));

        lbA.setForeground(new java.awt.Color(255, 255, 255));
        lbA.setText("Num..");
        Panel_Resumen_LBU.add(lbA, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 10, 70, -1));

        lbB.setForeground(new java.awt.Color(255, 255, 255));
        lbB.setText("Num...");
        Panel_Resumen_LBU.add(lbB, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 10, 60, -1));

        lbC.setForeground(new java.awt.Color(255, 255, 255));
        lbC.setText("Num...");
        Panel_Resumen_LBU.add(lbC, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 10, 60, -1));

        lbD.setForeground(new java.awt.Color(255, 255, 255));
        lbD.setText("Num...");
        Panel_Resumen_LBU.add(lbD, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 10, 70, -1));

        lbLV.setForeground(new java.awt.Color(255, 255, 255));
        lbLV.setText("Num...");
        Panel_Resumen_LBU.add(lbLV, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 10, 70, -1));

        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);
        Panel_Resumen_LBU.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 10, 20));

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);
        Panel_Resumen_LBU.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 10, 10, 20));

        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);
        Panel_Resumen_LBU.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 10, 10, 20));

        jSeparator5.setOrientation(javax.swing.SwingConstants.VERTICAL);
        Panel_Resumen_LBU.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 10, 10, 20));

        jSeparator6.setOrientation(javax.swing.SwingConstants.VERTICAL);
        Panel_Resumen_LBU.add(jSeparator6, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 10, 10, 20));

        jSeparator7.setOrientation(javax.swing.SwingConstants.VERTICAL);
        Panel_Resumen_LBU.add(jSeparator7, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 10, 10, 20));

        jSeparator8.setOrientation(javax.swing.SwingConstants.VERTICAL);
        Panel_Resumen_LBU.add(jSeparator8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 10, 10, 20));

        jSeparator9.setOrientation(javax.swing.SwingConstants.VERTICAL);
        Panel_Resumen_LBU.add(jSeparator9, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 10, 10, 20));

        itemReporte.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconList.png"))); // NOI18N
        itemReporte.setText("Reporte");

        itemLBU.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconCottonx16.png"))); // NOI18N
        itemLBU.setText("LBU Operativo");

        itemRptLBU_PDF.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPDF.png"))); // NOI18N
        itemRptLBU_PDF.setText("Via PDF");
        itemLBU.add(itemRptLBU_PDF);

        itemRptLBU_Excel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconExcel.png"))); // NOI18N
        itemRptLBU_Excel.setText("Via Excel");
        itemLBU.add(itemRptLBU_Excel);

        itemReporte.add(itemLBU);

        jMenu1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconCottonx16.png"))); // NOI18N
        jMenu1.setText("Resúmen LBU");

        itemRptSup_PDF.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPDF.png"))); // NOI18N
        itemRptSup_PDF.setText("Via PDF");
        jMenu1.add(itemRptSup_PDF);

        itemRptSup_Excel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconExcel.png"))); // NOI18N
        itemRptSup_Excel.setText("Via Excel");
        jMenu1.add(itemRptSup_Excel);

        itemReporte.add(jMenu1);

        Bar_LBU.add(itemReporte);

        setJMenuBar(Bar_LBU);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(View_Entregable)
            .addComponent(Panel_Resumen_LBU, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(View_Entregable)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Panel_Resumen_LBU, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formInternalFrameClosing(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameClosing
        x = null;
    }//GEN-LAST:event_formInternalFrameClosing

    private void cb_areaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cb_areaItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            if (cb_area.getSelectedIndex() > 0) {
                try {
                    String idx = QueryFuctions.Capturar("area", "idArea",
                            "Nombre_Area", cb_area.getSelectedItem().toString());
                    
                    QueryFuctions.LlenarAnidado("puesto", "area", "area_idArea", "idArea",
                            idx, "Nombre_Puesto", cb_puesto);
                } catch (SQLException ex) {
                    Logger.getLogger(IFrmLBU.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }//GEN-LAST:event_cb_areaItemStateChanged

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar Bar_LBU;
    private javax.swing.JPanel Panel_Resumen_LBU;
    public javax.swing.JPanel TbLBU;
    public javax.swing.JTabbedPane View_Entregable;
    public javax.swing.JPanel View_LBU;
    public javax.swing.JPanel View_Resúmen;
    public javax.swing.JButton btn_Consultar;
    public javax.swing.JButton btn_Imprimir;
    public javax.swing.JButton btn_RefreshTabla;
    public javax.swing.JComboBox<String> cb_area;
    public javax.swing.JComboBox<String> cb_puesto;
    public javax.swing.JComboBox<String> cb_turno;
    public javax.swing.JMenu itemLBU;
    private javax.swing.JMenu itemReporte;
    public javax.swing.JMenuItem itemRptLBU_Excel;
    public javax.swing.JMenuItem itemRptLBU_PDF;
    public javax.swing.JMenuItem itemRptSup_Excel;
    public javax.swing.JMenuItem itemRptSup_PDF;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JMenu jMenu1;
    public javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    public javax.swing.JProgressBar jProgressBar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JSeparator jSeparator9;
    public javax.swing.JTable jTable1;
    public javax.swing.JTable jTable_LBU;
    public javax.swing.JLabel lbA;
    public javax.swing.JLabel lbB;
    public javax.swing.JLabel lbC;
    public javax.swing.JLabel lbD;
    public javax.swing.JLabel lbDiferencia;
    public javax.swing.JLabel lbLV;
    public javax.swing.JLabel lbName;
    public javax.swing.JLabel lbPlantilla;
    public javax.swing.JLabel lbPropuesto;
    // End of variables declaration//GEN-END:variables
}
