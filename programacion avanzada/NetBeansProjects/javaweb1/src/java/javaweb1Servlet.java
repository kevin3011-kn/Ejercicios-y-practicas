/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */


import informacion.InfoEmpresa;
import informacion.InfoPersona;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;



public class javaweb1Servlet extends HttpServlet {
   
    /** 
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        
       String nombre1=request.getParameter("numero1");
       String direccion1=request.getParameter("direccion1");	
       String barrio1=request.getParameter("barrio1");
       int documento = Integer.parseInt(request.getParameter("nit1"));
       int tel1 = Integer.parseInt(request.getParameter("tel1"));
       int tel2 = Integer.parseInt(request.getParameter("tel2"));
       int tel3 = Integer.parseInt(request.getParameter("tel3"));
       int fax1 = Integer.parseInt(request.getParameter("fax1"));
        String correo1=request.getParameter("correo1");//
       String correo2=request.getParameter("correo2");
       String pagina1=request.getParameter("pagina1");
	String pagina2=request.getParameter("pagina2");	
        String horario1=request.getParameter("horario1");
        String sector1=request.getParameter("sector1");
        String tipo1=request.getParameter("tipo1");	
        String descripcion1=request.getParameter("descripcion1");
        String servicios1=request.getParameter("servicios1");
        
        //datos persona
	String nombre2=request.getParameter("nombre2");
        String direccion2=request.getParameter("direccion2");
        String barrio2=request.getParameter("barrio2");
        int documento2 = Integer.parseInt(request.getParameter("cedula1"));
         int tel4 = Integer.parseInt(request.getParameter("tel4"));
         int celular = Integer.parseInt(request.getParameter("tel5"));
        String correo5=request.getParameter("correo5");
        String cargo1=request.getParameter("cargo1");
	
        InfoEmpresa inE = new InfoEmpresa(tel3,fax1,correo2,pagina1,pagina2,horario1,sector1,tipo1,descripcion1,servicios1,nombre1,direccion1,barrio1,documento,tel1,tel2,correo1);
	InfoPersona inP =new InfoPersona(cargo1,nombre2,direccion2,barrio2,documento2,tel4,celular,correo5);	
     
        response.setContentType("text/html;charset=UTF-8");
  
        PrintWriter out = response.getWriter();
        try {
           /* out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet SumadorServlet</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Sumador</h1>");
            out.println(s.getNumero1()+" + "+s.getNumero2()+" = "+s.getResultado());
            out.println("<p><a href='index.jsp'>regresar</a></p>");
            out.println("</body>");
            out.println("</html>");
            */
           
     out.println ("<html>");
     out.println ("<head>");
     out.println ("<link href='estilos.css' rel='stylesheet' type='text/css'>");
     out.println ("<meta http-equiv='Content-Type' content='text/html; charset=UTF-8'/>");
     
	out.println ("	<title>Documento</title>");
		
   out.println ("</head>");

       out.println ("<h1> Resumen de Registro <br> <img src='icono.JPEG' align ='center' high ='100' width='100'></h1>");
   
     out.println ("<body onload=Escribir()>");

	out.println 	("<form id='frmPersonal' method='get' action='directorio.html'>");
		out.println ("<div style='display: flex; justify-content: center;'>");
        out.println ("<table >");

		out.println ("<tr>");
		out.println 	("<td align = 'center' colspan = '11' bgcolor='a0adc9 ' >Informacion de la empresa  </td>");
		out.println ("</tr>");

		out.println ("<tr>"); 
		out.println 	("<td> Nombre de la empresa</td>");
		out.println 	("<td bgcolor='white'>");
                out.println (inE.mostrarNombre());
                        out.println ("</td>");
		out.println 	("<td></td>");
		out.println ("<td> Direccion de su negocio</td> ");
		out.println 	("<td bgcolor='white' colspan='2'>");
                out.println (inE.mostrarDireccion());
                out.println ("</td>");
                        
		out.println 	("<td> Barrio </td>");
		out.println 	("<td bgcolor='white' colspan='2'>");
                       out.println (inE.mostrarBarrio());
                       out.println ("</td>");
			out.println ("<td> NIT </td>");
			out.println ("<td bgcolor='white'>");
                        out.println (inE.mostrarDocumento());
                               out.println (" </td>");



		out.println ("</tr>");

		out.println ("<tr>");
		out.println 	("<td align = 'center' colspan ='11'  bgcolor='#a0adc9 ' >");
		out.println  ("Informacion de contacto");
		out.println 	("</td>");
		out.println ("</tr>");

		

		out.println ("<tr >");

			out.println ("<td> Telefono Fijo</td>"); 
			out.println ("<td bgcolor='white'>");
                                out.println (inE.mostrarTelefono());
                                out.println ("</td>");
			out.println ("<td></td>");

			out.println ("<td> Telefono Móvil</td> ");
			out.println ("<td bgcolor='white'>");
                        out.println (inE.mostrarCelular());
                                out.println ("</td>");
			out.println ("<td></td>");
			out.println ("<td>Otros Telefonos:</td>");
			out.println ("<td bgcolor='white'>");
                        out.println (inE.mostrarTelefono3());
                        out.println ("</td>");
			out.println ("<td></td>");
			out.println ("<td> Fax</td>"); 
			out.println ("<td bgcolor='white'>");
                        out.println (inE.mostrarFax());
                        out.println ("</td>");
			



		out.println ("</tr>");
		
		
		
		out.println ("<tr >");

		out.println 	("<td> Correo electronico</td> ");
		out.println 	("<td colspan='3' bgcolor='white'>");
                        out.println (inE.mostrarCorreo());
                        out.println ("</td>");
		out.println 	("<td></td>");
			out.println ("<td> Segundo Correo electronico </td>");
			out.println ("<td colspan='3' bgcolor='white'>");
                        out.println (inE.mostrarCorreo2());
                        out.println ("</td>");


		out.println ("</tr>");

		out.println ("<tr >");

			out.println ("<td> Pagina web</td> ");
			out.println ("<td colspan='3'  bgcolor='white'>");
                                out.println (inE.mostrarPaginaw());
                                out.println ("</td>");
			out.println ("<td></td>");
			out.println ("<td> Otras paginas Web relacionadas con su negocio</td>");
			out.println ("<td colspan='3'  bgcolor='white'>");
                        out.println (inE.mostrarPaginaw2());
                        out.println ("</td>");


		out.println ("</tr>"); 

		out.println ("<tr >");

			out.println ("<td> Horario</td> ");
			out.println ("<td bgcolor='white'>");
                        out.println (inE.mostrarhorario());
                        out.println ("</td>");
			out.println ("<td></td>");
			out.println ("<td> A que sector va dirigido </td>");
			out.println ("<td bgcolor='white'>");
                                out.println (inE.mostrarSector());
                               out.println ("</td>");
			out.println ("<td></td>");
			out.println ("<td> Que tipo de producto se va a vender</td>");
			out.println ("<td bgcolor='white'>");
                        out.println(inE.mostrarTipo());
                        out.println("</td>");
			

		out.println ("</tr>");
		out.println ("<tr>");
			out.println ("<td align = 'center' colspan ='11'  bgcolor='#a0adc9' >");
			 out.println ("Informacion de contacto de la persona a cargo ");
			out.println ("</td>");
		out.println ("</tr>");

		

		out.println ("<tr >");

			out.println ("<td> Nombre </td>");
			out.println ("<td bgcolor='white' >");
                        
                        out.println(inP.mostrarNombre());
                        out.println("</td>");
                                
			out.println ("<td> Direccion de ubicacion</td> ");
			out.println ("<td bgcolor='white'>");
                        out.println(inP.mostrarDireccion());
                        out.println("</td>");
                                
			out.println ("<td> Barrio </td>");
			out.println ("<td bgcolor='white'>");
                        out.println(inP.mostrarBarrio());
                        out.println("</td>");
			out.println ("<td> Numero de documento</td>");
			out.println ("<td bgcolor='white'>");
                        out.println(inP.mostrarDocumento());
                        out.println("</td>");
		out.println ("</tr>");
		out.println ("<tr>");

			out.println ("<td> Telefono Fijo</td> ");
			out.println ("<td bgcolor='white'>");
                        out.println(inP.mostrarTelefono());
                        out.println("</td>");
			out.println ("<td> Telefono Móvil</td> ");
			out.println ("<td bgcolor='white'>");
                        out.println(inP.mostrarCelular());
                        out.println("</td>");
			out.println ("<td>correo</td>");
			out.println ("<td bgcolor='white'>");
                        out.println(inP.mostrarCorreo());
                        out.println("</td>");
                                
		out.println ("</tr>");
		out.println ("<tr>");
			out.println ("<td> cargo</td>"); 
			out.println ("<td bgcolor='white'>");
                        out.println(inP.mostrarCargo());
                        out.println("</td>");
			
		out.println ("</tr>");

		out.println ("<tr>");
			out.println ("<td align = 'center' colspan ='11'  bgcolor='#a0adc9 ' >");
			 out.println ("Descripcion de la Empresa");
			out.println ("</td>");
		out.println ("</tr>");
		out.println ("<tr>");

			out.println ("<td> Realice una breve descripcion de su empresa</td> ");
			out.println ("<td colspan ='3' bgcolor='white'>");
                        out.println(inE.mostrarDescripcion());
                        out.println("</td>");

			out.println ("<td></td>");

			out.println ("<td> Mencione los servicios que va a brindar su empresa</td> ");
			out.println ("<td colspan ='3' bgcolor='white'>");
                        out.println(inE.mostrarServicio());
                        out.println("</td>");
	
		out.println ("</tr>");
		out.println ("<tr>"); 	
			out.println ("<td colspan='11'>");
				out.println ("<br>");
			out.println ("</td>");
		out.println ("</tr>");
		out.println ("<tr>");
			out.println ("<td bgcolor='white' colspan='5'><button class ='btn' type= 'submit'> <a href='directorio.html'>volver</a>  </button> </td>");
			out.println ("<br>");
			
		out.println ("</tr>");
	out.println ("</table>");
		
    out.println ("</body>");
out.println ("</html>");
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
