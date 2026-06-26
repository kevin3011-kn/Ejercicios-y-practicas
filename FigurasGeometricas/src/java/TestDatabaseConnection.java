/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestDatabaseConnection {
    public static void main(String[] args) {
        String jdbcUrl = "jdbc:mysql://localhost/basefiguras";  // Reemplaza "nombreBD" por el nombre de tu base de datos
        String username = "root";  // Reemplaza "tu_usuario" por tu nombre de usuario
        String password = "";  // Reemplaza "tu_contraseña" por tu contraseña
        
        try {
            // Cargar el controlador JDBC de MySQL
            Class.forName("com.mysql..jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/basefiguras", username, password);
            System.out.println("Conexión exitosa a la base de datos.");
            connection.close();  // Cierra la conexión después de probarla.
        } catch (SQLException e) {
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.err.println("Error al cargar el controlador JDBC: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
