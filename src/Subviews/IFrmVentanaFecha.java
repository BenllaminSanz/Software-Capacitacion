package Subviews;

public class IFrmVentanaFecha extends javax.swing.JInternalFrame {

    public IFrmVentanaFecha() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txt_Descriptivo = new javax.swing.JLabel();
        dc_fecha = new com.toedter.calendar.JDateChooser();
        btn_aceptar = new javax.swing.JButton();
        dc_Mes = new com.toedter.calendar.JMonthChooser();

        setClosable(true);
        setTitle("Lista de Nuevos Trabajadores");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txt_Descriptivo.setToolTipText("");
        txt_Descriptivo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(txt_Descriptivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 350, -1));
        txt_Descriptivo.getAccessibleContext().setAccessibleName("");

        getContentPane().add(dc_fecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 300, 20));

        btn_aceptar.setText("Generar");
        getContentPane().add(btn_aceptar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 82, -1, 30));
        getContentPane().add(dc_Mes, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 40, -1, 30));

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btn_aceptar;
    public com.toedter.calendar.JMonthChooser dc_Mes;
    public com.toedter.calendar.JDateChooser dc_fecha;
    public javax.swing.JLabel txt_Descriptivo;
    // End of variables declaration//GEN-END:variables
}
