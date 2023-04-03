package Tables;

import Model.LBU;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableLBUTrabajador extends AbstractTableModel {

    private List<LBU> LBU = new ArrayList<>();
    private final String[] columnas = {"Turno", "Nómina", "Nombre"};

    public TableLBUTrabajador(List<LBU> lbu) {
        this.LBU = lbu;
    }

    @Override
    public int getRowCount() {
        return LBU.size();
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
                return LBU.get(rowIndex).getNombre_Turno();
            case 1:
                return LBU.get(rowIndex).getFolio_Trabajador();
            case 2:
                return LBU.get(rowIndex).getNombre_Trabajador();
        }
        return null;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
