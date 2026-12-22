package Tables;

import Model.HistorialCurso;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableHistorialCursos extends AbstractTableModel {

    private List<HistorialCurso> certificado = new ArrayList<>();
    private final String[] columnas = 
    {"ID","Curso","Fecha Inicio", "Fecha Estimada","Fecha Cierre", "Estado"};

    public TableHistorialCursos(List<HistorialCurso> tbr) {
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
                return certificado.get(rowIndex).getIdHistorialCurso();
            case 1:
                return certificado.get(rowIndex).getNombre_Curso();
            case 2:
                return certificado.get(rowIndex).getFecha_inicio();
            case 3: 
                return certificado.get(rowIndex).getFecha_estimada();
            case 4:
                return certificado.get(rowIndex).getFecha_cierre();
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
