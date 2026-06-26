package Servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
@WebServlet(name = "AgregarCarrito", urlPatterns = {"/AgregarCarrito"})
public class AgregarCarrito extends HttpServlet {

    private static final Map<String, Integer> preciosRecetas = new HashMap<>();

    static {
        preciosRecetas.put("Fideos de arroz con salteado de tofu y pimiento", 20000);
        preciosRecetas.put("Ensalada de quinoa, calabaza asada y granada", 15000);
        preciosRecetas.put("Tortilla de patatas vegana", 10000);
        preciosRecetas.put("Revuelto vegano de tofu", 25000);
        preciosRecetas.put("Falafel ligero", 12000);
        preciosRecetas.put("Tortilla jugosa vegana de calabacin", 15000);
        preciosRecetas.put("Mantequilla de anacardos", 20000);
        preciosRecetas.put("Curry de garbanzos con mango", 30000);
        preciosRecetas.put("Burritos vegetarianos", 30000);
        preciosRecetas.put("Mini hamburguesas de aguacate y quinoa", 30000);
        preciosRecetas.put("Filetes de seitan en salsa de pimienta", 35000);
        preciosRecetas.put("Ensalada vegana de garbanzos tostados y col rizada kale", 22000);
        preciosRecetas.put("Berenjenas rellenas de arroz", 22000);
        preciosRecetas.put("Arepas vegetarianas", 25000);
        preciosRecetas.put("Hamburguesa vegetal", 32000);
        preciosRecetas.put("Pasta integral con verduras", 20000);
        preciosRecetas.put("Crema de calabaza con manzana", 20000);
        preciosRecetas.put("Guiso de alcachofas", 15000);
        preciosRecetas.put("Lentejas vegetales", 20000);
        preciosRecetas.put("Coca de verduras", 18000);
        preciosRecetas.put("Arroz con setas", 25000);
        preciosRecetas.put("Lasana de calabacin con queso", 22000);
        preciosRecetas.put("Rollitos de calabacin rellenos de verduras", 26000);
        preciosRecetas.put("Albondigas de lentejas", 32000);
        preciosRecetas.put("Lasana de carne", 35000);
        preciosRecetas.put("Paella de pollo y mariscos", 42000);
        preciosRecetas.put("Risotto de mariscos", 55000);
        preciosRecetas.put("Pizza margarita", 55000);
        preciosRecetas.put("Hamburguesa clasica", 20000);
        preciosRecetas.put("Cordero al romero", 40000);
        preciosRecetas.put("Tacos de carne", 30000);
        preciosRecetas.put("Espaguetis a la bolonesa", 32000);
        preciosRecetas.put("Salmon a la parrilla", 32000);
        preciosRecetas.put("Ensalada César con pollo", 20000);
        preciosRecetas.put("Lomo de cerdo a la miel", 35000);
        preciosRecetas.put("Pollo al horno", 30000);
        preciosRecetas.put("Tarta de limon", 23000);
        preciosRecetas.put("Trufas de chocolate", 9000);
        preciosRecetas.put("Pastel de manzana", 30000);
        preciosRecetas.put("Pavlova de frutas", 10000);
        preciosRecetas.put("Macarrones franceses", 20000);
        preciosRecetas.put("Helado casero", 20000);
        preciosRecetas.put("Flan de caramelo", 18000);
        preciosRecetas.put("Pastel de zanahoria", 35000);
        preciosRecetas.put("Mousse de limon", 30000);
        preciosRecetas.put("Brownies de chocolate", 20000);
        preciosRecetas.put("Tiramisu", 15000);
        preciosRecetas.put("Tarta de queso", 10000);
        //precios y recetas
    }

   protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String receta = request.getParameter("receta");

        HttpSession session = request.getSession();

        // Obtener o crear la lista de recetas en el carrito
        ArrayList<String> carrito = (ArrayList<String>) session.getAttribute("carrito");
        if (carrito == null) {
            carrito = new ArrayList<>();
            session.setAttribute("carrito", carrito);
        }

        // Obtener o crear la lista de precios en el carrito
        ArrayList<Integer> precios = (ArrayList<Integer>) session.getAttribute("precios");
        if (precios == null) {
            precios = new ArrayList<>();
            session.setAttribute("precios", precios);
        }

        // Agregar la receta y su precio al carrito
        if (receta != null && preciosRecetas.containsKey(receta)) {
            carrito.add(receta);
            precios.add(preciosRecetas.get(receta));
        }

        // Enviar respuesta de éxito
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write("{\"status\":\"success\"}");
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