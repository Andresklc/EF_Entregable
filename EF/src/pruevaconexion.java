import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class pruevaconexion {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/restaurante_db";
        String usr = "root";//USUARIO DE TU BD 
        String pwd = "1234567890";//CONTRASEÑA DE TU BD

        try (Connection c = DriverManager.getConnection(url, usr, pwd)) {

            System.out.println("Conexion OK: " + c.getCatalog());

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    //==========================================================
    //EL SISTEMA SE VINCULA A TU BASE DE DATOS (COLOCA LOS DAOTS ACA SI FUNCINAN)
    //==========================================================
    public String urlBD(){
        return "jdbc:mysql://localhost:3306/restaurante_db";
    }
    public String usrBD(){
        return "root";
    }
    public String pwdBD(){
        return "1234567890";
    }
    
}
