<%-- 
    Document   : editar_contacto
    Created on : 12-dic-2011, 10:27:33
    Author     : Alejo
--%>

<%@page import="Logica.Principal"%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Editar Contacto</title>
        <script src='validar.jsp' language='JavaScript1.2'></script>
        <link href='estilos.css' rel='stylesheet' type='text/css'>
    </head>
    <body>
         <form id="frmActualizarContacto" action="ActualizarContacto" method="POST">
             <input type="hidden" id="txtId" name="txtId" value="<%= ((Principal)session.getAttribute("principal")).getId() %>">
        <table>
            <tr>
                <td>Nombre</td>
                <td><input type="text" id="txtNombre" name="txtNombre" value="<%= ((Principal)session.getAttribute("principal")).getNombre() %>"></td>
            </tr>
            <tr>
                <td>Edad</td>
                <td><input type="text" id="txtEdad" name="txtEdad" value="<%= ((Principal)session.getAttribute("principal")).getEdad() %>"></td>
            </tr>
            <tr>
                <td>Altura</td>
                <td><input type="text" id="txtAltura" name="txtAltura" value="<%= ((Principal)session.getAttribute("principal")).getAltura() %>"></td>
            </tr>
            <tr>
                <td>Peso</td>
                <td><input type="text" id="txtPeso" name="txtPeso" value="<%= ((Principal)session.getAttribute("principal")).getPeso() %>"></td>
            </tr>
            <tr>
                <td>Ingresa la cantidad de dias que va a realizar la rutina (1-7): </td>
                <td><input type="text" id="txtDias" name="txtDias" value="<%= ((Principal)session.getAttribute("principal")).getDias() %>"></td>
            </tr>
            <tr>
                <td> Seleciona que parte de tu cuerpo deseas trabajar:</td>
                <td><select id="figura" name="figura">
            <option value="<%= ((Principal)session.getAttribute("principal")).getZona() %>"> name="pecho" id="pecho">pecho</option>
            <option value="<%= ((Principal)session.getAttribute("principal")).getZona() %>"> name="espalda" id="espalda">espalda</option>
            <option value="<%= ((Principal)session.getAttribute("principal")).getZona() %>"> name="hombros" id="hombros">hombros</option>
            <option value="<%= ((Principal)session.getAttribute("principal")).getZona() %>"> name="biceps" id="biceps">biceps</option>
            <option value="<%= ((Principal)session.getAttribute("principal")).getZona() %>"> name="abdominales" id="abdominales">abdominales</option>
            <option value="<%= ((Principal)session.getAttribute("principal")).getZona() %>"> name="gluteos" id="gluteos">glúteos</option>
            </select> </td>
            </tr> 
       
            <tr>
                <td colspan="2"><input type="button" value="Aceptar" onclick="submit();"></td>
            </tr>
            
        </table>
        </form>
    </body>
</html>
