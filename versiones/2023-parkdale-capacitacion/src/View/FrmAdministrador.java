package View;

import java.awt.Image;
import java.awt.Toolkit;

public class FrmAdministrador extends javax.swing.JFrame {
    
    public FrmAdministrador() {
        initComponents();
    }
    
    //Ponemos el icono de la empresa
    @Override
    public Image getIconImage() {
        Image retValue = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource(
                "Images/IconParkdale.png"));
        return retValue;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Desktop_Administrador = new javax.swing.JDesktopPane();
        Panel_Funciones_Administrador = new javax.swing.JPanel();
        jLabel_Logo = new javax.swing.JLabel();
        Panel_Botones = new javax.swing.JPanel();
        btn_Trabajadores = new javax.swing.JButton();
        btn_LBU = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setIconImage(getIconImage());

        Desktop_Administrador.setBackground(new java.awt.Color(175, 196, 174));

        Panel_Funciones_Administrador.setBackground(new java.awt.Color(255, 255, 255));
        Panel_Funciones_Administrador.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        Panel_Funciones_Administrador.add(jLabel_Logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 200, 55));

        Panel_Botones.setBackground(new java.awt.Color(255, 255, 255));
        Panel_Botones.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btn_Trabajadores.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_Trabajadores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconWorker.png"))); // NOI18N
        btn_Trabajadores.setText("Trabajador");
        btn_Trabajadores.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 2, true));
        btn_Trabajadores.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Panel_Botones.add(btn_Trabajadores, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 15, 150, 45));

        btn_LBU.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_LBU.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/IconCotton.png"))); // NOI18N
        btn_LBU.setText("LBU Operativo");
        btn_LBU.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 2, true));
        btn_LBU.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Panel_Botones.add(btn_LBU, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 15, 150, 45));

        Panel_Funciones_Administrador.add(Panel_Botones, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 0, -1, 75));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Panel_Funciones_Administrador, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
            .addComponent(Desktop_Administrador)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Panel_Funciones_Administrador, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(Desktop_Administrador, javax.swing.GroupLayout.DEFAULT_SIZE, 525, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JDesktopPane Desktop_Administrador;
    public javax.swing.JPanel Panel_Botones;
    private javax.swing.JPanel Panel_Funciones_Administrador;
    public javax.swing.JButton btn_LBU;
    public javax.swing.JButton btn_Trabajadores;
    public javax.swing.JLabel jLabel_Logo;
    // End of variables declaration//GEN-END:variables
}
