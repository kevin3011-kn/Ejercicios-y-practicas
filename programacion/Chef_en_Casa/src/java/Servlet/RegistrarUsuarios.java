package Servlet;

import Controlador.Conexion;
import Controlador.Consultas;
import Controlador.IConexion;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "RegistrarUsuarios", urlPatterns = {"/RegistrarUsuarios"})
public class RegistrarUsuarios extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String usuario = request.getParameter("usuario");
        String contrasena = request.getParameter("contrasena");
        String email = request.getParameter("email");
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String telefono = request.getParameter("telefono");
        String fecha_nacimiento = request.getParameter("fecha_nacimiento");
        String edad = request.getParameter("edad");
        
        IConexion conexion = new Conexion();
        Consultas co = new Consultas(conexion);
        
        if (co.registrar(nombre, apellido, usuario, contrasena, email, telefono, edad, fecha_nacimiento)) {
            response.sendRedirect("index.jsp");
        } else {
            response.sendRedirect("register.jsp");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
