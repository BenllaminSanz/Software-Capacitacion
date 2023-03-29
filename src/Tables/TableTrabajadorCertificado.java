package Tables;

import Model.Certificacion;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableTrabajadorCertificado extends AbstractTableModel {

    private List<Certificacion> cap = new ArrayList<>();
    private final String[] columnas = {"Nomina", "Nombre", "Ingreso", "Puesto",
        "En ingles", "Estado", "Entregado"};

    public TableTrabajadorCertificado(List<Certificacion> cap) {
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
                return cap.get(rowIndex).getFolio_Trabajador();
            case 1:
                return cap.get(rowIndex).getNombre_Trabajador();
            case 2:
                return cap.get(rowIndex).getFecha_Antiguedad();
            case 3:
                return cap.get(rowIndex).getNombre_Puesto();
            case 4:
                return cap.get(rowIndex).getNombre_Puesto_Ingles();
            case 5:
                return cap.get(rowIndex).getStatus_certificacion();
            case 6:
                return cap.get(rowIndex).getFecha_entrega();
        }
        return null;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
