package Model;

import Funtions.DateTools;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultasSupervisor extends Conexion {

    public boolean buscar(Supervisor tbr) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConnection();

        String sql = "SELECT * FROM sistema_capacitacion.view_supervisor WHERE idSupervisor = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tbr.getId_supervisor());
            rs = ps.executeQuery();

            if (rs.next()) {
                tbr.setNombre_supervisor(rs.getString("Nombre_Supervisor"));
                tbr.setNombre_area(rs.getString("Nombre_area"));
                tbr.setNombre_turno(rs.getString("Nombre_turno"));
                System.out.println(rs.getString("NombreTurno"));
                return true;
            }
            return false;
        } catch (SQLException e) {
            System.err.println("Error en Query buscar: " + e);
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println(e);
            }
        }
    }

}
