package Tables;

import Model.Trabajador;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableAsistentesCurso extends AbstractTableModel {

    private List<Trabajador> TBR = new ArrayList<>();
    private final String[] columnas = {"Nómina", "Nombre", "Entrenamiento", "Puesto", "Turno", "Supervisor"};

    public TableAsistentesCurso(List<Trabajador> tbr) {
        this.TBR = tbr;
    }

    @Override
    public int getRowCount() {
        return TBR.size();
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
                return TBR.get(rowIndex).getFolio_Trabajador();
            case 1:
                return TBR.get(rowIndex).getNombre_Trabajador();
            case 2:
                return TBR.get(rowIndex).getTipo_entrenamiento();
            case 3:
                return TBR.get(rowIndex).getNombre_Puesto();
            case 4:
                return TBR.get(rowIndex).getNombre_Turno();
            case 5:
                return TBR.get(rowIndex).getNombre_Supervisor();
        }
        return null;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
