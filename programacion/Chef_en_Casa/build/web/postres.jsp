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
        <h2>Recetas de Postres</h2>
        <p>Descubre una deliciosa selección de postres que harán las delicias de todos. Desde clásicos hasta creaciones modernas, hay algo para cada gusto y ocasión.</p>
        
        <div id="success-message" class="success-message">¡Agregado al carrito con éxito!</div>
        
        <section class="recipes">
            <article class="recipe">
                <img src="img/queso.jpeg" alt="Tarta de queso">
                <h2>Tarta de queso</h2>
                <p>La tarta de queso es un postre clásico, cremoso y delicioso, perfecto para cualquier celebración o simplemente para disfrutar en casa.</p>
                <button onclick="agregarAlCarrito('Tarta de queso')" class="btn">Agregar al Carrito</button>
                
            </article>
            <article class="recipe">
                <img src="img/tiramisu.jpg" alt="Tiramisú">
                <h2>Tiramisú</h2>
                <p>El tiramisú es un postre italiano clásico, con capas de bizcocho empapadas en café y un relleno cremoso de mascarpone, todo espolvoreado con cacao.</p>
                <button onclick="agregarAlCarrito('Tiramisu')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/brownie.jpg" alt="Brownies de chocolate">
                <h2>Brownies de chocolate</h2>
                <p>Los brownies de chocolate son irresistibles con su textura densa y húmeda, perfectos para los amantes del chocolate.</p>
                <button onclick="agregarAlCarrito('Brownies de chocolate')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/mousse.jpg" alt="Mousse de limón">
                <h2>Mousse de limón</h2>
                <p>La mousse de limón es un postre ligero y refrescante, ideal para terminar una comida con un toque cítrico y suave.</p>
                <button onclick="agregarAlCarrito('Mousse de limon')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/pastel.jpg" alt="Pastel de zanahoria">
                <h2>Pastel de zanahoria</h2>
                <p>El pastel de zanahoria es un postre húmedo y especiado, con un delicioso glaseado de queso crema que lo hace irresistible.</p>
                <button onclick="agregarAlCarrito('Pastel de zanahoria')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/flan.jpg" alt="Flan de caramelo">
                <h2>Flan de caramelo</h2>
                <p>El flan de caramelo es un postre clásico, suave y cremoso, con un delicioso caramelo líquido que lo cubre.</p>
                <button onclick="agregarAlCarrito('Flan de caramelo')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/helado.jpg" alt="Helado casero">
                <h2>Helado casero</h2>
                <p>El helado casero es una delicia que puedes personalizar con tus sabores favoritos, desde vainilla hasta frutas frescas.</p>
                <button onclick="agregarAlCarrito('Helado casero')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/macarrones.jpg" alt="Macarrones franceses">
                <h2>Macarrones franceses</h2>
                <p>Los macarrones franceses son un postre elegante y colorido, con una capa crujiente por fuera y suave por dentro, rellenos de cremas variadas.</p>
                <button onclick="agregarAlCarrito('Macarrones franceses')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/pavlova.jpg" alt="Pavlova de frutas">
                <h2>Pavlova de frutas</h2>
                <p>La pavlova de frutas es un postre ligero y crujiente, con una base de merengue y una cobertura de crema batida y frutas frescas.</p>
                <button onclick="agregarAlCarrito('Pavlova de frutas')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/manzana.jpg" alt="Pastel de manzana">
                <h2>Pastel de manzana</h2>
                <p>El pastel de manzana es un clásico de la repostería, con una base crujiente y un relleno de manzanas especiadas y jugosas.</p>
                <button onclick="agregarAlCarrito('Pastel de manzana')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/trufas.jpg" alt="Trufas de chocolate">
                <h2>Trufas de chocolate</h2>
                <p>Las trufas de chocolate son pequeñas delicias que se derriten en la boca, perfectas para regalar o disfrutar en cualquier momento.</p>
                <button onclick="agregarAlCarrito('Trufas de chocolate')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/tarta.jpg" alt="Tarta de limón">
                <h2>Tarta de limón</h2>
                <p>La tarta de limón es un postre refrescante y delicioso, con una base de masa crujiente y un relleno de crema de limón.</p>
                <button onclick="agregarAlCarrito('Tarta de limon')" class="btn">Agregar al Carrito</button>
           

            </article>
        </section>
    </main>

    <footer>
        <p>&copy; 2024 Chef en Casa. Todos los derechos reservados.</p>
    </footer>
</body>
</html>
