package View;

import javax.swing.ImageIcon;

public class IFrmCapacitaciones extends javax.swing.JInternalFrame {

    public static String x;
    ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("Images/IconParkdale.png"));
    
    public IFrmCapacitaciones() {
        initComponents();
        x = "x";
        this.setFrameIcon(icon);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PopMenu_Capacitacion = new javax.swing.JPopupMenu();
        AgregarCapacitacion = new javax.swing.JMenuItem();
        ModificarCapacitacion = new javax.swing.JMenuItem();
        ConcluirCapacitacion = new javax.swing.JMenuItem();
        EliminarCapacitacion = new javax.swing.JMenuItem();
        PopMenu_TrabajadorCapacitacion = new javax.swing.JPopupMenu();
        item_AgregarTrabajadorCapacitacion = new javax.swing.JMenuItem();
        item_EliminarTrabajadorCapacitacion = new javax.swing.JMenuItem();
        PorMenu_Certificado = new javax.swing.JPopupMenu();
        ItemAgregarCertificado = new javax.swing.JMenuItem();
        ItemModifcarCertificado = new javax.swing.JMenuItem();
        Item_EliminarCertificado = new javax.swing.JMenuItem();
        PanelsCapacitaciones = new javax.swing.JTabbedPane();
        PanelCursos = new javax.swing.JPanel();
        PanelTablaCapacitaciones = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_Capacitaciones = new javax.swing.JTable();
        PanelTablaParticipantes = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable_TrabajadoresCapacitacion = new javax.swing.JTable();
        btn_agregarArea = new javax.swing.JButton();
        btn_actTablas = new javax.swing.JButton();
        btn_agregarParticipante = new javax.swing.JButton();
        btn_actTablas2 = new javax.swing.JButton();
        PanelCertificados = new javax.swing.JPanel();
        PanelsCertificados = new javax.swing.JTabbedPane();
        PanelCertificado = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable_Certificaciones = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable_Trabajadores_Certificados = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        btn_agregarCertificado = new javax.swing.JButton();
        PanelPuesto = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cmb_AreaPuestos = new javax.swing.JComboBox<>();
        btn_filtrararea = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTable_Puestos = new javax.swing.JTable();
        jScrollPane6 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        PanelPersona = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jScrollPane7 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jScrollPane8 = new javax.swing.JScrollPane();
        jTable4 = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        AgregarCapacitacion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        AgregarCapacitacion.setText("Agregar");
        PopMenu_Capacitacion.add(AgregarCapacitacion);

        ModificarCapacitacion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconEdit.png"))); // NOI18N
        ModificarCapacitacion.setText("Modificar");
        PopMenu_Capacitacion.add(ModificarCapacitacion);

        ConcluirCapacitacion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconCheckx16.png"))); // NOI18N
        ConcluirCapacitacion.setText("Concluir Curso");
        PopMenu_Capacitacion.add(ConcluirCapacitacion);

        EliminarCapacitacion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconMinus.png"))); // NOI18N
        EliminarCapacitacion.setText("Eliminar");
        PopMenu_Capacitacion.add(EliminarCapacitacion);

        item_AgregarTrabajadorCapacitacion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        item_AgregarTrabajadorCapacitacion.setText("Agregar");
        PopMenu_TrabajadorCapacitacion.add(item_AgregarTrabajadorCapacitacion);

        item_EliminarTrabajadorCapacitacion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconMinus.png"))); // NOI18N
        item_EliminarTrabajadorCapacitacion.setText("Eliminar");
        PopMenu_TrabajadorCapacitacion.add(item_EliminarTrabajadorCapacitacion);

        ItemAgregarCertificado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconPlus.png"))); // NOI18N
        ItemAgregarCertificado.setText("Agregar Certificado");
        PorMenu_Certificado.add(ItemAgregarCertificado);

        ItemModifcarCertificado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconEdit.png"))); // NOI18N
        ItemModifcarCertificado.setText("Modificar Certificado");
        PorMenu_Certificado.add(ItemModifcarCertificado);

        Item_EliminarCertificado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconMinus.png"))); // NOI18N
        Item_EliminarCertificado.setText("Eliminar Certificado");
        PorMenu_Certificado.add(Item_EliminarCertificado);

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Capacitaciones y Certificaciones");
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

        PanelTablaCapacitaciones.setBorder(javax.swing.BorderFactory.createTitledBorder("Capacitaciónes"));

        jTable_Capacitaciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable_Capacitaciones);

        javax.swing.GroupLayout PanelTablaCapacitacionesLayout = new javax.swing.GroupLayout(PanelTablaCapacitaciones);
        PanelTablaCapacitaciones.setLayout(PanelTablaCapacitacionesLayout);
        PanelTablaCapacitacionesLayout.setHorizontalGroup(
            PanelTablaCapacitacionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 741, Short.MAX_VALUE)
        );
        PanelTablaCapacitacionesLayout.setVerticalGroup(
            PanelTablaCapacitacionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 505, Short.MAX_VALUE)
        );

        PanelTablaParticipantes.setBorder(javax.swing.BorderFactory.createTitledBorder("Participantes"));

        jTable_TrabajadoresCapacitacion.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(jTable_TrabajadoresCapacitacion);

        javax.swing.GroupLayout PanelTablaParticipantesLayout = new javax.swing.GroupLayout(PanelTablaParticipantes);
        PanelTablaParticipantes.setLayout(PanelTablaParticipantesLayout);
        PanelTablaParticipantesLayout.setHorizontalGroup(
            PanelTablaParticipantesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2)
        );
        PanelTablaParticipantesLayout.setVerticalGroup(
            PanelTablaParticipantesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2)
        );

        btn_agregarArea.setText("Agregar Curso");

        btn_actTablas.setText("Actualizar Tablas");

        btn_agregarParticipante.setText("Agregar Participantes");

        btn_actTablas2.setText("Actualizar Tablas");

        javax.swing.GroupLayout PanelCursosLayout = new javax.swing.GroupLayout(PanelCursos);
        PanelCursos.setLayout(PanelCursosLayout);
        PanelCursosLayout.setHorizontalGroup(
            PanelCursosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelCursosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelCursosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelCursosLayout.createSequentialGroup()
                        .addComponent(btn_agregarArea)
                        .addGap(516, 516, 516)
                        .addComponent(btn_actTablas, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(PanelTablaCapacitaciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelCursosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelCursosLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btn_agregarParticipante)
                        .addGap(181, 181, 181)
                        .addComponent(btn_actTablas2, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(12, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelCursosLayout.createSequentialGroup()
                        .addComponent(PanelTablaParticipantes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        PanelCursosLayout.setVerticalGroup(
            PanelCursosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelCursosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelCursosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PanelTablaCapacitaciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PanelTablaParticipantes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelCursosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_agregarArea)
                    .addComponent(btn_actTablas)
                    .addComponent(btn_agregarParticipante)
                    .addComponent(btn_actTablas2))
                .addGap(7, 7, 7))
        );

        PanelsCapacitaciones.addTab("Cursos de Capacitación", PanelCursos);

        jTable_Certificaciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane3.setViewportView(jTable_Certificaciones);

        jTable_Trabajadores_Certificados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane4.setViewportView(jTable_Trabajadores_Certificados);

        jButton1.setText("Agregar Personal Certificado");

        jButton2.setText("Actualizar Tablas");

        btn_agregarCertificado.setText("Agregar Certificado");

        javax.swing.GroupLayout PanelCertificadoLayout = new javax.swing.GroupLayout(PanelCertificado);
        PanelCertificado.setLayout(PanelCertificadoLayout);
        PanelCertificadoLayout.setHorizontalGroup(
            PanelCertificadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelCertificadoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelCertificadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_agregarCertificado))
                .addGap(18, 18, 18)
                .addGroup(PanelCertificadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 924, Short.MAX_VALUE)
                    .addGroup(PanelCertificadoLayout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2)))
                .addContainerGap())
        );
        PanelCertificadoLayout.setVerticalGroup(
            PanelCertificadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelCertificadoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelCertificadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 470, Short.MAX_VALUE)
                    .addComponent(jScrollPane3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelCertificadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(btn_agregarCertificado))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        PanelsCertificados.addTab("Por Certificado", PanelCertificado);

        jLabel1.setText("Filtrar por puesto por área:");

        btn_filtrararea.setText("Filtrar");

        jTable_Puestos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane5.setViewportView(jTable_Puestos);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane6.setViewportView(jTable2);

        javax.swing.GroupLayout PanelPuestoLayout = new javax.swing.GroupLayout(PanelPuesto);
        PanelPuesto.setLayout(PanelPuestoLayout);
        PanelPuestoLayout.setHorizontalGroup(
            PanelPuestoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelPuestoLayout.createSequentialGroup()
                .addGroup(PanelPuestoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelPuestoLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btn_filtrararea, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(PanelPuestoLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(PanelPuestoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 366, Short.MAX_VALUE)
                            .addComponent(cmb_AreaPuestos, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 851, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        PanelPuestoLayout.setVerticalGroup(
            PanelPuestoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelPuestoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelPuestoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane6)
                    .addGroup(PanelPuestoLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmb_AreaPuestos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_filtrararea)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(15, 15, 15))
        );

        PanelsCertificados.addTab("Por Puesto", PanelPuesto);

        jLabel2.setText("Buscar Trabajador:");

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane7.setViewportView(jTable3);

        jTable4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane8.setViewportView(jTable4);

        jLabel3.setText("Nombre Completo:");

        jLabel4.setText("Núm. Nomina");

        jLabel5.setText("Fecha de Ingeso");

        jLabel6.setText("Supervisor");

        jLabel7.setText("Puesto Actual");

        jLabel8.setText("Turno Actual");

        javax.swing.GroupLayout PanelPersonaLayout = new javax.swing.GroupLayout(PanelPersona);
        PanelPersona.setLayout(PanelPersonaLayout);
        PanelPersonaLayout.setHorizontalGroup(
            PanelPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelPersonaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE, 171, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(PanelPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.DEFAULT_SIZE, 1034, Short.MAX_VALUE)
                    .addGroup(PanelPersonaLayout.createSequentialGroup()
                        .addGroup(PanelPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelPersonaLayout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel7))
                            .addGroup(PanelPersonaLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel4)))
                        .addGap(154, 154, 154)
                        .addGroup(PanelPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel8))))
                .addContainerGap())
        );
        PanelPersonaLayout.setVerticalGroup(
            PanelPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelPersonaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel6)
                        .addComponent(jLabel7)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane7)
                    .addComponent(jScrollPane8))
                .addContainerGap(54, Short.MAX_VALUE))
        );

        PanelsCertificados.addTab("Por Persona", PanelPersona);

        javax.swing.GroupLayout PanelCertificadosLayout = new javax.swing.GroupLayout(PanelCertificados);
        PanelCertificados.setLayout(PanelCertificadosLayout);
        PanelCertificadosLayout.setHorizontalGroup(
            PanelCertificadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelsCertificados)
        );
        PanelCertificadosLayout.setVerticalGroup(
            PanelCertificadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelsCertificados)
        );

        PanelsCapacitaciones.addTab("Certificaciones", PanelCertificados);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelsCapacitaciones)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelsCapacitaciones, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formInternalFrameClosing(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameClosing
        x = null;
    }//GEN-LAST:event_formInternalFrameClosing


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JMenuItem AgregarCapacitacion;
    public javax.swing.JMenuItem ConcluirCapacitacion;
    public javax.swing.JMenuItem EliminarCapacitacion;
    public javax.swing.JMenuItem ItemAgregarCertificado;
    public javax.swing.JMenuItem ItemModifcarCertificado;
    public javax.swing.JMenuItem Item_EliminarCertificado;
    public javax.swing.JMenuItem ModificarCapacitacion;
    private javax.swing.JPanel PanelCertificado;
    private javax.swing.JPanel PanelCertificados;
    private javax.swing.JPanel PanelCursos;
    private javax.swing.JPanel PanelPersona;
    private javax.swing.JPanel PanelPuesto;
    private javax.swing.JPanel PanelTablaCapacitaciones;
    private javax.swing.JPanel PanelTablaParticipantes;
    private javax.swing.JTabbedPane PanelsCapacitaciones;
    private javax.swing.JTabbedPane PanelsCertificados;
    public javax.swing.JPopupMenu PopMenu_Capacitacion;
    public javax.swing.JPopupMenu PopMenu_TrabajadorCapacitacion;
    public javax.swing.JPopupMenu PorMenu_Certificado;
    public javax.swing.JButton btn_actTablas;
    public javax.swing.JButton btn_actTablas2;
    public javax.swing.JButton btn_agregarArea;
    public javax.swing.JButton btn_agregarCertificado;
    public javax.swing.JButton btn_agregarParticipante;
    public javax.swing.JButton btn_filtrararea;
    public javax.swing.JComboBox<String> cmb_AreaPuestos;
    public javax.swing.JMenuItem item_AgregarTrabajadorCapacitacion;
    public javax.swing.JMenuItem item_EliminarTrabajadorCapacitacion;
    public javax.swing.JButton jButton1;
    public javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    public javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTable jTable4;
    public javax.swing.JTable jTable_Capacitaciones;
    public javax.swing.JTable jTable_Certificaciones;
    public javax.swing.JTable jTable_Puestos;
    public javax.swing.JTable jTable_TrabajadoresCapacitacion;
    public javax.swing.JTable jTable_Trabajadores_Certificados;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
