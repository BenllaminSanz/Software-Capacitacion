//Clase Conexion con la base de Datos en MySQL
package Querys;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class Conexion {

    //Variables para iniciar la conexion 
    //Variables locales
    static Connection conn;
    static String bd = "sistema_capacitacion";
    static String url = "jdbc:mysql://10.102.128.63:3306/" + bd;
    static String user = "sc.admin";
    static String password = "root";

//    static String bd = "sistema capacitación";
//    static String url = "jdbc:mysql://localhost:3306/" + bd;
//    static String user = "root";
//    static String password = "root";
    public Connection getConnection() {
        try {
            //Intento de conexion a la base de datos
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
//            System.out.println("Conexion Exitosa");
            return conn;
        } catch (SQLException | ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al conectar con la base de Datos \n Consulte con el programador",
                    "Conexion Fallida", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE,
                    "Error en la Conexion a la base de datos: ", ex);
        }
        return null;
    }
}
