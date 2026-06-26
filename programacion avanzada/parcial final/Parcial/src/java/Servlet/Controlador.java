/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import logic.Ectomorfo;
import logic.Endomorfo;
import logic.Mesomorfo;
import logic.Persona;


public class Controlador extends HttpServlet {

    public static Persona deportista;
    public static void liskov(Persona a){
        a.rutina();
        deportista=a;
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
            if("tonificar".equals(request.getParameter("objetivo"))) {
                Ectomorfo p1 = new Ectomorfo();
                 p1.setNombre(request.getParameter("nombre") );
                 p1.setEdad(request.getParameter("edad") );
                 p1.setPeso(request.getParameter("peso") );
                 p1.setAltura(request.getParameter("altura") );
                 p1.setSexo(request.getParameter("genero") );
                 p1.setCorreo(request.getParameter("correo") );
                 p1.setTelefono(request.getParameter("telefono") );
                 p1.setProfesion(request.getParameter("profesion") );
                 liskov(p1);
            }else if("mantenimiento".equals(request.getParameter("objetivo"))){
                Mesomorfo p2 = new Mesomorfo();
                 p2.setNombre(request.getParameter("nombre") );
                 p2.setEdad(request.getParameter("edad") );
                 p2.setPeso(request.getParameter("peso") );
                 p2.setAltura(request.getParameter("altura") );
                 p2.setSexo(request.getParameter("genero") );
                 p2.setCorreo(request.getParameter("correo") );
                 p2.setTelefono(request.getParameter("telefono") );
                 p2.setProfesion(request.getParameter("profesion") );
                 liskov(p2);
            }else{
                Endomorfo p3 = new Endomorfo();
                 p3.setNombre(request.getParameter("nombre") );
                 p3.setEdad(request.getParameter("edad") );
                 p3.setPeso(request.getParameter("peso") );
                 p3.setAltura(request.getParameter("altura") );
                 p3.setSexo(request.getParameter("genero") );
                 p3.setCorreo(request.getParameter("correo") );
                 p3.setTelefono(request.getParameter("telefono") );
                 p3.setProfesion(request.getParameter("profesion") );
                 liskov(p3);
            }
        
        
        try (PrintWriter out = response.getWriter()) {

           out.println("<!DOCTYPE html>");
           out.println("<html>");
           out.println("<head>");
           out.println("<title>RUTINA DEPORTISTA</title>"); 
           out.println("<link href='Diseno2.css' rel='stylesheet' type='text/css'>");
           out.println("</head>");
           out.println("<body>");
           out.println("<h1>RUTINA DEPORTISTA</h1>"); // Añade un encabezado para la tabla
           out.println("<table border='3'>");


           out.println("<tr><td>Nombre:</td><td>" + deportista.getNombre() + "</td></tr>");
           out.println("<tr><td>Edad:</td><td>" + deportista.getEdad() + "</td></tr>");
           out.println("<tr><td>Peso:</td><td>" + deportista.getPeso() + "</td></tr>");
           out.println("<tr><td>Altura:</td><td>" + deportista.getAltura() + "</td></tr>");
           out.println("<tr><td>Sexo:</td><td>" + deportista.getSexo() + "</td></tr>");
           out.println("<tr><td>Correo:</td><td>" + deportista.getCorreo() + "</td></tr>");
           out.println("<tr><td>Teléfono:</td><td>" + deportista.getTelefono() + "</td></tr>");
           out.println("<tr><td>Profesión:</td><td>" + deportista.getProfesion() + "</td></tr>");
           out.println("<tr><td>Practica algun otro deporte:</td><td>" + request.getParameter("deporte") + "</td></tr>");
           out.println("<tr><td>Ha sido miembro de un gimnasio antes:</td><td>" + request.getParameter("miembro") + "</td></tr>");
           out.println("<tr><td>Tiene alguna enfermedad:</td><td>" + request.getParameter("enfermo") + "</td></tr>");
           out.println("<tr><td>Cual es el nivel de actividad fisica actual:</td><td>" + request.getParameter("nivel") + "</td></tr>");
           out.println("<tr><td>Toma algun medicamento:</td><td>" + request.getParameter("medicamento") + "</td></tr>");
           out.println("<tr><td>Tiene restricciones alimenticias:</td><td>" + request.getParameter("medicamento1") + "</td></tr>");
           out.println("<tr><td>Ha tenido o tiene alguna lesion muscular:</td><td>" + request.getParameter("lesion") + "</td></tr>");
           out.println("<tr><td>Se afixia con facilidad al realizar ejercicio:</td><td>" + request.getParameter("lesion1") + "</td></tr>");
           out.println("<tr><td>RUTINA:</td><td>" + deportista.getRutina() + "</td></tr>");
           out.println("</table>");
           out.println("</body>");
           out.println("</html>");

        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
