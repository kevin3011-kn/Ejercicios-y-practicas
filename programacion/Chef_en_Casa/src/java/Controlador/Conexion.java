package Controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion implements IConexion {
    private final String USERNAME = "root";
    private final String PASSWORD = "mysql";
    private final String HOST = "localhost";
    private final String PORT = "3306";
    private final String DATABASE = "usuarios";
    private final String CLASSNAME = "com.mysql.cj.jdbc.Driver";
    private final String URL = "jdbc:mysql://"+HOST+":"+PORT+"/"+DATABASE;
    private Connection con;

    public Conexion() {
        try {
            Class.forName(CLASSNAME);
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("Error: "+e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error: "+e.getMessage());
        }
    }

    @Override
    public Connection getConexion() {
        return con;
    }

    public static void main(String[] args) {
        IConexion con = new Conexion();
    }
}
