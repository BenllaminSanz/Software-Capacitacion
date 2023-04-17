package Tables;

import Model.HistorialCurso;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableHistorialCurso extends AbstractTableModel {

    private List<HistorialCurso> certificado = new ArrayList<>();
    private final String[] columnas = 
    {"Nombre", "Fecha Inicio", "Fecha Estimada","Fecha Cierre", "Duración", "Estado"};

    public TableHistorialCurso(List<HistorialCurso> tbr) {
        this.certificado = tbr;
    }

    @Override
    public int getRowCount() {
        return certificado.size();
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
                return certificado.get(rowIndex).getNombre_Taller();
            case 1:
                return certificado.get(rowIndex).getFecha_inicio();
            case 2: 
                return certificado.get(rowIndex).getFecha_estimada();
            case 3:
                return certificado.get(rowIndex).getFecha_cierre();
            case 4:
                return certificado.get(rowIndex).getTiempo_estimado();
            case 5:
                return certificado.get(rowIndex).getStatus_curso();

        }
        return null;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
