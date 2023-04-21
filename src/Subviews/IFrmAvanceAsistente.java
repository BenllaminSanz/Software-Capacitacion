package Subviews;

import Model.RequerimientosCurso;
import Model.RequerimientosCursoAsistente;
import Querys.ConsultasRequerimientosCurso;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

public class IFrmAvanceAsistente extends javax.swing.JInternalFrame {

    private final RequerimientosCursoAsistente modAc;
    private final ConsultasRequerimientosCurso modC;
    private final List<RequerimientosCurso> requisitos;

    public IFrmAvanceAsistente(List<RequerimientosCurso> rq, RequerimientosCursoAsistente mod) {
        this.modAc = mod;
        this.modC = new ConsultasRequerimientosCurso();
        this.requisitos = rq;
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
        pack();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();

        setClosable(true);
        setResizable(true);

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 488, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
