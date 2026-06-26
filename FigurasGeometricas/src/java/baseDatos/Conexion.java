/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

/**
 *
 * @author rodrigo
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
   static Connection SQLconexion = null;
   
    
    public Conexion() {
    String nombreBD= "base";
    
    //Acceder URL
    String usuario="root";
    String pass="";
    
    //Driver
    String driver="com.mysql.jdbc.Driver";
    
    //Construir URL
    String databaseURL = "jdbc:mysql://localhost/" + nombreBD;
    
    try{
        Class.forName(driver);
        SQLconexion=DriverManager.getConnection(databaseURL,usuario,pass);      
    }catch(Exception ex) {
        ex.printStackTrace();
    }
    
}
 
  public static Connection getConectarBD() {
        return SQLconexion;
}
    
    
}

