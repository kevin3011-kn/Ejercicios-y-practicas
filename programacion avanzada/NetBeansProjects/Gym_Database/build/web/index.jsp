<%-- 
    Document   : index
    Created on : 10/12/2011, 06:25:32 PM
    Author     : alejandro
--%>

<%@page import="Logica.Principal"%>
<%@page import="java.util.List"%>

<%@page import="java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<% ResultSet rutinas = (ResultSet)session.getAttribute("rutinas"); %>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Agenda Gym</title>
        <script src='validar.jsp' language='JavaScript1.2'></script>
        <link href='estilos.css' rel='stylesheet' type='text/css'>
    </head>
    <body>
        <h1>base de datos Gym</h1>
        <table>
            <tr>
                <th>codigo</th><th>nombre</th><th>edad</th><th>altura</th><th>peso</th><th>dias</th><th>zona</th>
            </tr>
                <% while (rutinas.next()){ %>
                    <tr>
                        <td><%= rutinas.getString("con_id") %></td>
                        <td><%= rutinas.getString("con_nombre") %></td>
                        <td><%= rutinas.getString("con_edad") %></td>
                        <td><%= rutinas.getString("con_altura") %></td>
                        <td><%= rutinas.getString("con_peso") %></td>
                        <td><%= rutinas.getString("con_dias") %></td>
                        <td><%= rutinas.getString("con_zona") %></td>
                        <td class="links">
                            <a href="CargarContacto?op=edit&item=<%= rutinas.getString("con_id") %>">Editar</a>
                            <a href="CargarContacto?op=delete&item=<%= rutinas.getString("con_id") %>">Borrar</a>
                        </td>
                    </tr>
                <% }%>
                <tr>
                    <td colspan="5" class="links"><a href="insertar_contacto.jsp">Agregar</a></td>
            </tr>
        </table>
    </body>
</html>
