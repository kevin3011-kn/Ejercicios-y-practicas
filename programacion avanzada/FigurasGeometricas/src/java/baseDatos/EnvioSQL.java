/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author Rodrigo
 */
public class EnvioSQL {
    private final Connection connection;

    public EnvioSQL() {
        connection = Conexion.getConectarBD();
    }

    public void guardarUsuario(double area, double perimetro, String figura ) {


        try {
            String insertQuery = "INSERT INTO datos (area,perimetro,figura) VALUES (?, ?, ?)";

            PreparedStatement preparedStatement = connection.prepareStatement(insertQuery);
            preparedStatement.setDouble(1, area);
            preparedStatement.setDouble(2, perimetro);
            preparedStatement.setString(3, figura);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            // Manejo de excepciones: puedes agregar lógica adicional aquí si es necesario
        }
    }

    public void cerrarConexion() {
        // Cierra la conexión a la base de datos
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}


