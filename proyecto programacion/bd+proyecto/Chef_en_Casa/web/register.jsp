<%-- 
    Document   : register
    Created on : May 25, 2024, 7:46:48 PM
    Author     : Nelson Molina Ramos
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrarse</title>
    
    <link href="css/css2.css" type="text/css" rel="stylesheet" />
    <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>
</head>
<script>
    funtion confirmation(){
        var respuesta = confirm("¿Deseas enviar la informacion?");
        if(respuesta==true){
            return true;
        }else{
            return false;
        }
    }
</script>
<body>
    <img src="img/chefencasa.png" alt="Logo" class="logo">
    <img src="img/chefencasa2.png" alt="Logo" class="logo2">
    
    <div class="login-form">
        <h2> Registrarse </h2>
        <form action="nuevousuario" method="post">
            <c:if test="${not empty errorMessage}">
                <p class="error-message">${errorMessage}</p><!--  -->
            </c:if>
            <div class="input-container">
                <i class="bx bxs-user icon"></i> 
                <input type="text" name="usuario" placeholder="Nombre de usuario" required>
            </div>
            <div class="input-container">
                <i class="bx bxs-lock-alt icon"></i> 
                <input type="password" name="contrasena" placeholder="Contraseña" required>
            </div>
            <div class="input-container">
                <i class="bx bxs-envelope icon"></i> 
                <input type="email" name="email" placeholder="Correo electrónico" required>
            </div>
            <div class="input-container">
                <i class="bx bxs-face icon"></i> 
                <input type="text" name="nombre" placeholder="Nombre" required>
            </div>
            <div class="input-container">
                <i class="bx bxs-face type=solid icon"></i> 
                <input type="text" name="apellido" placeholder="Apellido" required>
            </div>
            <div class="input-container">
                <i class="bx bxs-phone icon"></i> 
                <input type="tel" name="telefono" placeholder="Número de teléfono" required>
            </div>
            <div class="input-container">
                <i class="bx bxs-calendar icon"></i> 
                <input type="text" name="fecha_nacimiento" placeholder="Fecha de nacimiento (YYYY-MM-DD)" pattern="\d{4}-\d{2}-\d{2}" required>
            </div>
            <div class="input-container">
                <i class="bx bxs-happy icon"></i> 
                <input type="number" name="edad" placeholder="Edad" required>
            </div>
            <button type="submit" onclick="return confirmacion()">REGISTRARSE</button>
        </form>
        <p class="registrarse">¿Ya tienes una cuenta? <a href="index.jsp">Iniciar sesión</a></p>
    </div>
</body>
</html>
