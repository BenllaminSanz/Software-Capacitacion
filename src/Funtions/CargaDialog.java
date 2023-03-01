package Funtions;

import java.awt.BorderLayout;
import java.awt.Frame;
import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import static javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE;

public class CargaDialog extends JDialog {
    private final JProgressBar progressBar;
    private final JLabel label;

    public CargaDialog(Frame parent) {
        super(parent, true); // Modal
        setTitle("Cargando archivo de trabajadores...");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        progressBar = new JProgressBar(0, 100);
        progressBar.setIndeterminate(true);

        label = new JLabel("Cargando, por favor espere...");

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.add(progressBar, BorderLayout.CENTER);
        panel.add(label, BorderLayout.PAGE_START);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        setContentPane(panel);
        pack();
        setLocationRelativeTo(parent);
    }

    public void setMensaje(String mensaje) {
        label.setText(mensaje);
    }

    public void setProgreso(int progreso) {
        if (progreso >= 0 && progreso <= 100) {
            progressBar.setIndeterminate(false);
            progressBar.setValue(progreso);
        }
    }
}
