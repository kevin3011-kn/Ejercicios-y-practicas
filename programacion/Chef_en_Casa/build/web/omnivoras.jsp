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
        <h2>Recetas Omnívoras</h2>
        <p>Explora una variedad de recetas omnívoras que combinan lo mejor de la carne y los vegetales, ideales para una dieta balanceada y deliciosa.</p>
        <div id="success-message" class="success-message">¡Agregado al carrito con éxito!</div>
        <section class="recipes">
            <article class="recipe">
                <img src="img/pollo.jpg" alt="Pollo al horno">
                <h2>Pollo al horno</h2>
                <p>El pollo al horno es una receta clásica y deliciosa, perfecta para cualquier ocasión. Con un toque de hierbas y especias, se convierte en un plato jugoso y sabroso.</p>
                <button onclick="agregarAlCarrito('Pollo al horno')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/miel.jpg" alt="Lomo de cerdo a la miel">
                <h2>Lomo de cerdo a la miel</h2>
                <p>Este lomo de cerdo a la miel es una mezcla perfecta de sabores dulces y salados, creando un plato principal delicioso y atractivo para cualquier comida familiar.</p>
                <button onclick="agregarAlCarrito('Lomo de cerdo a la miel')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/cesar.jpg" alt="Ensalada César con pollo">
                <h2>Ensalada César con pollo</h2>
                <p>Una ensalada César clásica mejorada con tiras de pollo a la parrilla, crutones crujientes y un aderezo cremoso que la convierte en una opción deliciosa y saludable.</p>
                <button onclick="agregarAlCarrito('Ensalada César con pollo')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/salmon.jpg" alt="Salmón a la parrilla">
                <h2>Salmón a la parrilla</h2>
                <p>El salmón a la parrilla es una opción saludable y deliciosa, perfecto para una cena ligera. Acompañado de una salsa de limón y eneldo, resalta su sabor natural.</p>
                <button onclick="agregarAlCarrito('Salmon a la parrilla')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/espagueti2.jpg" alt="Espaguetis a la boloñesa">
                <h2>Espaguetis a la boloñesa</h2>
                <p>Los espaguetis a la boloñesa son un clásico de la cocina italiana, con una salsa rica en carne y tomate que se mezcla perfectamente con la pasta.</p>
                <button onclick="agregarAlCarrito('Espaguetis a la bolonesa')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/tacos.jpg" alt="Tacos de carne">
                <h2>Tacos de carne</h2>
                <p>Estos tacos de carne son una explosión de sabores mexicanos, con carne sazonada, vegetales frescos y una variedad de salsas para elegir.</p>
                <button onclick="agregarAlCarrito('Tacos de carne')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/cordero.jpg" alt="Cordero al romero">
                <h2>Cordero al romero</h2>
                <p>El cordero al romero es un plato sofisticado y lleno de sabor, perfecto para ocasiones especiales. El romero le da un aroma y sabor únicos a la carne.</p>
                <button onclick="agregarAlCarrito('Cordero al romero')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/hamburguesa2.jpg" alt="Hamburguesa clásica">
                <h2>Hamburguesa clásica</h2>
                <p>La hamburguesa clásica es un favorito atemporal, con carne jugosa, queso derretido, lechuga fresca, tomate y una salsa especial, todo en un pan suave.</p>
                <button onclick="agregarAlCarrito('Hamburguesa clasica')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/pizza.jpg" alt="Pizza margarita">
                <h2>Pizza margarita</h2>
                <p>La pizza margarita es un clásico italiano, con una base crujiente, salsa de tomate, queso mozzarella fresco y albahaca, simple pero deliciosa.</p>
                <button onclick="agregarAlCarrito('Pizza margarita')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/rissoto.avif" alt="Risotto de mariscos">
                <h2>Risotto de mariscos</h2>
                <p>Este risotto de mariscos es un plato cremoso y lleno de sabor, con una mezcla de mariscos frescos que lo hacen irresistible y perfecto para cualquier ocasión.</p>
                <button onclick="agregarAlCarrito('Risotto de mariscos')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/paella.avif" alt="Paella de pollo y mariscos">
                <h2>Paella de pollo y mariscos</h2>
                <p>La paella de pollo y mariscos es un plato tradicional español, lleno de sabores intensos y una mezcla perfecta de pollo, mariscos y arroz.</p>
                <button onclick="agregarAlCarrito('Paella de pollo y mariscos')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/lasana2.jpg" alt="Lasaña de carne">
                <h2>Lasaña de carne</h2>
                <p>La lasaña de carne es un plato reconfortante y delicioso, con capas de pasta, salsa de carne, bechamel y queso gratinado.</p>
                <button onclick="agregarAlCarrito('Lasana de carne')" class="btn">Agregar al Carrito</button>
            </article>
        </section>
    </main>

    <footer>
       

        <p>&copy; 2024 Chef en Casa. Todos los derechos reservados.</p>
    </footer>
</body>
</html>
