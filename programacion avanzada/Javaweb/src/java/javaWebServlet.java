
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import Informacion.InfoPersonal;
import Informacion.InfoEmpresa;
import static java.lang.System.out;

public class javaWebServlet extends HttpServlet {
    
     /** 
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
      /*  
        InfoEmpresa e;
        e = new InfoEmpresa();
        InfoPersonal p = new InfoPersonal();
        response.setContentType("text/html;charset=UTF-8");
        
        //s.setNumero1(Integer.parseInt(request.getParameter("numero1")));
        //s.setNumero2(Integer.parseInt(request.getParameter("numero2")));
        //s.sumar();
        e.setCargo(Integer.parseInt(request.getParameter("cargo")));
        p.setDescripcion(Integer.parseInt(request.getParameter("descripcion")));
        p.setServicio(Integer.parseInt(request.getParameter("servicio")));
        */
        try (PrintWriter out = response.getWriter()) {
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet SumadorServlet</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Sumador</h1>");
          //  out.println(s.getNumero1()+" + "+s.getNumero2()+" = "+s.getResultado());
            out.println("<p><a href='index.jsp'>regresar</a></p>");
            out.println("</body>");
            out.println("</html>");
            
        } finally { 
            out.close();
        }
    } 

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /** 
     * Handles the HTTP <code>GET</code> method.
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
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

    
    
  
    
    
    
}
