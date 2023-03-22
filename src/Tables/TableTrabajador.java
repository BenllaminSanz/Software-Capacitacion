//Creacion de modelo de las tabla trabajador
package Tables;

import Model.Trabajador;
import java.awt.Color;
import java.util.List;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

public class TableTrabajador extends AbstractTableModel {

    private List<Trabajador> trabajador = new ArrayList<>();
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
        }
        return null;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    public Color getRowColor(int rowIndex) {
        String status = trabajador.get(rowIndex).getStatus_Trabajador();
        switch (status) {
            case "Activo":
                return Color.GREEN;
            case "Inactivo":
                return Color.RED;
            default:
                return Color.WHITE;
        }
    }
}
