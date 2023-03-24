package Tables;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JComponent;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class TrabajadorTableCellRenderer extends DefaultTableCellRenderer {

    private static final Color COLOR_PRUEBA = Color.RED;

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        // Llama al método getTableCellRendererComponent de la clase padre
        Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        // Obtiene el valor de la columna "Status" de la fila actual
        String status = table.getValueAt(row, 10).toString();

        // Establece el color de fondo de la fila según el estado del trabajador
        if (status.equalsIgnoreCase("prueba")) {
            cell.setBackground(COLOR_PRUEBA);
        }
        
        if (cell instanceof JComponent && value != null && !value.toString().isEmpty()) {
                    JComponent jc = (JComponent) cell;
                    jc.setToolTipText(value.toString());
                }

        return cell;
    }
}

