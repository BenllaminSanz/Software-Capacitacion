package View;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;

public class IFrmTrabajador extends javax.swing.JInternalFrame {

    public static String x;
    ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("Images/IconParkdale.png"));
    public ButtonGroup grupoStatus = new ButtonGroup();

    public IFrmTrabajador() {
        initComponents();
        x = "x";
        this.setFrameIcon(icon);

        grupoStatus.add(CheckActivo);
        CheckActivo.setActionCommand("Activo");
        grupoStatus.add(CheckIncapacidad);
        CheckIncapacidad.setActionCommand("Incapacidad");
        grupoStatus.add(CheckBajaTentativa);
        CheckBajaTentativa.setActionCommand("Baja Tentativa");
        grupoStatus.add(CheckMaternidad);
        CheckMaternidad.setActionCommand("Maternidad");
        grupoStatus.add(CheckPromoción);
        CheckLactancia.setActionCommand("Lactancia");
        grupoStatus.add(CheckLactancia);
        CheckPromoción.setActionCommand("Promoción");
        grupoStatus.add(CheckNoListado);
        CheckNoListado.setActionCommand("No listado");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PopMenu_Trabajador = new javax.swing.JPopupMenu();
        MenuEstado = new javax.swing.JMenu();
        CheckActivo = new javax.swing.JRadioButtonMenuItem();
        CheckIncapacidad = new javax.swing.JRadioButtonMenuItem();
        CheckBajaTentativa = new javax.swing.JRadioButtonMenuItem();
        CheckMaternidad = new javax.swing.JRadioButtonMenuItem();
        CheckLactancia = new javax.swing.JRadioButtonMenuItem();
        CheckPromoción = new javax.swing.JRadioButtonMenuItem();
        CheckNoListado = new javax.swing.JRadioButtonMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        ItemAgregar = new javax.swing.JMenuItem();
        ItemModificar = new javax.swing.JMenuItem();
        ItemEliminar = new javax.swing.JMenuItem();
        PopMenu_Baja = new javax.swing.JPopupMenu();
        ItemModificar_Baja = new javax.swing.JMenuItem();
        ItemRestaurar = new javax.swing.JMenuItem();
        jSeparator2 = new javax.swing.JPopupMenu.Separator();
        ItemEliminar_Baja = new javax.swing.JMenuItem();
        PopMenu_Supervisor = new javax.swing.JPopupMenu();
        ItemAgregarS = new javax.swing.JMenuItem();
        ItemModificarS = new javax.swing.JMenuItem();
        ItemEliminarS = new javax.swing.JMenuItem();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        Panel_Trabajador = new javax.swing.JPanel();
        label_buscar = new javax.swing.JLabel();
        txt_buscar_Tbr = new javax.swing.JTextField();
        btn_AgregarTrabajador = new javax.swing.JButton();
        btn_RefreshTabla = new javax.swing.JButton();
        ScrollPane = new javax.swing.JScrollPane();
        jTable_Trabajadores = new javax.swing.JTable();
        Panel_Bajas = new javax.swing.JPanel();
        txt_buscar_bajas = new javax.swing.JTextField();
        btn_RefreshTabla2 = new javax.swing.JButton();
        ScrollPane1 = new javax.swing.JScrollPane();
        jTable_Bajas = new javax.swing.JTable();
        label_buscar3 = new javax.swing.JLabel();
        Panel_Supervisores = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_Supervisores = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        txt_NombreSupervisor = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cb_Area = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txt_Propuesto = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        btn_LV = new javax.swing.JRadioButton();
        btn_LS = new javax.swing.JRadioButton();
        btn_A = new javax.swing.JRadioButton();
        btn_B = new javax.swing.JRadioButton();
        btn_C = new javax.swing.JRadioButton();
        btn_D = new javax.swing.JRadioButton();
        jLabel3 = new javax.swing.JLabel();
        txt_nomina_sup = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        btn_guardar_sup = new javax.swing.JButton();
        btn_limpiar = new javax.swing.JButton();
        Panel_Atajos = new javax.swing.JPanel();
        txt_panel1 = new javax.swing.JLabel();
        txt_total = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel5 = new javax.swing.JPanel();
        btn1 = new javax.swing.JButton();
        txt1 = new javax.swing.JLabel();
        btn2 = new javax.swing.JButton();
        txt2 = new javax.swing.JLabel();
        txt_baja1 = new javax.swing.JLabel();
        btn_incapacidad3 = new javax.swing.JButton();
        txt_baja2 = new javax.swing.JLabel();
        btn_incapacidad4 = new javax.swing.JButton();
        txt_baja3 = new javax.swing.JLabel();
        btn_incapacidad5 = new javax.swing.JButton();
        txt_baja4 = new javax.swing.JLabel();
        btn_incapacidad6 = new javax.swing.JButton();
        Bar_Trabajador = new javax.swing.JMenuBar();
        Menu_NuevoTrabajador = new javax.swing.JMenu();
        Item_NuevoTrabajador = new javax.swing.JMenuItem();
        Menu_NuevosTrabajadores = new javax.swing.JMenu();
        Item_TrabajadoresExcel = new javax.swing.JMenuItem();
        Item_TrabajadoresExcel_NO = new javax.swing.JMenuItem();
        Item_Lista_Nuevos_Tbr = new javax.swing.JMenuItem();
        Menu_Bajas = new javax.swing.JMenu();
        Item_Lista_Bajas_Tbr = new javax.swing.JMenuItem();

        MenuEstado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconCheckx16.png"))); // NOI18N
        MenuEstado.setText("Status");

        CheckActivo.setText("Activo");
        MenuEstado.add(CheckActivo);

        CheckIncapacidad.setText("Incapacidad");
        MenuEstado.add(CheckIncapacidad);

        CheckBajaTentativa.setText("Baja Tentativa");
        MenuEstado.add(CheckBajaTentativa);

        CheckMaternidad.setText("Maternidad");
        MenuEstado.add(CheckMaternidad);

        CheckLactancia.setText("Lactancia");
        MenuEstado.add(CheckLactancia);

        CheckPromoción.setText("En Promoción");
        CheckPromoción.setActionCommand("Promoción");
        MenuEstado.add(CheckPromoción);

        CheckNoListado.setSelected(true);
        CheckNoListado.setText("No listado");
        MenuEstado.add(CheckNoListado);

        PopMenu_Trabajador.add(MenuEstado);
        PopMenu_Trabajador.add(jSeparator1);

        ItemAgregar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        ItemAgregar.setText("Agregar");
        PopMenu_Trabajador.add(ItemAgregar);

        ItemModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconEdit.png"))); // NOI18N
        ItemModificar.setText("Modificar");
        PopMenu_Trabajador.add(ItemModificar);

        ItemEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconMinus.png"))); // NOI18N
        ItemEliminar.setText("Dar de Baja");
        PopMenu_Trabajador.add(ItemEliminar);

        ItemModificar_Baja.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconEdit.png"))); // NOI18N
        ItemModificar_Baja.setText("Modificar");
        PopMenu_Baja.add(ItemModificar_Baja);

        ItemRestaurar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        ItemRestaurar.setText("Restaurar");
        PopMenu_Baja.add(ItemRestaurar);
        PopMenu_Baja.add(jSeparator2);

        ItemEliminar_Baja.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconMinus.png"))); // NOI18N
        ItemEliminar_Baja.setText("Eliminar");
        PopMenu_Baja.add(ItemEliminar_Baja);

        ItemAgregarS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        ItemAgregarS.setText("Agregar Supervisor");
        PopMenu_Supervisor.add(ItemAgregarS);

        ItemModificarS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconEdit.png"))); // NOI18N
        ItemModificarS.setText("Modificar");
        PopMenu_Supervisor.add(ItemModificarS);

        ItemEliminarS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconMinus.png"))); // NOI18N
        ItemEliminarS.setText("Eliminar");
        PopMenu_Supervisor.add(ItemEliminarS);

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Trabajadores");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setPreferredSize(new java.awt.Dimension(930, 615));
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
                .addContainerGap()
                .addComponent(label_buscar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_buscar_Tbr, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_AgregarTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_RefreshTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addComponent(ScrollPane, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 934, Short.MAX_VALUE)
        );
        Panel_TrabajadorLayout.setVerticalGroup(
            Panel_TrabajadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_TrabajadorLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Panel_TrabajadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Panel_TrabajadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(btn_AgregarTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 32, Short.MAX_VALUE)
                        .addComponent(btn_RefreshTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE))
                    .addGroup(Panel_TrabajadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(label_buscar)
                        .addComponent(txt_buscar_Tbr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 431, Short.MAX_VALUE))
        );

        ScrollPane.getAccessibleContext().setAccessibleName("");

        jTabbedPane1.addTab("Trabajadores", Panel_Trabajador);

        txt_buscar_bajas.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btn_RefreshTabla2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconRefresh.png"))); // NOI18N

        jTable_Bajas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        ScrollPane1.setViewportView(jTable_Bajas);

        label_buscar3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        label_buscar3.setText("Buscar Trabajador:");

        javax.swing.GroupLayout Panel_BajasLayout = new javax.swing.GroupLayout(Panel_Bajas);
        Panel_Bajas.setLayout(Panel_BajasLayout);
        Panel_BajasLayout.setHorizontalGroup(
            Panel_BajasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 934, Short.MAX_VALUE)
            .addGroup(Panel_BajasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(label_buscar3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_buscar_bajas, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_RefreshTabla2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        Panel_BajasLayout.setVerticalGroup(
            Panel_BajasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_BajasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Panel_BajasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Panel_BajasLayout.createSequentialGroup()
                        .addGroup(Panel_BajasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(label_buscar3)
                            .addComponent(txt_buscar_bajas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(Panel_BajasLayout.createSequentialGroup()
                        .addComponent(btn_RefreshTabla2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 425, Short.MAX_VALUE)))
                .addContainerGap())
        );

        jTabbedPane1.addTab("Bajas", Panel_Bajas);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Lista de Supervisores:"));

        jTable_Supervisores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable_Supervisores);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 281, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Supervisor:"));

        jLabel1.setText("Nombre del Supervisor:");

        jLabel4.setText("Área asignada:");

        jLabel2.setText("Propuesto de Trabajadores:");

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Turnos a su cargo:", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION));

        btn_LV.setText("Turno LV");

        btn_LS.setText("Turno LS");

        btn_A.setText("Turno A");

        btn_B.setText("Turno B");

        btn_C.setText("Turno C");

        btn_D.setText("Turno D");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btn_A)
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addComponent(btn_LV))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btn_B)
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addComponent(btn_LS))
                    .addComponent(btn_C)
                    .addComponent(btn_D))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_A)
                    .addComponent(btn_LV))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_B)
                    .addComponent(btn_LS))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_C)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_D)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        jLabel3.setText("Núm. de Nomina:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(txt_Propuesto))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3)
                            .addComponent(jLabel1)
                            .addComponent(txt_NombreSupervisor, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txt_nomina_sup, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cb_Area, javax.swing.GroupLayout.Alignment.TRAILING, 0, 290, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_nomina_sup, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NombreSupervisor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cb_Area, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_Propuesto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder("Operaciónes"));

        btn_guardar_sup.setText("Guardar");

        btn_limpiar.setText("Limpiar");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(32, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_limpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_guardar_sup, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_guardar_sup)
                .addGap(4, 4, 4)
                .addComponent(btn_limpiar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout Panel_SupervisoresLayout = new javax.swing.GroupLayout(Panel_Supervisores);
        Panel_Supervisores.setLayout(Panel_SupervisoresLayout);
        Panel_SupervisoresLayout.setHorizontalGroup(
            Panel_SupervisoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_SupervisoresLayout.createSequentialGroup()
                .addGap(120, 120, 120)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(46, 46, 46)
                .addGroup(Panel_SupervisoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(136, 136, 136))
        );
        Panel_SupervisoresLayout.setVerticalGroup(
            Panel_SupervisoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_SupervisoresLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Panel_SupervisoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(Panel_SupervisoresLayout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        jTabbedPane1.addTab("Supervisores", Panel_Supervisores);

        Panel_Atajos.setBackground(new java.awt.Color(36, 109, 45));

        txt_panel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_panel1.setForeground(new java.awt.Color(255, 255, 255));
        txt_panel1.setText("Trabajadores en Planta:");

        txt_total.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_total.setForeground(new java.awt.Color(255, 255, 255));

        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jPanel5.setBackground(new java.awt.Color(36, 109, 45));
        jPanel5.setAutoscrolls(true);

        btn1.setBackground(new java.awt.Color(255, 153, 0));

        txt1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt1.setForeground(new java.awt.Color(255, 255, 255));
        txt1.setText("En Incapacidad: ");

        btn2.setBackground(new java.awt.Color(255, 0, 0));

        txt2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt2.setForeground(new java.awt.Color(255, 255, 255));
        txt2.setText("En Baja Tentativa:");

        txt_baja1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_baja1.setForeground(new java.awt.Color(255, 255, 255));
        txt_baja1.setText("En Maternidad:");

        btn_incapacidad3.setBackground(new java.awt.Color(255, 0, 0));

        txt_baja2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_baja2.setForeground(new java.awt.Color(255, 255, 255));
        txt_baja2.setText("En Lactancia:");

        btn_incapacidad4.setBackground(new java.awt.Color(255, 0, 0));

        txt_baja3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_baja3.setForeground(new java.awt.Color(255, 255, 255));
        txt_baja3.setText("En Promoción:");

        btn_incapacidad5.setBackground(new java.awt.Color(255, 0, 0));

        txt_baja4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_baja4.setForeground(new java.awt.Color(255, 255, 255));
        txt_baja4.setText("No listado:");

        btn_incapacidad6.setBackground(new java.awt.Color(255, 0, 0));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt1)
                .addGap(18, 18, 18)
                .addComponent(btn2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt2)
                .addGap(18, 18, 18)
                .addComponent(btn_incapacidad3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_baja1)
                .addGap(18, 18, 18)
                .addComponent(btn_incapacidad4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_baja2)
                .addGap(18, 18, 18)
                .addComponent(btn_incapacidad5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_baja3)
                .addGap(18, 18, 18)
                .addComponent(btn_incapacidad6, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_baja4)
                .addContainerGap(36, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_baja4)
                    .addComponent(btn_incapacidad6, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_baja3)
                    .addComponent(btn_incapacidad5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_baja2)
                    .addComponent(btn_incapacidad4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_baja1)
                    .addComponent(btn_incapacidad3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt2)
                    .addComponent(btn2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt1)
                    .addComponent(btn1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jScrollPane2.setViewportView(jPanel5);

        javax.swing.GroupLayout Panel_AtajosLayout = new javax.swing.GroupLayout(Panel_Atajos);
        Panel_Atajos.setLayout(Panel_AtajosLayout);
        Panel_AtajosLayout.setHorizontalGroup(
            Panel_AtajosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_AtajosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txt_panel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_total, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addGap(17, 17, 17))
        );
        Panel_AtajosLayout.setVerticalGroup(
            Panel_AtajosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_AtajosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Panel_AtajosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txt_total, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txt_panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 24, Short.MAX_VALUE))
            .addComponent(jScrollPane2)
        );

        Menu_NuevoTrabajador.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        Menu_NuevoTrabajador.setText("Nuevo(s)");

        Item_NuevoTrabajador.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        Item_NuevoTrabajador.setText("Trabajador");
        Menu_NuevoTrabajador.add(Item_NuevoTrabajador);

        Menu_NuevosTrabajadores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        Menu_NuevosTrabajadores.setText("Trabajadores");

        Item_TrabajadoresExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconExcel.png"))); // NOI18N
        Item_TrabajadoresExcel.setText("Via Excel (Actualizar)");
        Menu_NuevosTrabajadores.add(Item_TrabajadoresExcel);

        Item_TrabajadoresExcel_NO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconExcel.png"))); // NOI18N
        Item_TrabajadoresExcel_NO.setText("Via Excel (No actualizar)");
        Menu_NuevosTrabajadores.add(Item_TrabajadoresExcel_NO);

        Menu_NuevoTrabajador.add(Menu_NuevosTrabajadores);

        Item_Lista_Nuevos_Tbr.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconList.png"))); // NOI18N
        Item_Lista_Nuevos_Tbr.setText("Listar Nuevos");
        Menu_NuevoTrabajador.add(Item_Lista_Nuevos_Tbr);

        Bar_Trabajador.add(Menu_NuevoTrabajador);

        Menu_Bajas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconMinus.png"))); // NOI18N
        Menu_Bajas.setText("Bajas");

        Item_Lista_Bajas_Tbr.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconList.png"))); // NOI18N
        Item_Lista_Bajas_Tbr.setText("Listar Bajas");
        Menu_Bajas.add(Item_Lista_Bajas_Tbr);

        Bar_Trabajador.add(Menu_Bajas);

        setJMenuBar(Bar_Trabajador);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
            .addComponent(Panel_Atajos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jTabbedPane1)
                .addGap(0, 0, 0)
                .addComponent(Panel_Atajos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formInternalFrameClosing(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameClosing
        x = null;
    }//GEN-LAST:event_formInternalFrameClosing


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar Bar_Trabajador;
    public javax.swing.JRadioButtonMenuItem CheckActivo;
    public javax.swing.JRadioButtonMenuItem CheckBajaTentativa;
    public javax.swing.JRadioButtonMenuItem CheckIncapacidad;
    public javax.swing.JRadioButtonMenuItem CheckLactancia;
    public javax.swing.JRadioButtonMenuItem CheckMaternidad;
    public javax.swing.JRadioButtonMenuItem CheckNoListado;
    public javax.swing.JRadioButtonMenuItem CheckPromoción;
    public javax.swing.JMenuItem ItemAgregar;
    public javax.swing.JMenuItem ItemAgregarS;
    public javax.swing.JMenuItem ItemEliminar;
    public javax.swing.JMenuItem ItemEliminarS;
    public javax.swing.JMenuItem ItemEliminar_Baja;
    public javax.swing.JMenuItem ItemModificar;
    public javax.swing.JMenuItem ItemModificarS;
    public javax.swing.JMenuItem ItemModificar_Baja;
    public javax.swing.JMenuItem ItemRestaurar;
    public javax.swing.JMenuItem Item_Lista_Bajas_Tbr;
    public javax.swing.JMenuItem Item_Lista_Nuevos_Tbr;
    public javax.swing.JMenuItem Item_NuevoTrabajador;
    public javax.swing.JMenuItem Item_TrabajadoresExcel;
    public javax.swing.JMenuItem Item_TrabajadoresExcel_NO;
    public javax.swing.JMenu MenuEstado;
    private javax.swing.JMenu Menu_Bajas;
    public javax.swing.JMenu Menu_NuevoTrabajador;
    private javax.swing.JMenu Menu_NuevosTrabajadores;
    private javax.swing.JPanel Panel_Atajos;
    public javax.swing.JPanel Panel_Bajas;
    private javax.swing.JPanel Panel_Supervisores;
    private javax.swing.JPanel Panel_Trabajador;
    public javax.swing.JPopupMenu PopMenu_Baja;
    public javax.swing.JPopupMenu PopMenu_Supervisor;
    public javax.swing.JPopupMenu PopMenu_Trabajador;
    public javax.swing.JScrollPane ScrollPane;
    public javax.swing.JScrollPane ScrollPane1;
    public javax.swing.JButton btn1;
    public javax.swing.JButton btn2;
    public javax.swing.JRadioButton btn_A;
    public javax.swing.JButton btn_AgregarTrabajador;
    public javax.swing.JRadioButton btn_B;
    public javax.swing.JRadioButton btn_C;
    public javax.swing.JRadioButton btn_D;
    public javax.swing.JRadioButton btn_LS;
    public javax.swing.JRadioButton btn_LV;
    public javax.swing.JButton btn_RefreshTabla;
    public javax.swing.JButton btn_RefreshTabla2;
    public javax.swing.JButton btn_guardar_sup;
    public javax.swing.JButton btn_incapacidad3;
    public javax.swing.JButton btn_incapacidad4;
    public javax.swing.JButton btn_incapacidad5;
    public javax.swing.JButton btn_incapacidad6;
    public javax.swing.JButton btn_limpiar;
    public javax.swing.JComboBox<String> cb_Area;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JPopupMenu.Separator jSeparator2;
    private javax.swing.JTabbedPane jTabbedPane1;
    public javax.swing.JTable jTable_Bajas;
    public javax.swing.JTable jTable_Supervisores;
    public javax.swing.JTable jTable_Trabajadores;
    private javax.swing.JLabel label_buscar;
    private javax.swing.JLabel label_buscar3;
    public javax.swing.JLabel txt1;
    public javax.swing.JLabel txt2;
    public javax.swing.JTextField txt_NombreSupervisor;
    public javax.swing.JTextField txt_Propuesto;
    public javax.swing.JLabel txt_baja1;
    public javax.swing.JLabel txt_baja2;
    public javax.swing.JLabel txt_baja3;
    public javax.swing.JLabel txt_baja4;
    public javax.swing.JTextField txt_buscar_Tbr;
    public javax.swing.JTextField txt_buscar_bajas;
    public javax.swing.JTextField txt_nomina_sup;
    private javax.swing.JLabel txt_panel1;
    public javax.swing.JLabel txt_total;
    // End of variables declaration//GEN-END:variables
}
