<%-- 
    Document   : mostrar.jsp
    Created on : 22 sep. 2023, 9:51:24 p. m.
    Author     : Rodrigo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="hojaestilos.css" type="text/css" media="screen">
    <meta charset="UTF-8">
    <title>Resultado</title>
</head>
<body>
    <div id="principal">
    <div id="cabecera">
        <h1>Bienvenidos esta pagina calcula el area y perimetro de figuras geometricas</h1>
    </div>
        <div id="resultados">
    <h1>Resultado de Cálculos Geométricos</h1>
<%@ page import="Logica.Circulo"%>
<%@ page import="Logica.Cuadrado"%>
<%@ page import="Logica.Triangulo"%>
    <%
         
    String figura = request.getParameter("figura");
    double area = 0;
    double perimetro = 0;
    String figuraNombre = "";

    if (figura != null) {
        if (figura.equals("circulo")) {
            double radio = Double.parseDouble(request.getParameter("radio"));
            Circulo circulo = new Circulo(radio);
            area = circulo.calcularArea();
            perimetro = circulo.calcularPerimetro();
            figuraNombre = "Círculo";
        } else if (figura.equals("triangulo")) {
            double base = Double.parseDouble(request.getParameter("base"));
            double altura = Double.parseDouble(request.getParameter("altura"));
            Triangulo triangulo = new Triangulo(base, altura);
            area = triangulo.calcularArea();
            perimetro = triangulo.calcularPerimetro();
            figuraNombre = "Triángulo";
        } else if (figura.equals("cuadrado")) {
            double lado = Double.parseDouble(request.getParameter("lado"));
            Cuadrado cuadrado = new Cuadrado(lado);
            area = cuadrado.calcularArea();
            perimetro = cuadrado.calcularPerimetro();
            figuraNombre = "Cuadrado";
        }


    %>
    
    <p>Figura: <%=figuraNombre%></p>
    <p>Área: <%=area%></p>
    <p>
            Perímetro: <%=perimetro%>
            
            <%}  %>
    </p>

    <button id="regresar"><a href="index.html">Volver al formulario</a></button>
    
    <tr>
            <td colspan="4">
                <button onclick="mostrarUltimaFila()">Mostrar Última Fila</button>
            </td>
        </tr>
        </div>
    </div>
    <footer id="pie"><span>Diseñado por Rodrigo Alonso Figueroa Burgos</span>
        <br><span>Codigo Estudiantil: 20222020218</span>
        <br><span>Universidad Distrital Francisco José de Caldas</span>
    </footer>
</body>
</html>
