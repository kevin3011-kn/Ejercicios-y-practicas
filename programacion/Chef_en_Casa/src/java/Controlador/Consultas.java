package Controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Consultas implements IConsultas {
    private IConexion conexion;
    
    public Consultas(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public boolean registrar(String nombre, String apellido, String usuario, String contrasena, String email, String telefono, String edad, String fechaNacimiento) {
        PreparedStatement pst = null;
        Connection con = null;
        
        try {
            String consulta = "INSERT INTO usuarios (nombre, apellido, usuario, contrasena, email, telefono, edad, fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            con = conexion.getConexion();
            pst = con.prepareStatement(consulta);
            pst.setString(1, nombre);
            pst.setString(2, apellido);
            pst.setString(3, usuario);
            pst.setString(4, contrasena);
            pst.setString(5, email);
            pst.setString(6, telefono);
            pst.setString(7, edad);
            pst.setString(8, fechaNacimiento);
            pst.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error: " + e);
            return false;
        } finally {
            closeResources(pst, con);
        }
    }

    @Override
    public boolean autenticacion(String usuario, String contrasena) {
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection con = null;
        
        try {
            String consulta = "SELECT * FROM usuarios WHERE usuario = ? AND contrasena = ?";
            con = conexion.getConexion();
            pst = con.prepareStatement(consulta, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            pst.setString(1, usuario);
            pst.setString(2, contrasena);
            rs = pst.executeQuery();
            
            return rs.next();
        } catch (SQLException e) {
            System.err.println("Error: " + e);
            return false;
        } finally {
            closeResources(rs, pst, con);
        }
    }

    @Override
    public List<String> obtenerUsuarios() {
        List<String> usuarios = new ArrayList<>();
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection con = null;
        
        try {
            String consulta = "SELECT * FROM usuarios";
            con = conexion.getConexion();
            pst = con.prepareStatement(consulta, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            rs = pst.executeQuery();
            
            while (rs.next()) {
                usuarios.add(rs.getString("usuario"));
            }
        } catch (SQLException e) {
            System.err.println("Error: " + e);
        } finally {
            closeResources(rs, pst, con);
        }
        
        return usuarios;
    }

    @Override
    public boolean agregarFavorita(int usuarioId, String receta) {
        PreparedStatement pst = null;
        Connection con = null;
        
        try {
            String consulta = "INSERT INTO recetas_favoritas2 (usuario_id, receta) VALUES (?, ?)";
            con = conexion.getConexion();
            pst = con.prepareStatement(consulta);
            pst.setInt(1, usuarioId);
            pst.setString(2, receta);
            pst.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error: " + e);
            return false;
        } finally {
            closeResources(pst, con);
        }
    }
   public int obtenerUsuarioId(String usuario) {
    PreparedStatement pst = null;
    ResultSet rs = null;
    Connection con = null;

    try {
        String consulta = "SELECT id FROM usuarios WHERE usuario = ?";
        con = conexion.getConexion();
        pst = con.prepareStatement(consulta);
        pst.setString(1, usuario);
        rs = pst.executeQuery();

        if (rs.next()) {
            return rs.getInt("id");
        }
    } catch (SQLException e) {
        System.err.println("Error: " + e);
    } finally {
        closeResources(rs, pst, con);
    }

    return -1; // Indica que no se encontró el usuario
}



    @Override
    public List<String> obtenerFavoritas(int usuarioId) {
        List<String> favoritas = new ArrayList<>();
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection con = null;
        
        try {
            String consulta = "SELECT receta FROM recetas_favoritas2 WHERE usuario_id = ?";
            con = conexion.getConexion();
            pst = con.prepareStatement(consulta);
            pst.setInt(1, usuarioId);
            rs = pst.executeQuery();
            
            while (rs.next()) {
                favoritas.add(rs.getString("receta"));
            }
        } catch (SQLException e) {
            System.err.println("Error: " + e);
        } finally {
            closeResources(rs, pst, con);
        }
        
        return favoritas;
    }

    private void closeResources(AutoCloseable... resources) {
        for (AutoCloseable resource : resources) {
            if (resource != null) {
                try {
                    resource.close();
                } catch (Exception e) {
                    System.err.println("Error: " + e);
                }
            }
        }
    }
}
