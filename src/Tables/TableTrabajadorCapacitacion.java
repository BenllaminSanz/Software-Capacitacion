package Tables;

import Model.Certificacion;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableTrabajadorCapacitacion extends AbstractTableModel {

    private List<Certificacion> trabajador = new ArrayList<>();
    private final String[] columnas = {"Nomina", "Nombre", "Estado", "Certificado"};

    public TableTrabajadorCapacitacion(List<Certificacion> tbr) {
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
                return trabajador.get(rowIndex).getStatus_certificacion();
            case 3:
                return trabajador.get(rowIndex).getNombre_certificacion();
        }
        return null;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
