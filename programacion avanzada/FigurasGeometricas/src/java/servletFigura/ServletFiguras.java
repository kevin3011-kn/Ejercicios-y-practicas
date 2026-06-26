/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servletFigura;

import Logica.Circulo;
import Logica.Cuadrado;
import Logica.Triangulo;
import baseDatos.Conexion;
import baseDatos.EnvioSQL;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
        

/**
 *
 * @author rodrigo
 */
@WebServlet(name = "ServletFiguras", urlPatterns = {"/ServletFiguras"})
public class ServletFiguras extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Conexion conSQL = new Conexion();
        Connection connection = conSQL.getConectarBD();
        EnvioSQL administrarBD = new EnvioSQL();


        String figura = request.getParameter("figura");
        double area = 0;
        double perimetro = 0;
        String figuraNombre = "";

        if (figura != null) {
            if (figura.equals("circulo")) {
                double radio = Double.parseDouble(request.getParameter("radio"));
                Circulo circulo = new Circulo(radio);
                area = circulo.calcularArea();
                perimetro = circulo.calcularPerimetro();
                figuraNombre = "Círculo";
            } else if (figura.equals("triangulo")) {
                double base = Double.parseDouble(request.getParameter("base"));
                double altura = Double.parseDouble(request.getParameter("altura"));
                Triangulo triangulo = new Triangulo(base, altura);
                area = triangulo.calcularArea();
                perimetro = triangulo.calcularPerimetro();
                figuraNombre = "Triángulo";
            } else if (figura.equals("cuadrado")) {
                double lado = Double.parseDouble(request.getParameter("lado"));
                Cuadrado cuadrado = new Cuadrado(lado);
                area = cuadrado.calcularArea();
                perimetro = cuadrado.calcularPerimetro();
                figuraNombre = "Cuadrado";
            } 
            
      
 }
              try {
            administrarBD.guardarUsuario(area, perimetro, figuraNombre);
        } finally {
            administrarBD.cerrarConexion();
        }


        request.getRequestDispatcher("mostrar.jsp").forward(request, response);
    }
}