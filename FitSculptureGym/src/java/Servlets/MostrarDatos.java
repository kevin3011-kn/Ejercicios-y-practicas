
package Servlets;

import Logica.Datos;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * @author Luis Rojas
 */
public class MostrarDatos extends HttpServlet {

    public static Datos datos;

    public static void liskov(Datos dt) {
        datos = dt;
    }

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        Datos dt = new Datos();
        dt.setNombre(request.getParameter("nombre"));

        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<link rel='stylesheet' type='text/css' href='css/estilo1.css'>");
            out.println("<title>Fit Sculpture</title>");
            out.println("<meta http-equiv='refresh' content='5;url=index2.jsp' />");
            out.println("<script>");
            out.println("var timeleft = 5;");
            out.println("var countdownTimer = setInterval(function(){");
            out.println("    document.getElementById('countdown').innerHTML = timeleft + ' segundos restantes';");
            out.println("    timeleft -= 1;");
            out.println("    if(timeleft <= 0){");
            out.println("        clearInterval(countdownTimer);");
            out.println("        document.getElementById('countdown').innerHTML = 'Redirigiendo...';");
            out.println("    }");
            out.println("}, 1000);");
            out.println("</script>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1> Hola, " + dt.getNombre() + ". ¡Es un placer que formes parte de Fit Sculpture!</h1>");
            out.println("<div id='countdown'>5 segundos restantes</div>");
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
