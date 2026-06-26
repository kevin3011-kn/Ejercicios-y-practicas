/*
 * DBContactos.java
 * 
 * Created on 7/04/2008, 10:26:02 PM
 */
package datos;

import Logica.Principal;
import java.sql.*;


public class DBContactos {

    DBConexion cn;
    
    public DBContactos() {
        cn = new DBConexion();
    }

    public ResultSet getPrincipalById(int id) throws SQLException {
        PreparedStatement pstm = cn.getConexion().prepareStatement("SELECT con_id, "
                + " con_nombre, "
                + " con_edad, "
                + " con_altura, "
                + " con_peso,"
                + " con_dias, "
                + " con_zona, "
                
                + " FROM rutinas "
                + " WHERE con_id = ? ");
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
    public ResultSet getRutinas() throws SQLException {
        PreparedStatement pstm = cn.getConexion().prepareStatement("SELECT con_id, "
                + " con_nombre, "
                + " con_edad, "
                + " con_altura, "
                + " con_peso,"
                + " con_dias, "
                + " con_zona, "
                + " FROM rutinas "
                + " ORDER BY con_nombre, con_edad ");


        ResultSet res = pstm.executeQuery();
        return res;
    }

    public void insertarContacto(Principal c) {
        try {
            PreparedStatement pstm = cn.getConexion().prepareStatement("insert into rutinas (con_nombre, "
              
                + " con_edad, "
                + " con_altura, "
                + " con_peso,"
                + " con_dias, "
                + " con_zona, "
                
                + " FROM rutinas "
                    + " values(?,?,?,?,?,?)");
            pstm.setString(1, c.getNombre());
            pstm.setString(2, c.getEdad());
            pstm.setString(3, c.getAltura());
            pstm.setString(4, c.getPeso());
            pstm.setString(5, c.getDias());
            pstm.setString(6, c.getZona());
            

            pstm.executeUpdate();


        } catch (SQLException e) {
            System.out.println(e);
        }

    }

    public void actualizarContacto(Principal c) {

        try {
            PreparedStatement pstm = cn.getConexion().prepareStatement("update rutinas set con_nombre = ?, "
                    + " con_edad = ?,"
                    + " con_altura = ?,"
                    + " con_peso = ?,"
                    + " con_dias = ?,"
                    + " con_zona = ?,"
                    + " where con_id = ?");
            pstm.setString(1, c.getNombre());
            pstm.setString(2, c.getEdad());
            pstm.setString(3, c.getAltura());
            pstm.setString(4, c.getPeso());
            pstm.setString(5, c.getDias());
            pstm.setString(6, c.getZona());
            pstm.setInt(9, c.getId());

            pstm.executeUpdate();


        } catch (SQLException e) {
            System.out.println(e);
        }

    }

    public void borrarContacto(Principal c) {

        try {
            PreparedStatement pstm = cn.getConexion().prepareStatement("delete from rutinas "
                    + " where con_id = ?");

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
