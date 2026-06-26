<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Recetas</title>
    <link rel="icon" type="image/png" href="img/logo.jpeg">
    <link href="css/menu2.css" type="text/css" rel="stylesheet" />
    <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>
    <script src="js/script.js" type="text/javascript"></script>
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
                <li><a href="index.jsp">Cerrar Sesión</a></li>
            </ul>
        </nav>
    </header>

    <main>
        <h2>Recetas Veganas</h2>
        <p>Descubre una selección de recetas 100% veganas llenas de sabor y nutrición.</p>
        <div id="success-message" class="success-message">¡Agregado al carrito con éxito!</div>
        
        <section class="recipes">
            <article class="recipe">
                <img src="img/Fideos de arroz con salteado de tofu y pimiento.jpg" alt="Receta 1">
                <h2>Fideos de arroz con salteado de tofu y pimiento</h2>
                <p>Disfruta de una mezcla perfecta de fideos de arroz y tofu salteado con pimientos frescos. Un plato ligero y lleno de sabor.</p>
                <button onclick="agregarAlCarrito('Fideos de arroz con salteado de tofu y pimiento')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/2. Ensalada de quinoa, calabaza asada y granada.jpg" alt="Receta 2">
                <h2>Ensalada de quinoa, calabaza asada y granada</h2>
                <p>Una ensalada fresca y nutritiva que combina quinoa, calabaza asada y granada, perfecta para cualquier comida.</p>
                <button onclick="agregarAlCarrito('Ensalada de quinoa, calabaza asada y granada')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/Tortilla de patatas vegana.jpg" alt="Receta 3">
                <h2>Tortilla de patatas vegana</h2>
                <p>Una versión vegana de la clásica tortilla de patatas, sin renunciar al sabor y la textura tradicional.</p>
                <button onclick="agregarAlCarrito('Tortilla de patatas vegana')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/Revuelto vegano de tofu.jpg" alt="Receta 4">
                <h2>Revuelto vegano de tofu</h2>
                <p>Un delicioso revuelto de tofu que te sorprenderá con su sabor y versatilidad. Ideal para cualquier momento del día.</p>
                <button onclick="agregarAlCarrito('Revuelto vegano de tofu')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/Falafel ligero.jpg" alt="Receta 5">
                <h2>Falafel ligero</h2>
                <p>Descubre una versión más ligera y saludable del tradicional falafel, sin perder su esencia y sabor.</p>
                <button onclick="agregarAlCarrito('Falafel ligero')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/Tortilla jugosa vegana de calabacín.jpg" alt="Receta 6">
                <h2>Tortilla jugosa vegana de calabacín</h2>
                <p>Una tortilla vegana, jugosa y llena de sabor, con la frescura del calabacín como protagonista.</p>
                <button onclick="agregarAlCarrito('Tortilla jugosa vegana de calabacin')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/Mantequilla de anacardos.jpg" alt="Receta 7">
                <h2>Mantequilla de anacardos</h2>
                <p>Prepara tu propia mantequilla de anacardos en casa. Una opción saludable y deliciosa para tus desayunos y meriendas.</p>
                <button onclick="agregarAlCarrito('Mantequilla de anacardos')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/Curry de garbanzos con mango.jpg" alt="Receta 8">
                <h2>Curry de garbanzos con mango</h2>
                <p>Un curry exótico y lleno de sabor, que combina la cremosidad de los garbanzos con el toque dulce del mango.</p>
                <button onclick="agregarAlCarrito('Curry de garbanzos con mango')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/Receta de burritos vegetarianos.jpg" alt="Receta 9">
                <h2>Burritos vegetarianos</h2>
                <p>Deliciosos burritos llenos de ingredientes frescos y saludables. Perfectos para una comida rápida y nutritiva.</p>
                <button onclick="agregarAlCarrito('Burritos vegetarianos')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/Mini hamburguesas de aguacate y quinoa.jpg" alt="Receta 10">
                <h2>Mini hamburguesas de aguacate y quinoa</h2>
                <p>Pequeñas hamburguesas llenas de sabor y nutrición, combinando aguacate y quinoa en una receta irresistible.</p>
                <button onclick="agregarAlCarrito('Mini hamburguesas de aguacate y quinoa')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/Filetes de seitán en salsa de pimienta.jpg" alt="Receta 11">
                <h2>Filetes de seitán en salsa de pimienta</h2>
                <p>Sabrosos filetes de seitán acompañados de una deliciosa salsa de pimienta. Una opción gourmet y vegana.</p>
                <button onclick="agregarAlCarrito('Filetes de seitan en salsa de pimienta')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/Ensalada vegana de garbanzos tostados y col rizada kale.jpg" alt="Receta 12">
                <h2>Ensalada vegana de garbanzos tostados y col rizada kale</h2>
                <p>Una ensalada vibrante y crujiente que mezcla garbanzos tostados con la frescura de la col rizada kale.</p>
                <button onclick="agregarAlCarrito('Ensalada vegana de garbanzos tostados y col rizada kale')" class="btn">Agregar al Carrito</button>
            </article>
        </section>
    </main>

    <footer>
        <p>&copy; 2024 Chef en Casa. Todos los derechos reservados.</p>
    </footer>
</body>
</html>
