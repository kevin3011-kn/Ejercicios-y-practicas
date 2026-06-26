

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Calculadora</title>
    </head>
    <body>
        <h1>Por favor ingrese el valor de un lado del cuadrado</h1>
        <br>
     
        <form action="ServletCuadrado" method="get">
            
            <div><input name="lado1" id="lado1">  </div>   
            
            
            <input type="submit" value="Enviar">                                             
        </form>
        <center>
            <a href="index.html">
                <button type="button"> Volver</button>
            </a>
        </center>
    </body>
</html>
