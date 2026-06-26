<%-- 
    Document   : index
    Created on : 30/03/2024, 12:33:33 p. m.
    Author     : RONALDO
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>GYM BUFALO</title>
        <link href="Diseno.css" rel="stylesheet" type="text/css">
    </head>
    <body>
        <form enctype="multipart/form-data" id="formulario" action="Controlador" method="get">
        
        <div class="contenedor">
        <table border="2" align="center">
          <tr colspan="5"><h1>GYM BUFALO<h1></tr>
          <tr>
              <th>NOMBRE</th>
              <th>EDAD</th>
              <th>PESO KG</th>
              <th>ALTURA</th>
              <th>GENERO M/F</th>
          </tr>
          <tr>
              <td><input type="text" name="nombre" id="nombre"></td>
              <td><input type="text" name="edad" id="edad"></td>
              <td><input type="text" name="peso" id="peso"></td>
              <td><input type="text" name="altura" id="altura"></td>
              <td><input type="text" name="genero" id="genero"></td>
          </tr>
          <tr>
              <th>TELEFONO</th>
              <th colspan="2">CORREO</th>
              <th colspan="2">PROFESION</th>
          </tr>
          <tr>
              <td><input type="text" name="telefono" id="telefono"></td>
              <td colspan="2" align="center"><input type="text" name="correo" id="correo"></td>
              <td colspan="2" align="center" ><input type="text" name="profesion" id="profesion"></td>
          </tr>
          <tr>
              <th colspan="3">HAS SIDO MIEMBRO DE UN GIMNASIO ANTES SI/NO</th>
              <th colspan="2">TIENES ALGUNA ENFERMEDAD SI/NO</th>
          </tr>
          <tr>
              <td colspan="3" align="center"><input type="text" name="miembro" id="miembro"></td>
              <td colspan="2" align="center" ><input type="text" name="enfermo" id="enfermo"></td>
          </tr>
          <tr>
              <th colspan="3">CUAL ES TU NIVEL DE ACTIVIDAD FISICA ACTUAL 1-10</th>
              <td colspan="2" align="center"><input type="text" name="nivel" id="nivel"></td>
          </tr>
          <tr>
              <th colspan="3">PRACTICAS ALGUN DEPORTE SI/NO</th>
              <td colspan="2" align="center"><input type="text" name="deporte" id="deporte"></td>
          </tr>
          <tr>
              <th colspan="3">TOMAS ALGUN MEDICAMENTO SI/NO</th>
              <td colspan="2" align="center"><input type="text" name="medicamento" id="medicamento"></td>
          </tr>
          <tr>
              <th colspan="3">TIENES RESTRICCIONES ALIMENTICIAS SI/NO</th>
              <td colspan="2" align="center"><input type="text" name="medicamento1" id="medicamento1"></td>
          </tr>
          <tr>
              <th colspan="3">HA TENIDO O TIENE ALGUNA LESION MUSCULAR SI/NO</th>
              <td colspan="2" align="center"><input type="text" name="lesion" id="lesion"></td>
          </tr>
          <tr>
              <th colspan="3">SE AFIXIA CON FACILIDAD AL REALIZAR EJERCICIO SI/NO</th>
              <td colspan="2" align="center"><input type="text" name="lesion1" id="lesion1"></td>
          </tr>
          <tr>
              <th colspan="5">CUAL ES EL OBJETIVO:TONIFICAR-VOLUMEN-MANTENIMIENTO</th>
          </tr>
          <tr>
              <td colspan="5" align="center"><input type="text" name="objetivo" id="objetivo"></td>
          </tr>
          <tr>
              <th colspan="5" ><input type="submit" value="GENERAR RUTINA" ></input></th>
          </tr>
        </table>
        </form>
    </body>
</html>


