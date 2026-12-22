//Pantalla de manejo de los datos de los trabajadores
//sujeta a rediseño
package View;

public class FrmTrabajador extends javax.swing.JFrame {

    public FrmTrabajador() {
        initComponents();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jtfFolio = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jtfNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jtfCurp = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jtfRFC = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jdcFecha = new com.toedter.calendar.JDateChooser();
        jLabel6 = new javax.swing.JLabel();
        jtfArea = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jtfTurno = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jtfPuesto = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jtfSalario = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnBorrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCargar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jtfFolio1 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jtfNombre1 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(980, 530));
        getContentPane().setLayout(new java.awt.FlowLayout());

        jLabel1.setText("Folio");
        getContentPane().add(jLabel1);

        jtfFolio.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfFolioKeyPressed(evt);
            }
        });
        getContentPane().add(jtfFolio);

        jLabel2.setText("Nombre");
        getContentPane().add(jLabel2);
        getContentPane().add(jtfNombre);

        jLabel3.setText("Curp");
        getContentPane().add(jLabel3);
        getContentPane().add(jtfCurp);

        jLabel4.setText("RFC");
        getContentPane().add(jLabel4);
        getContentPane().add(jtfRFC);

        jLabel5.setText("Fecha");
        getContentPane().add(jLabel5);

        jdcFecha.setDateFormatString("dd/MM/yyyy");
        jdcFecha.setMaxSelectableDate(new java.util.Date(2524633260000L));
        jdcFecha.setMinSelectableDate(new java.util.Date(-2208961344000L));
        getContentPane().add(jdcFecha);

        jLabel6.setText("Area");
        getContentPane().add(jLabel6);
        getContentPane().add(jtfArea);

        jLabel8.setText("Turno");
        getContentPane().add(jLabel8);
        getContentPane().add(jtfTurno);

        jLabel9.setText("Puesto");
        getContentPane().add(jLabel9);
        getContentPane().add(jtfPuesto);

        jLabel7.setText("Salario");
        getContentPane().add(jLabel7);

        jtfSalario.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfSalarioKeyPressed(evt);
            }
        });
        getContentPane().add(jtfSalario);

        btnBuscar.setText("Buscar");
        getContentPane().add(btnBuscar);

        btnGuardar.setText("Guardar");
        getContentPane().add(btnGuardar);

        btnModificar.setText("Modificar");
        getContentPane().add(btnModificar);

        btnBorrar.setText("Borrar");
        getContentPane().add(btnBorrar);

        btnLimpiar.setText("Limpiar");
        getContentPane().add(btnLimpiar);

        btnCargar.setText("Cargar");
        getContentPane().add(btnCargar);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1);

        jtfFolio1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfFolio1KeyPressed(evt);
            }
        });
        getContentPane().add(jtfFolio1);

        jLabel10.setText("Folio");
        getContentPane().add(jLabel10);

        jLabel11.setText("Nombre");
        getContentPane().add(jLabel11);
        getContentPane().add(jtfNombre1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jtfFolioKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfFolioKeyPressed
        // TODO add your handling code here:
        char c = evt.getKeyChar();
        if (Character.isLetter(c)) {
            jtfFolio.setEditable(false);
        } else {
            jtfFolio.setEditable(true);
        }
    }//GEN-LAST:event_jtfFolioKeyPressed

    private void jtfSalarioKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfSalarioKeyPressed
        // TODO add your handling code here:
        char c = evt.getKeyChar();
        if (Character.isLetter(c)) {
            jtfSalario.setEditable(false);
        } else {
            jtfSalario.setEditable(true);
        }
    }//GEN-LAST:event_jtfSalarioKeyPressed

    private void jtfFolio1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfFolio1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtfFolio1KeyPressed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmTrabajador().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnBorrar;
    public javax.swing.JButton btnBuscar;
    public javax.swing.JButton btnCargar;
    public javax.swing.JButton btnGuardar;
    public javax.swing.JButton btnLimpiar;
    public javax.swing.JButton btnModificar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    public com.toedter.calendar.JDateChooser jdcFecha;
    public javax.swing.JTextField jtfArea;
    public javax.swing.JTextField jtfCurp;
    public javax.swing.JTextField jtfFolio;
    public javax.swing.JTextField jtfFolio1;
    public javax.swing.JTextField jtfNombre;
    public javax.swing.JTextField jtfNombre1;
    public javax.swing.JTextField jtfPuesto;
    public javax.swing.JTextField jtfRFC;
    public javax.swing.JTextField jtfSalario;
    public javax.swing.JTextField jtfTurno;
    // End of variables declaration//GEN-END:variables
}
