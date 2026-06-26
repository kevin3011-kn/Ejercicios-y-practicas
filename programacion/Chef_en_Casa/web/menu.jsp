<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chef en Casa - Inicio</title>
    <link rel="icon" type="image/png" href="img/logo.jpeg">
    <link href="css/menu.css" type="text/css" rel="stylesheet" />
    <link href="css/styles.css" type="text/css" rel="stylesheet" />
    <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>
</head>
<body>
    <header>
        <img src="img/logochef2.png" alt="Logo" class="logo">
        <nav>
            <ul>
                <li><a href="menu.jsp">Inicio</a></li>
                <li><a href="#">Recetas</a>
                    <ul>
                        <li><a href="vegana.jsp">Recetas Veganas</a></li>
                        <li><a href="vegetariana.jsp">Recetas Vegetarianas</a></li>
                        <li><a href="omnivoras.jsp">Recetas Omnívoras</a></li>
                        <li><a href="postres.jsp">Postres</a></li>
                    </ul>
                </li>
                <li><a href="perfil.jsp">Perfil</a></li>
                <li><a href="carrito.jsp"><box-icon type='solid' name='cart'></box-icon> Mi Carrito</a></li>
                 <li><a href="Inicio"><box-icon type='solid' name='cart'></box-icon> Mi Pedido</a></li>
                
                <li><a href="index.jsp">Cerrar Sesión</a></li>
            </ul>
        </nav>
    </header>

    <main>
        <div class="content">
            <div class="intro">
                <h1>BIENVENIDO A CHEF EN CASA</h1>
                <p>Explora una variedad de recetas deliciosas y saludables que se adaptan a todos los gustos y dietas. Ya sea que prefieras recetas veganas, vegetarianas, omnívoras o dulces postres, ¡aquí encontrarás algo perfecto para ti!</p>
                <p>En Chef en Casa, no solo puedes descubrir nuevas recetas, sino que también puedes agregar tus favoritas a tu carrito y pedir todos los ingredientes necesarios para prepararlas en la comodidad de tu hogar. ¡Comienza a cocinar con nosotros hoy mismo!</p>
             
                <img src="img/logochef2.png" alt="Logo Grande" style="width:100%; max-width:700px;">
            </div>
            
            <div class="recipes">
                <div class="recipe">
                    <img src="img/Acelga-rellenas.png" alt="Recetas Veganas"/>
                    <h2>Recetas Veganas</h2>
                    <p>Descubre deliciosas recetas sin ingredientes de origen animal.</p>
                    <a href="vegana.jsp" class="btn">Ver más</a>
                </div>
                <div class="recipe">
                    <img src="img/vegetarianaprincipal.png" alt="Recetas Vegetarianas"/>
                    <h2>Recetas Vegetarianas</h2>
                    <p>Explora platos creativos y saludables sin carne.</p>
                    <a href="vegetariana.jsp" class="btn">Ver más</a>
                </div>
                <div class="recipe">
                    <img src="img/omnivora.png" alt="Recetas Omnívoras">
                    <h2>Recetas Omnívoras</h2>
                    <p>Disfruta de una variedad de recetas incluyen todo tipo de ingredientes.</p>
                    <a href="omnivoras.jsp" class="btn">Ver más</a>
                </div>
                <div class="recipe">
                    <img src="img/postres.png" alt="Postres">
                    <h2>Postres</h2>
                    <p>Indulge in sweet treats and decadent desserts.</p>
                    <a href="postres.jsp" class="btn">Ver más</a>
                </div>
            </div>
        </div>
    </main>

    <footer>
        <p>&copy; 2024 Chef en Casa. Todos los derechos reservados.</p>
    </footer>
</body>
</html>
