package View;

import javax.swing.ImageIcon;

public class IFrmTrabajador extends javax.swing.JInternalFrame {

    public static String x;
    ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("Images/IconParkdale.png"));

    public IFrmTrabajador() {
        initComponents();
        x = "x";
        this.setFrameIcon(icon);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PopMenu_Trabajador = new javax.swing.JPopupMenu();
        ItemAgregar = new javax.swing.JMenuItem();
        ItemModificar = new javax.swing.JMenuItem();
        ItemEliminar = new javax.swing.JMenuItem();
        PopMenu_Baja = new javax.swing.JPopupMenu();
        ItemRestaurar = new javax.swing.JMenuItem();
        ItemEliminar_Baja = new javax.swing.JMenuItem();
        ItemModificar_Baja = new javax.swing.JMenuItem();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        Panel_Trabajador = new javax.swing.JPanel();
        label_buscar = new javax.swing.JLabel();
        txt_buscar_Tbr = new javax.swing.JTextField();
        btn_AgregarTrabajador = new javax.swing.JButton();
        btn_RefreshTabla = new javax.swing.JButton();
        ScrollPane = new javax.swing.JScrollPane();
        jTable_Trabajadores = new javax.swing.JTable();
        Panel_Bajas = new javax.swing.JPanel();
        label_buscar2 = new javax.swing.JLabel();
        txt_buscar_bajas = new javax.swing.JTextField();
        btn_RefreshTabla2 = new javax.swing.JButton();
        ScrollPane1 = new javax.swing.JScrollPane();
        jTable_Bajas = new javax.swing.JTable();
        Panel_Atajos = new javax.swing.JPanel();
        txt_panel1 = new javax.swing.JLabel();
        txt_total = new javax.swing.JLabel();
        Bar_Trabajador = new javax.swing.JMenuBar();
        Menu_NuevoTrabajador = new javax.swing.JMenu();
        Item_NuevoTrabajador = new javax.swing.JMenuItem();
        Menu_NuevosTrabajadores = new javax.swing.JMenu();
        Item_TrabajadoresExcel = new javax.swing.JMenuItem();
        Item_Lista_Nuevos_Tbr = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        Item_Lista_Bajas_Tbr = new javax.swing.JMenuItem();

        ItemAgregar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        ItemAgregar.setText("Agregar");
        PopMenu_Trabajador.add(ItemAgregar);

        ItemModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconEdit.png"))); // NOI18N
        ItemModificar.setText("Modificar");
        PopMenu_Trabajador.add(ItemModificar);

        ItemEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconMinus.png"))); // NOI18N
        ItemEliminar.setText("Eliminar");
        PopMenu_Trabajador.add(ItemEliminar);

        ItemRestaurar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        ItemRestaurar.setText("Restaurar");
        PopMenu_Baja.add(ItemRestaurar);

        ItemEliminar_Baja.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconMinus.png"))); // NOI18N
        ItemEliminar_Baja.setText("Eliminar");
        PopMenu_Baja.add(ItemEliminar_Baja);

        ItemModificar_Baja.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconEdit.png"))); // NOI18N
        ItemModificar_Baja.setText("Modificar");
        PopMenu_Baja.add(ItemModificar_Baja);

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Trabajadores");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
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

        label_buscar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        label_buscar.setText("Buscar Trabajador:");

        txt_buscar_Tbr.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btn_AgregarTrabajador.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconNewWorker.png"))); // NOI18N

        btn_RefreshTabla.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconRefresh.png"))); // NOI18N

        jTable_Trabajadores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        ScrollPane.setViewportView(jTable_Trabajadores);

        javax.swing.GroupLayout Panel_TrabajadorLayout = new javax.swing.GroupLayout(Panel_Trabajador);
        Panel_Trabajador.setLayout(Panel_TrabajadorLayout);
        Panel_TrabajadorLayout.setHorizontalGroup(
            Panel_TrabajadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_TrabajadorLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(label_buscar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_buscar_Tbr, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btn_AgregarTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 412, Short.MAX_VALUE)
                .addComponent(btn_RefreshTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addComponent(ScrollPane)
        );
        Panel_TrabajadorLayout.setVerticalGroup(
            Panel_TrabajadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_TrabajadorLayout.createSequentialGroup()
                .addGroup(Panel_TrabajadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Panel_TrabajadorLayout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(label_buscar))
                    .addGroup(Panel_TrabajadorLayout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addGroup(Panel_TrabajadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_RefreshTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_AgregarTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(Panel_TrabajadorLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(txt_buscar_Tbr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 475, Short.MAX_VALUE))
        );

        ScrollPane.getAccessibleContext().setAccessibleName("");

        jTabbedPane1.addTab("Trabajadores", Panel_Trabajador);

        label_buscar2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        label_buscar2.setText("Buscar Trabajador:");

        txt_buscar_bajas.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btn_RefreshTabla2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconRefresh.png"))); // NOI18N

        jTable_Bajas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        ScrollPane1.setViewportView(jTable_Bajas);

        javax.swing.GroupLayout Panel_BajasLayout = new javax.swing.GroupLayout(Panel_Bajas);
        Panel_Bajas.setLayout(Panel_BajasLayout);
        Panel_BajasLayout.setHorizontalGroup(
            Panel_BajasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_BajasLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(label_buscar2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_buscar_bajas, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 457, Short.MAX_VALUE)
                .addComponent(btn_RefreshTabla2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addComponent(ScrollPane1)
        );
        Panel_BajasLayout.setVerticalGroup(
            Panel_BajasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_BajasLayout.createSequentialGroup()
                .addGroup(Panel_BajasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Panel_BajasLayout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(label_buscar2))
                    .addGroup(Panel_BajasLayout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(btn_RefreshTabla2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Panel_BajasLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(txt_buscar_bajas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 475, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Bajas", Panel_Bajas);

        txt_panel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_panel1.setText("Trabajadores en Planta:");

        txt_total.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout Panel_AtajosLayout = new javax.swing.GroupLayout(Panel_Atajos);
        Panel_Atajos.setLayout(Panel_AtajosLayout);
        Panel_AtajosLayout.setHorizontalGroup(
            Panel_AtajosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_AtajosLayout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addComponent(txt_panel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_total, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        Panel_AtajosLayout.setVerticalGroup(
            Panel_AtajosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_AtajosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Panel_AtajosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txt_total, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txt_panel1, javax.swing.GroupLayout.Alignment.LEADING))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        Menu_NuevoTrabajador.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        Menu_NuevoTrabajador.setText("Nuevo(s)");

        Item_NuevoTrabajador.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        Item_NuevoTrabajador.setText("Trabajador");
        Menu_NuevoTrabajador.add(Item_NuevoTrabajador);

        Menu_NuevosTrabajadores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        Menu_NuevosTrabajadores.setText("Trabajadores");

        Item_TrabajadoresExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconExcel.png"))); // NOI18N
        Item_TrabajadoresExcel.setText("Via Excel");
        Menu_NuevosTrabajadores.add(Item_TrabajadoresExcel);

        Menu_NuevoTrabajador.add(Menu_NuevosTrabajadores);

        Item_Lista_Nuevos_Tbr.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconList.png"))); // NOI18N
        Item_Lista_Nuevos_Tbr.setText("Listar Nuevos");
        Menu_NuevoTrabajador.add(Item_Lista_Nuevos_Tbr);

        Bar_Trabajador.add(Menu_NuevoTrabajador);

        jMenu1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconMinus.png"))); // NOI18N
        jMenu1.setText("Bajas");

        Item_Lista_Bajas_Tbr.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconList.png"))); // NOI18N
        Item_Lista_Bajas_Tbr.setText("Listar Bajas");
        jMenu1.add(Item_Lista_Bajas_Tbr);

        Bar_Trabajador.add(jMenu1);

        setJMenuBar(Bar_Trabajador);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Panel_Atajos, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jTabbedPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jTabbedPane1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Panel_Atajos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formInternalFrameClosing(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameClosing
        x = null;
    }//GEN-LAST:event_formInternalFrameClosing


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar Bar_Trabajador;
    public javax.swing.JMenuItem ItemAgregar;
    public javax.swing.JMenuItem ItemEliminar;
    public javax.swing.JMenuItem ItemEliminar_Baja;
    public javax.swing.JMenuItem ItemModificar;
    public javax.swing.JMenuItem ItemModificar_Baja;
    public javax.swing.JMenuItem ItemRestaurar;
    public javax.swing.JMenuItem Item_Lista_Bajas_Tbr;
    public javax.swing.JMenuItem Item_Lista_Nuevos_Tbr;
    public javax.swing.JMenuItem Item_NuevoTrabajador;
    public javax.swing.JMenuItem Item_TrabajadoresExcel;
    public javax.swing.JMenu Menu_NuevoTrabajador;
    private javax.swing.JMenu Menu_NuevosTrabajadores;
    private javax.swing.JPanel Panel_Atajos;
    public javax.swing.JPanel Panel_Bajas;
    private javax.swing.JPanel Panel_Trabajador;
    public javax.swing.JPopupMenu PopMenu_Baja;
    public javax.swing.JPopupMenu PopMenu_Trabajador;
    public javax.swing.JScrollPane ScrollPane;
    public javax.swing.JScrollPane ScrollPane1;
    public javax.swing.JButton btn_AgregarTrabajador;
    public javax.swing.JButton btn_RefreshTabla;
    public javax.swing.JButton btn_RefreshTabla2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JTabbedPane jTabbedPane1;
    public javax.swing.JTable jTable_Bajas;
    public javax.swing.JTable jTable_Trabajadores;
    private javax.swing.JLabel label_buscar;
    private javax.swing.JLabel label_buscar2;
    public javax.swing.JTextField txt_buscar_Tbr;
    public javax.swing.JTextField txt_buscar_bajas;
    private javax.swing.JLabel txt_panel1;
    public javax.swing.JLabel txt_total;
    // End of variables declaration//GEN-END:variables
}
