<%-- 
    Document   : index
    Created on : 27 mar 2024, 13:13:17
    Author     : Luis Rojas
    Nombre: “Fit Sculpture” : "Escultura en forma".
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<!--
Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Html.html to edit this template
-->
<html>
    <head>
        <title>Fit Sculpture</title>
        <link rel="stylesheet" type="text/css" href="css/estilo1.css">
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
    </head>
    <body class="body2">

        <div class="container">
            <div>Bienvenid@ a tu gimnasio Fit Sculpture</div>
            <form action="MostrarDatos" method="post">
                Por favor, ingresa tu nombre: <input type="text" id="nombre" name="nombre">
                <input type="submit" value="Ingresar">
            </form>
        </div>
    </body>
</html>