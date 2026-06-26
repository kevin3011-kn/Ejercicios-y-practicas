/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servlet;

/**
 *
 * @author KEVIN
 */
import Logica.abdominales;
import Logica.biceps;
import Logica.espalda;
import Logica.gluteos;
import Logica.hombros;
import Logica.pecho;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;





@WebServlet(name = "ServletLlegada", urlPatterns = {"/ServletLlegada"})
public class ServletLlegada extends HttpServlet {

    
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // settear parametros iniciales 
        String nombre= request.getParameter("nombre");
        String edad = request.getParameter("edad");
        String altura= request.getParameter("altura");
        String peso= request.getParameter("peso");
        String dias = request.getParameter("dias");
        
        double valoraltura = Double.parseDouble(altura);
        int valoredad = Integer.parseInt(edad);
        int valorpeso = Integer.parseInt(peso);
        int valordias = Integer.parseInt(dias);
        
        
        
    
        
        String area1 = request.getParameter("figura");
        
       int valorarea1= Integer.parseInt(area1);  
          
        if(valorarea1==1){
            
             pecho pecho = new pecho(valordias,nombre,valoredad,valoraltura,valorpeso);
       
                    response.setContentType("text/html;charset=UTF-8");
        
        
           try (PrintWriter out = response.getWriter()) {
            
      
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>RUTINA</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Informacion de la rutina </h1>");
            out.println("<br>");
            out.println("<h3>Nombre:"+pecho.getNombre()+"</h3>");
            out.println("<h3>Edad:"+ pecho.getEdad() +"</h3>");
            out.println("<h3>Altura:"+ pecho.getAltura() +"</h3>");
            out.println("<h3>Peso:"+pecho.getPeso() +"</h3>");
            out.println("<br>");
            out.println("<h2>Su indice de masa corporal es: </h2>");
            out.println("<br>");
            out.println(pecho.calcularImc(valoraltura, valorpeso));
            out.println("<br>");
            out.println("Los dias para trabajar su rutina son :");
            out.println(pecho.getRutina());
            out.println("<br>");
            out.println("<br>");
            out.println("<br>");
            switch (valordias) {
                case 1 -> out.println("Su rutina es la siguiente :"+pecho.calcularRutina1());
                case 2 -> out.println("Su rutina es la siguiente :"+pecho.calcularRutina2());
                case 3 -> out.println("Su rutina es la siguiente :"+pecho.calcularRutina3());
                case 4 -> out.println("Su rutina es la siguiente :"+pecho.calcularRutina4());
                case 5 -> out.println("Su rutina es la siguiente :"+pecho.calcularRutina5());
                case 6 -> out.println("Su rutina es la siguiente :"+pecho.calcularRutina6());
                case 7 -> out.println("Su rutina es la siguiente :"+pecho.calcularRutina7());
              
           default -> out.println("No se pudo generar la rutina por favor ingrese nuevamente");
       }
            
            out.println("<br>");
           
            out.println("<br>");
            out.println("<br>");

           
            out.println("<a href='index.html' align ='center'><button type='button' align ='center'> Volver</button>");
            out.println("</body>");
            out.println("</html>");
        }
        }if(valorarea1==2){
              
               espalda espalda = new espalda(valordias,nombre,valoredad,valoraltura,valorpeso);
        
                            response.setContentType("text/html;charset=UTF-8");
        
        
           try (PrintWriter out = response.getWriter()) {
            
      
              out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>RUTINA</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Informacion de la rutina </h1>");
            out.println("<br>");
            out.println("<h3>Nombre:"+espalda.getNombre()+"</h3>");
            out.println("<h3>Edad:"+ espalda.getEdad() +"</h3>");
            out.println("<h3>Altura:"+ espalda.getAltura() +"</h3>");
            out.println("<h3>Peso:"+espalda.getPeso() +"</h3>");
            out.println("<br>");
            out.println("<h2>Su indice de masa corporal es: </h2>");
            out.println("<br>");
            out.println(espalda.calcularImc(valoraltura, valorpeso));
            out.println("<br>");
            out.println("Los dias para trabajar su rutina son :");
            out.println(espalda.getRutina());
            out.println("<br>");
            out.println("<br>");
            out.println("<br>");
            switch (valordias) {
                case 1 -> out.println("Su rutina es la siguiente :"+espalda.calcularRutina1());
                case 2 -> out.println("Su rutina es la siguiente :"+espalda.calcularRutina2());
                case 3 -> out.println("Su rutina es la siguiente :"+espalda.calcularRutina3());
                case 4 -> out.println("Su rutina es la siguiente :"+espalda.calcularRutina4());
                case 5 -> out.println("Su rutina es la siguiente :"+espalda.calcularRutina5());
                case 6 -> out.println("Su rutina es la siguiente :"+espalda.calcularRutina6());
                case 7 -> out.println("Su rutina es la siguiente :"+espalda.calcularRutina7());
              
           default -> out.println("No se pudo generar la rutina por favor ingrese nuevamente");
       }
            
            out.println("<br>");
           
            out.println("<br>");
            out.println("<br>");

           
            out.println("<a href='index.html' align ='center'><button type='button' align ='center'> Volver</button>");
            out.println("</body>");
            out.println("</html>");
        }
        }if(valorarea1==3){
              
               hombros hombros = new hombros(valordias,nombre,valoredad,valoraltura,valorpeso);
        
                    response.setContentType("text/html;charset=UTF-8");
        
        
           try (PrintWriter out = response.getWriter()) {
            
      
              out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>RUTINA</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Informacion de la rutina </h1>");
            out.println("<br>");
            out.println("<h3>Nombre:"+hombros.getNombre()+"</h3>");
            out.println("<h3>Edad:"+ hombros.getEdad() +"</h3>");
            out.println("<h3>Altura:"+ hombros.getAltura() +"</h3>");
            out.println("<h3>Peso:"+hombros.getPeso() +"</h3>");
            out.println("<br>");
            out.println("<h2>Su indice de masa corporal es: </h2>");
            out.println("<br>");
            out.println(hombros.calcularImc(valoraltura, valorpeso));
            out.println("<br>");
            out.println("Los dias para trabajar su rutina son :");
            out.println(hombros.getRutina());
            out.println("<br>");
            out.println("<br>");
            out.println("<br>");
            switch (valordias) {
                case 1 -> out.println("Su rutina es la siguiente :"+hombros.calcularRutina1());
                case 2 -> out.println("Su rutina es la siguiente :"+hombros.calcularRutina2());
                case 3 -> out.println("Su rutina es la siguiente :"+hombros.calcularRutina3());
                case 4 -> out.println("Su rutina es la siguiente :"+hombros.calcularRutina4());
                case 5 -> out.println("Su rutina es la siguiente :"+hombros.calcularRutina5());
                case 6 -> out.println("Su rutina es la siguiente :"+hombros.calcularRutina6());
                case 7 -> out.println("Su rutina es la siguiente :"+hombros.calcularRutina7());
              
           default -> out.println("No se pudo generar la rutina por favor ingrese nuevamente");
       }
            
            out.println("<br>");
           
            out.println("<br>");
            out.println("<br>");

           
            out.println("<a href='index.html' align ='center'><button type='button' align ='center'> Volver</button>");
            out.println("</body>");
            out.println("</html>");
        }
        }if(valorarea1==4){
              
               biceps biceps = new biceps(valordias,nombre,valoredad,valoraltura,valorpeso);
        
                    response.setContentType("text/html;charset=UTF-8");
        
        
           try (PrintWriter out = response.getWriter()) {
            
          
      
              out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>RUTINA</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Informacion de la rutina </h1>");
            out.println("<br>");
            out.println("<h3>Nombre:"+biceps.getNombre()+"</h3>");
            out.println("<h3>Edad:"+ biceps.getEdad() +"</h3>");
            out.println("<h3>Altura:"+ biceps.getAltura() +"</h3>");
            out.println("<h3>Peso:"+biceps.getPeso() +"</h3>");
            out.println("<br>");
            out.println("<h2>Su indice de masa corporal es: </h2>");
            out.println("<br>");
            out.println(biceps.calcularImc(valoraltura, valorpeso));
            out.println("<br>");
            out.println("Los dias para trabajar su rutina son :");
            out.println(biceps.getRutina());
            out.println("<br>");
            out.println("<br>");
            out.println("<br>");
            switch (valordias) {
                case 1 -> out.println("Su rutina es la siguiente :"+biceps.calcularRutina1());
                case 2 -> out.println("Su rutina es la siguiente :"+biceps.calcularRutina2());
                case 3 -> out.println("Su rutina es la siguiente :"+biceps.calcularRutina3());
                case 4 -> out.println("Su rutina es la siguiente :"+biceps.calcularRutina4());
                case 5 -> out.println("Su rutina es la siguiente :"+biceps.calcularRutina5());
                case 6 -> out.println("Su rutina es la siguiente :"+biceps.calcularRutina6());
                case 7 -> out.println("Su rutina es la siguiente :"+biceps.calcularRutina7());
              
           default -> out.println("No se pudo generar la rutina por favor ingrese nuevamente");
       }
            
            out.println("<br>");
           
            out.println("<br>");
            out.println("<br>");

           
            out.println("<a href='index.html' align ='center'><button type='button' align ='center'> Volver</button>");
            out.println("</body>");
            out.println("</html>");
        }
        }if(valorarea1==5){
              
               abdominales abdominales= new abdominales(valordias,nombre,valoredad,valoraltura,valorpeso);
        
                    response.setContentType("text/html;charset=UTF-8");
        
        
           try (PrintWriter out = response.getWriter()) {
            
      
           
              out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>RUTINA</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Informacion de la rutina </h1>");
            out.println("<br>");
            out.println("<h3>Nombre:"+abdominales.getNombre()+"</h3>");
            out.println("<h3>Edad:"+ abdominales.getEdad() +"</h3>");
            out.println("<h3>Altura:"+ abdominales.getAltura() +"</h3>");
            out.println("<h3>Peso:"+abdominales.getPeso() +"</h3>");
            out.println("<br>");
            out.println("<h2>Su indice de masa corporal es: </h2>");
            out.println("<br>");
            out.println(abdominales.calcularImc(valoraltura, valorpeso));
            out.println("<br>");
            out.println("Los dias para trabajar su rutina son :");
            out.println(abdominales.getRutina());
            out.println("<br>");
            out.println("<br>");
            out.println("<br>");
            switch (valordias) {
                case 1 -> out.println("Su rutina es la siguiente :"+abdominales.calcularRutina1());
                case 2 -> out.println("Su rutina es la siguiente :"+abdominales.calcularRutina2());
                case 3 -> out.println("Su rutina es la siguiente :"+abdominales.calcularRutina3());
                case 4 -> out.println("Su rutina es la siguiente :"+abdominales.calcularRutina4());
                case 5 -> out.println("Su rutina es la siguiente :"+abdominales.calcularRutina5());
                case 6 -> out.println("Su rutina es la siguiente :"+abdominales.calcularRutina6());
                case 7 -> out.println("Su rutina es la siguiente :"+abdominales.calcularRutina7());
              
           default -> out.println("No se pudo generar la rutina por favor ingrese nuevamente");
       }
            
            out.println("<br>");
           
            out.println("<br>");
            out.println("<br>");

           
            out.println("<a href='index.html' align ='center'><button type='button' align ='center'> Volver</button>");
            out.println("</body>");
            out.println("</html>");
        }
        }if(valorarea1==6){
              
               gluteos  gluteos= new gluteos(valordias,nombre,valoredad,valoraltura,valorpeso);
        
                    response.setContentType("text/html;charset=UTF-8");
        
        
           try (PrintWriter out = response.getWriter()) {
            
              out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>RUTINA</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Informacion de la rutina </h1>");
            out.println("<br>");
            out.println("<h3>Nombre:"+gluteos.getNombre()+"</h3>");
            out.println("<h3>Edad:"+ gluteos.getEdad() +"</h3>");
            out.println("<h3>Altura:"+ gluteos.getAltura() +"</h3>");
            out.println("<h3>Peso:"+gluteos.getPeso() +"</h3>");
            out.println("<br>");
            out.println("<h2>Su indice de masa corporal es: </h2>");
            out.println("<br>");
            out.println(gluteos.calcularImc(valoraltura, valorpeso));
            out.println("<br>");
            out.println("Los dias para trabajar su rutina son :");
            out.println(gluteos.getRutina());
            out.println("<br>");
            out.println("<br>");
            out.println("<br>");
            switch (valordias) {
                case 1 -> out.println("Su rutina es la siguiente :"+gluteos.calcularRutina1());
                case 2 -> out.println("Su rutina es la siguiente :"+gluteos.calcularRutina2());
                case 3 -> out.println("Su rutina es la siguiente :"+gluteos.calcularRutina3());
                case 4 -> out.println("Su rutina es la siguiente :"+gluteos.calcularRutina4());
                case 5 -> out.println("Su rutina es la siguiente :"+gluteos.calcularRutina5());
                case 6 -> out.println("Su rutina es la siguiente :"+gluteos.calcularRutina6());
                case 7 -> out.println("Su rutina es la siguiente :"+gluteos.calcularRutina7());
              
           default -> out.println("No se pudo generar la rutina por favor ingrese nuevamente");
       }
            
            out.println("<br>");
           
            out.println("<br>");
            out.println("<br>");

           
            out.println("<a href='index.html' align ='center'><button type='button' align ='center'> Volver</button>");
            out.println("</body>");
            out.println("</html>");
        }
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

