

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Calculadora</title>
    </head>
    <body>
     
        <h1>Porfavor ingrese el valor de la base del triangulo y la altura</h1>
        
        <form action="ServletTriangulo" method="get">
            
        <div><input name="lado2" id="lado2" placeholder="Ingrese el valor de la base del tringulo"></div>  
        
        <div><input name="altura" id="altura" placeholder="Ingrese el valor de la altura del tringulo"></div>
        <input type="submit">
        
        </form>
        <center>
            <a href="index.html">
                <button type="button"> Volver</button>
            </a>
        </center>
    </body>
</html>
