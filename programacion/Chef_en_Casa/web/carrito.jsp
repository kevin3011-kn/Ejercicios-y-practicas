<%@ page import="java.util.ArrayList" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ page session="true" %>
<%
    // Obtener el nombre de usuario de la sesión
    String usuario = (String) session.getAttribute("usuario");
    if (usuario == null) {
        // Manejo de sesión no iniciada
        response.sendRedirect("index.jsp");
        return;
    }
    
    if (usuario == null) {
        // Manejo de sesión no iniciada
        response.sendRedirect("index.jsp");
        return;
    }
   

    // Obtener la lista de recetas y precios del carrito desde la sesión
    ArrayList<String> carrito = (ArrayList<String>) session.getAttribute("carrito");
    ArrayList<Integer> precios = (ArrayList<Integer>) session.getAttribute("precios");

    if (carrito == null) {
        carrito = new ArrayList<>();
    }
    if (precios == null) {
        precios = new ArrayList<>();
    }

    int total = 0;
    int envio = 5000; // Costo de envío fijo
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chef en Casa - Mi Carrito</title>
    <link rel="icon" type="image/png" href="img/logo.jpeg">
    <link href="css/menu2.css" type="text/css" rel="stylesheet" />
    <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>
    <link href="css/carrito.css" rel="stylesheet" type="text/css"/>
</head>
<body>
    <header>
        <img src="img/logochef2.png" alt="Logo" class="logo">
        <nav>
            <ul>
                <li><a href="menu.jsp">Inicio</a></li>
                <li><a href="#">Recetas</a>
                    <ul>
                        <li><a href="vegana.jsp">Recetas Veganas</a></li>
                        <li><a href="vegetariana.jsp">Recetas Vegetarianas</a></li>
                        <li><a href="omnivoras.jsp">Recetas Omnívoras</a></li>
                        <li><a href="postres.jsp">Postres</a></li>
                    </ul>
                </li>
                <li><a href="perfil.jsp">Perfil</a></li>
                <li><a href="carrito.jsp"><box-icon type='solid' name='cart'></box-icon> Mi Carrito</a></li>
                <li><a href="index.jsp">Cerrar Sesión</a></li>
            </ul>
        </nav>
    </header>

    <main>
        <h2>TU CARRITO</h2>
        
        <!-- Nombre de usuario cerca del carrito -->
        <p>Bienvenido, <%= usuario %></p>
        
       
            
           
        <table>
            <thead>
                <tr>
                    <th>Receta</th>
                    <th>Precio (COP)</th>
                </tr>
            </thead>
            <tbody>
                <% for (int i = 0; i < carrito.size(); i++) { 
                    if (precios.size() > i && precios.get(i) != null) {
                        total += precios.get(i);
                %>
                    <tr>
                        <td><%= carrito.get(i) %></td>
                        <td><%= precios.get(i) %></td>
                    </tr>
                <% 
                    } else { 
                %>
                    <tr>
                        <td><%= carrito.get(i) %></td>
                        <td>Precio no disponible</td>
                    </tr>
                <% 
                    }
                } 
                %>
            </tbody>
            <tfoot>
                <tr>
                    <td><strong>Total</strong></td>
                    <td><strong><%= total %> COP + ENVÍO <%= envio %> COP</strong></td>
                </tr>
                <tr>
                    <td><strong>Total a Pagar</strong></td>
                    <td><strong><%= total + envio %> COP</strong></td>
                </tr>
            </tfoot>
        </table>
        
          
                <h1>Informacion Para el envio del Pedido</h1> 
                <br>
                <br>
             
             <form id="frmInsertarContacto" action="InsertarContacto" method="POST">
        <table>
            <tr>
                <td>Nombre de la Persona que recibira el pedido</td>
                <td ><input type="text" id="txtUsuario" name="txtUsuario"</span>
                        
                </td>
            </tr>
            <tr>
                <td>Apellido de la Persona que recibira el pedido</td>
                <td><input type="text" id="txtApellido" name="txtApellido"></td>
            </tr>
            <tr>
                <td>Ingerese la Direccion del destino</td>
                <td><input type="text" id="txtDireccion" name="txtDireccion"></td>
            </tr>
            <tr>
                <td>Numero de platos que desea</td>
                <td><input type="text" id="txtPlato" name="txtPlato"></td>
            </tr>
            <tr>
                <td>Metodo de pago (Efectivo.Tarjeta,Transferencia)</td>
                <td ><input type="text" id="txtPrecio" name="txtPrecio"></td>
            </tr>
            
            
            
        </table>
             
            <button type="submit" class="btn">Realizar Pedido</button>
        </form>
    </main>

    <footer>
        <p>&copy; 2024 Chef en Casa. Todos los derechos reservados.</p>
    </footer>
</body>
</html>
