
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login</title>
    <link rel="icon" type="image/png" href="img/logo.jpeg">
    <link href="css/css1.css" type="text/css" rel="stylesheet" />
    <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>
</head>
<body>
    <img src="img/chefencasa.png" alt="Logo" class="logo">
    <img src="img/chefencasa2.png" alt="Logo" class="logo2">
    
    <div class="login-form">
        <h2> Ingresar </h2>
        <form action="principal" method="post">
            <div class="input-container">
                <i class="bx bxs-user icon"></i> 
                <input type="text" name="usuario" placeholder="Usuario" required>
            </div>
            <div class="input-container">
                <i class="bx bxs-lock-alt icon"></i> 
                <input type="password" name="contrasena" placeholder="Contrasena" required>
            </div>
            <a href="#" class="olvide-contrasena">Olvidaste la contrasena?</a>
            <button type="submit">INGRESAR</button>
        </form>
        <p class="registrarse">No eres miembro? <a href="register.jsp">Registrarse ahora</a></p>
    </div>
</body>
</html>
