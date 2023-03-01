package Tables;

import Model.Bajas;
import java.awt.event.MouseAdapter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableBajas extends AbstractTableModel {

    private List<Bajas> bajas = new ArrayList<>();
    private final String[] columnas = {"Nomina", "Nombre", "Fecha Baja", "Comentario",
        "Ingreso", "Área", "Puesto", "Turno", "Salario"};

    public TableBajas(List<Bajas> tbr) {
        this.bajas = tbr;
    }

    @Override
    public int getRowCount() {
        return bajas.size();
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
                return bajas.get(rowIndex).getFolio_Trabajador();
            case 1:
                return bajas.get(rowIndex).getNombre_Trabajador();
            case 2:
                return bajas.get(rowIndex).getFecha_Baja();
            case 3:
                return bajas.get(rowIndex).getComentario();
            case 4:
                return bajas.get(rowIndex).getFecha_Antiguedad();
            case 5:
                return bajas.get(rowIndex).getÁrea_Trabajador();
            case 6:
                return bajas.get(rowIndex).getPuesto_Trabajador();
            case 7:
                return bajas.get(rowIndex).getTurno_Trabajador();
            case 8:
                return bajas.get(rowIndex).getSalarioDiario_Trabajador();
        }
        return null;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    public String getToolTipText(int rowIndex, int columnIndex) {
        Bajas b = bajas.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return b.getFolio_Trabajador();
            case 1:
                return b.getNombre_Trabajador();
            case 2:
                return b.getFecha_Baja().toString();
            case 3:
                return b.getComentario();
            case 4:
                return b.getFecha_Antiguedad().toString();
            case 5:
                return b.getÁrea_Trabajador();
            case 6:
                return b.getPuesto_Trabajador();
            case 7:
                return b.getTurno_Trabajador();
            case 8:
                return b.getSalarioDiario_Trabajador().toString();
            default:
                return "";
        }
    }
}
