<%-- 
    Document   : index
    Created on : 16-sep-2010, 14:16:26
    Author     : alejo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">


<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Sumador con servlets</title>
    </head>
    <body>
        <h1>Sumador con servlets!</h1>
        <form name="frmSumador" action="SumadorServlet" method="get">
            Numero : <input type="text" name="numero1"><br>
            Numero : <input type="text" name="numero2"><br>
            <input type="submit">
        </form>
    </body>
</html>
