//Creacion de modelo de las tabla trabajador
package Tables;

import Model.Trabajador;
import java.awt.Color;
import java.awt.Component;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JComponent;
import javax.swing.JTable;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;

public class TableTrabajador extends AbstractTableModel {

    public List<Trabajador> trabajador = new ArrayList<>();
    private final String[] columnas = {"Nomina", "Nombre", "CURP", "RFC",
        "Ingreso", "Supevisor", "Área", "Turno", "Puesto", "Salario"};

    public TableTrabajador(List<Trabajador> tbr) {
        this.trabajador = tbr;
    }

    @Override
    public int getRowCount() {
        return trabajador.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int columnIndex) {
        return columnas[columnIndex];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return trabajador.get(rowIndex).getFolio_Trabajador();
            case 1:
                return trabajador.get(rowIndex).getNombre_Trabajador();
            case 2:
                return trabajador.get(rowIndex).getCURP_Trabajador();
            case 3:
                return trabajador.get(rowIndex).getRFC_Trabajador();
            case 4:
                return trabajador.get(rowIndex).getFecha_Antiguedad();
            case 5:
                return trabajador.get(rowIndex).getNombre_Supervisor();
            case 6:
                return trabajador.get(rowIndex).getNombre_Area();
            case 7:
                return trabajador.get(rowIndex).getNombre_Turno();
            case 8:
                return trabajador.get(rowIndex).getNombre_Puesto();
            case 9:
                return trabajador.get(rowIndex).getSalarioDiario_Trabajador();
            default:
                return null;
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    public TableCellRenderer getStatusRenderer() {
        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                Trabajador t = trabajador.get(row);
                String estado = t.getStatus_Trabajador();
                switch (estado) {
                    case "Activo":
                        c.setBackground(table.getBackground());
                        break;
                    case "Incapacidad":
                        c.setBackground(new Color(255, 153, 0));
                        break;
                    case "Baja Tentativa":
                        c.setBackground(Color.red);
                        break;
                    case "Maternidad":
                        c.setBackground(Color.cyan);
                        break;
                    case "Lactancia":
                        c.setBackground(Color.pink);
                        break;
                    case "Promoción":
                        c.setBackground(Color.blue);
                        break;
                    case "No listado":
                        c.setBackground(Color.gray);
                        break;
                    default:
                        c.setBackground(table.getBackground());
                        break;
                }

                if (isSelected) {
                    c.setBackground(table.getSelectionBackground());
                }

                if (c instanceof JComponent && value != null && !value.toString().isEmpty()) {
                    JComponent jc = (JComponent) c;
                    jc.setToolTipText(value.toString());
                }
                return c;
            }
        };
    }
}
