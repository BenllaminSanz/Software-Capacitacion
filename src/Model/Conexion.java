//Clase Conexion con la base de Datos en MySQL
package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    //Variables para iniciar la conexion 
    //Variables locales
    //Posible cambio a un servidor de la empresa (Necesita asesoria)
    static String bd = "sistema_capacitacion";
    static String url = "jdbc:mysql://10.102.128.63:3306/" + bd;
    static String user = "sc.admin";
    static String pass = "root";
    private Connection con = null;

    public Connection getConnection() {
        //Intento de conexion a la base de datos
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println(e);
        }
        return con;
    }
}
