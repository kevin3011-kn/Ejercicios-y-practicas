
package Controlador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;

public class Consultas extends Conexion {
    
    public boolean autenticacion(String usuario, String contrasena) {
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection con = null;
        
        try {
            String consulta = "select * from usuarios where usuario = ? and contrasena = ?";
            con = getConexion();
            pst = con.prepareStatement(consulta, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            pst.setString(1, usuario);
            pst.setString(2, contrasena);
            rs = pst.executeQuery();
            
            if (rs.absolute(1)) {
                return true;
            }
        } catch (Exception e) {
            System.err.println("Error: " + e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (Exception e) {
                System.err.println("Error: " + e);
            }
        }
        
        return false;
    }
    
    public boolean registrar(String nombre, String apellido, String usuario, String contrasena, String email, String telefono, String edad, String fecha_nacimiento) {
    PreparedStatement pst = null;
    Connection con = null;
    
    try {
        String consulta = "INSERT INTO usuarios (usuario, contrasena, email, nombre, apellido, telefono, fecha_nacimiento, edad) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        con = getConexion();
        pst = con.prepareStatement(consulta);
        pst.setString(1, usuario);
        pst.setString(2, contrasena);
        pst.setString(3, email);
        pst.setString(4, nombre);
        pst.setString(5, apellido);
        pst.setString(6, telefono);
        pst.setString(7, fecha_nacimiento);
        pst.setString(8, edad);
        
        if (pst.executeUpdate() == 1) {
            return true;
        }
    } catch (Exception e) {
        System.err.println("Error: " + e);
    } finally {
        try {
            if (pst != null) pst.close();
            if (con != null) con.close();
        } catch (Exception e) {
            System.err.println("Error: " + e);
        }
    }
    
    return false;
}

    
    
}
