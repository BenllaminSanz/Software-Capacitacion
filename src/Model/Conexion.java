//Clase Conexion con la base de Datos en MySQL
package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    //Variables para iniciar la conexion 
    //Variables locales
    static Connection conn;
    static String bd = "sistema_capacitacion";
    static String url = "jdbc:mysql://10.102.128.63:3306/" + bd;
    static String user = "sc.admin";
    static String password = "root";

    public Connection getConnection() {
        //Intento de conexion a la base de datos
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println(e);
        }
        return conn;
    }

    public void close() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
