package Tables;

import Model.Capacitacion;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableCapacitacion extends AbstractTableModel {

    private List<Capacitacion> cap = new ArrayList<>();
    private final String[] columnas = {"Nombre", "Descripcion", "Tipo", "Inicio", "Estado"};

    public TableCapacitacion(List<Capacitacion> cap) {
        this.cap = cap;
    }

    @Override
    public int getRowCount() {
        return cap.size();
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
                return cap.get(rowIndex).getNombre_capacitacion();
            case 1:
                return cap.get(rowIndex).getDescripcion();
            case 2:
                return cap.get(rowIndex).getTipo();
            case 3:
                return cap.get(rowIndex).getFecha_inicio();
            case 4:
                return cap.get(rowIndex).getStutus();
        }
        return null;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
