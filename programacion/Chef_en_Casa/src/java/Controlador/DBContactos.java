
package Controlador;

import java.sql.*;
import logica.Contacto;

public class DBContactos {

    DBConexion cn;
    
    public DBContactos() {
        cn = new DBConexion();
    }

    public ResultSet getContactoById(int id) throws SQLException {
        PreparedStatement pstm = cn.getConexion().prepareStatement("SELECT id, "
                + " usuario, "
                + " apellido, "
                + " direccion, "
                + " plato,"
                + " precio "
                
                + " FROM pedidos"
                + " WHERE id = ? ");
        pstm.setInt(1, id);

        ResultSet res = pstm.executeQuery();
        /*
         res.close();	
         */

        return res;
    }

    /**
     * trae todos los registros de la tabla contactos
     */
    public ResultSet getContactos() throws SQLException {
        PreparedStatement pstm = cn.getConexion().prepareStatement("SELECT id, "
                + " usuario, "
                + " apellido, "
                + " direccion, "
                + " plato,"
                + " precio "
               
                + " FROM pedidos "
                + " ORDER BY usuario, apellido ");


        ResultSet res = pstm.executeQuery();
        return res;
    }

    public void insertarContacto(Contacto c) {
        try {
            PreparedStatement pstm = cn.getConexion().prepareStatement("insert into pedidos (usuario, "
                    + " apellido,"
                    + " direccion,"
                    + " plato,"
                    + " precio)"
                    
                    + " values(?,?,?,?,?)");
            pstm.setString(1, c.getUsuario());
            pstm.setString(2, c.getApellido());
            pstm.setString(3, c.getDireccion());
            pstm.setString(4, c.getPlato());
            pstm.setString(5, c.getPrecio());
            

            pstm.executeUpdate();


        } catch (SQLException e) {
            System.out.println(e);
        }

    }

    public void actualizarContacto(Contacto c) {

        try {
            PreparedStatement pstm = cn.getConexion().prepareStatement("update contactos set usuario = ?, "
                    + " apellido = ?,"
                    + " direccion = ?,"
                    + " plato = ?,"
                    + " precio = ?,"
                   
                    + " where con_id = ?");
            pstm.setString(1, c.getUsuario());
            pstm.setString(2, c.getApellido());
            pstm.setString(3, c.getDireccion());
            pstm.setString(4, c.getPlato());
            pstm.setString(5, c.getPrecio());
           
            pstm.setInt(6, c.getId());

            pstm.executeUpdate();


        } catch (SQLException e) {
            System.out.println(e);
        }

    }

    public void borrarContacto(Contacto c) {

        try {
            PreparedStatement pstm = cn.getConexion().prepareStatement("delete from pedidos "
                    + " where id = ?");

            pstm.setInt(1, c.getId());

            pstm.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e);
        }


    }

    public String getMensaje() {
        return cn.getMensaje();
    }
}
