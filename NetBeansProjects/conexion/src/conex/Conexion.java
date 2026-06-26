
package conex;
        
import java.sql.*;

public class Conexion {
    
    Connection con=null;
    String usuario = "root";
    String contrasenia = "mysql";
    String bd = "agenda";
    String ip="localhost";
    String puerto="3306";
    
    String cadena = "jdbc:mysql://"+ip+":"+puerto+"/"+bd;
    
    public Connection estableceConexion(){
        try{
            Class.forName("com.mysql.jdbc.Driver");
            con=DriverManager.getConnection(cadena,usuario,contrasenia);
            System.err.println("se conecto bien ");
        }catch(Exception e){
          System.err.println("Error: "+e);
        }   
        return con;
    }
    
 
    
    public static void main(String[] args){
        
        Conexion cn = new Conexion();
        cn.estableceConexion();
    }
    
}
