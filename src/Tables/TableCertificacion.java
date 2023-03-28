package Tables;

import Model.Certificado;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableCertificacion extends AbstractTableModel{

    private List<Certificado> certificado = new ArrayList<>();
    private final String[] columnas = {"Certificados"};

    public TableCertificacion(List<Certificado> tbr) {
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
                return certificado.get(rowIndex).getNombre_certificacion();
        }
        return null;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
