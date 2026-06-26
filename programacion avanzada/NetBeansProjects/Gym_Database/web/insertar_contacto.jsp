<%-- 
    Document   : insertar_contacto
    Created on : 12-dic-2011, 9:34:56
    Author     : Alejo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Nuevo Contacto</title>
        <script src='validar.jsp' language='JavaScript1.2'></script>
        <link href='estilos.css' rel='stylesheet' type='text/css'>
    </head>
    <body>
        <form id="frmInsertarContacto" action="InsertarContacto" method="POST">
       
            <div><b>Ingresa tu nombre:</b> <input type="text" name="nombre" id="nombre"></div>
            <br>
            <div><b>Ingresa tu edad: </b>  <input type="text" name="edad" id="edad"></div>
            <br>
            <div><b>Ingresa tu altura:</b><input type="text" name="altura" id="altura"></div>
            <br>
            <div><b>Ingresa tu peso: </b>  <input type="text" name="peso" id="peso"></div>
            
            <br>
            <div><h3><b>Ingresa la cantidad de dias que va arealizar la rutina (1-7): </b></h3>
                <br>  <input type="text" name="dias" id="dias"></div>
            <br> 
            
            
            
            <br><!-- espacio -->
            
            <h3> Seleciona que parte de tu cuerpo deseas trabajar:</h3>
            
            <select id="figura" name="figura">
            <option value="1" name="pecho" id="pecho">pecho</option>
            <option value="2" name="espalda" id="espalda">espalda</option>
            <option value="3" name="hombros" id="hombros">hombros</option>
            <option value="4" name="biceps" id="biceps">biceps</option>
            <option value="5" name="abdominales" id="abdominales">abdominales</option>
            <option value="6" name="gluteos" id="gluteos">glúteos</option>
            </select>
            
            <br>
            <br>
            
                <input type="button" value="Aceptar" onclick="submit();">
            
            
       
        </form>
    </body>
</html>
