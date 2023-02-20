//Clase Conexion con la base de Datos en MySQL
package Model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    //Variables para iniciar la conexion 
    //Variables locales
    //Posible cambio a un servidor de la empresa (Necesita asesoria)
    private final String Base = "treiningsystem";
    private final String URL = "jdbc:mysql://localhost:3306/"+Base;
    private final String User = "root";
    private final String Password = "root";
    private Connection con = null;
    
    public Connection getConnection(){
        //Intento de conexion a la base de datos
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, User, Password);
            System.out.println("Conexíon Existosa");
        }catch(ClassNotFoundException | SQLException e){
            System.err.println(e);
        }
        return con;
    }
}
