package Subviews;

import Model.RequerimientosCurso;
import Model.RequerimientosCursoAsistente;
import Querys.ConsultasRequerimientosCurso;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class IFrmAvanceAsistente extends javax.swing.JInternalFrame {

    private final RequerimientosCursoAsistente modAc;
    private final ConsultasRequerimientosCurso modC;
    private final List<RequerimientosCurso> requisitos;
    ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("Images/IconParkdale.png"));

    public IFrmAvanceAsistente(List<RequerimientosCurso> rq, RequerimientosCursoAsistente mod) {
        this.modAc = mod;
        this.modC = new ConsultasRequerimientosCurso();
        this.requisitos = rq;
        this.setFrameIcon(icon);
        initComponents();
        setTitle("Requisitos del curso");

        // Crear el panel contenedor
        JPanel pnlContenedor = new JPanel();
        pnlContenedor.setLayout(new BoxLayout(pnlContenedor, BoxLayout.Y_AXIS));
//        pnlContenedor.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Crear los paneles de los requisitos
        for (RequerimientosCurso r : requisitos) {
            modAc.setIdRequerimiento(r.getIdRequerimiento());
            RequerimientoItem pnlRequisito = new RequerimientoItem(modAc);
            pnlRequisito.setLayout(new FlowLayout(FlowLayout.LEFT));
            pnlRequisito.jLabel1.setText(r.getNombre_requerimiento());
            pnlRequisito.jLabel1.setPreferredSize(new Dimension(300, 25));
            pnlRequisito.setMaximumSize(pnlRequisito.getPreferredSize());
            System.out.println(r.getIdRequerimiento());
            modAc.setIdRequerimiento(r.getIdRequerimiento());
            if (modC.estadoRequerimiento(
                    r.getIdRequerimiento(), modAc)) {
                if (mod.getFecha_entrega() == null) {
                    pnlRequisito.jRadioButton1.setSelected(false);
                } else {
                    pnlRequisito.jRadioButton1.setSelected(true);
                }
            }
            pnlContenedor.add(pnlRequisito);
        }
        // Agregar el panel contenedor al JScrollPane
        jScrollPane1.setViewportView(pnlContenedor);
        pnlContenedor.revalidate();
        pack();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();

        setClosable(true);
        setResizable(true);

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 488, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
