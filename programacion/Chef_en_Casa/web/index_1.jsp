

<%@page import="java.util.List"%>
<%@page import="logica.Contacto"%>
<%@page import="java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<% ResultSet contactos = (ResultSet)session.getAttribute("contactos"); %>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Pedidos</title>
        <script src='validar.jsp' language='JavaScript1.2'></script>
        <link href='diseno.css' rel='stylesheet' type='text/css'>
        <link rel="icon" type="image/png" href="img/logo.jpeg">
    <link href="css/css1.css" type="text/css" rel="stylesheet" />
    <link href="css/menu.css" type="text/css" rel="stylesheet" />
    <link href="css/styles.css" type="text/css" rel="stylesheet" />
    <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>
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
                 <li><a href="Inicio"><box-icon type='solid' name='cart'></box-icon> Mi Pedido</a></li>
                
                <li><a href="index.jsp">Cerrar Sesión</a></li>
            </ul>
        </nav>
    </header>
      <main>
          <h1>Tabla de Pedidos </h1>
        <div class="content">
            
        
        <br><!-- comment -->
        <br>
        <table>
            <tr>
                <th>codigo</th><th>Nombre</th><th>apellido</th><th>Direccion</th><th>Numero de platos</th><th>Metodo de pago</th><th>Editar</th>
            </tr>
                <% while (contactos.next()){ %>
                    <tr>
                        <td><%= contactos.getString("id") %></td>
                        <td><%= contactos.getString("usuario") %></td>
                        <td><%= contactos.getString("apellido") %></td>
                        <td><%= contactos.getString("direccion") %></td>
                        <td><%= contactos.getString("plato") %></td>
                        <td><%= contactos.getString("precio") %></td>
                        <td class="links">
                           
                            <a href="CargarContacto?op=delete&item=<%= contactos.getString("id") %>">Borrar</a>
                        </td>
                    </tr>
                <% }%>
         
            
          
                </table>
           </div>
    </main>
    </body>
</html>
