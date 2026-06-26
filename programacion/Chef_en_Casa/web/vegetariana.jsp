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
        <h2>Recetas Vegetarianas</h2>
        <p>Descubre una selección de recetas vegetarianas llenas de sabor y nutrición.</p>
        <div id="success-message" class="success-message">¡Agregado al carrito con éxito!</div>
        
        <section class="recipes">
            <article class="recipe">
                <img src="img/albondigas.webp" alt="Albóndigas de lentejas">
                <h2>Albóndigas de lentejas</h2>
                <p>Estas pequeñas bolitas de verduras y lentejas son una delicia, toda una explosión de sabor. Son perfectas para quienes buscan reducir el consumo de carne o para ese lunes sin carne que se ha vuelto tan popular.</p>
                <button onclick="agregarAlCarrito('Albondigas de lentejas')" class="btn">Agregar al Carrito</button>
                
            </article>
            <article class="recipe">
                <img src="img/rollitos.webp"  rellenos de verduras.jpg" alt="Rollitos de calabacín rellenos de verduras">
                <h2>Rollitos de calabacín rellenos de verduras</h2>
                <button onclick="agregarAlCarrito('Rollitos de calabacin rellenos de verduras')" class="btn">Agregar al Carrito</button>
                <p>El calabacín es una hortaliza muy versátil que da un juego increíble en la cocina y con la que podéis hacer muchísimas recetas. Además de estos rollitos de calabacín, que están de rechupete, queda genial en tortilla, en formato crema, en pisto, etc. </p>
            </article>
            <article class="recipe">
                <img src="img/lasana.webp"  alt="Lasaña de calabacín con queso">
                <h2>Lasaña de calabacín con queso</h2>
                <p>Una lasaña de calabacín sin gluten y prácticamente sin carbohidratos, que hará las delicias de toda la familia. El secreto de esta receta está en sus verduras, espinacas y calabacín en abundancia y nuestro queso preferido para estas recetas.</p>
                <button onclick="agregarAlCarrito('Lasana de calabacin con queso')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/arroz.webp"  alt="Arroz con setas">
                <h2>Arroz con setas</h2>
                <p>En ocasiones asociamos la cocina vegana con platos sosos, sin sustancia y poco sabrosos. Sólo hace falta adentrarse un poco en el mundo culinario de las verduras, para saber que no es así para nada. Un ejemplo de lo sabrosos y saludables que pueden ser platos en los que no existe ningún resto de procedencia animal, es la preparación que hoy os traemos, arroz vegano con setas.</p>
                <button onclick="agregarAlCarrito('Arroz con setas')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/cocaverduras.webp"  alt="Coca de verduras">
                <h2>Coca de verduras</h2>
                <p>Esta es una receta de esas que se pueden colocar en el centro de la mesa y que cada comensal se sirva la cantidad de trozos que quiera y pueda comer. Perfecta para una comida o cena informal de amiguetes y para un picoteo de fin de semana.</p>
                <button onclick="agregarAlCarrito('Coca de verduras')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/lentejas.webp"  alt="Lentejas vegetales">
                <h2>Lentejas vegetales</h2>
                <p>Las legumbres no pueden faltar en una buena dieta, y las lentejas no pueden faltar en una buena casa. El toque ahumado del pimentón de la Vera le dará un sabor que no tiene nada que envidiar a la receta clásica.</p>
                <button onclick="agregarAlCarrito('Lentejas vegetales')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/guiso.webp"  alt="Guiso de alcachofas">
                <h2>Guiso de alcachofas</h2>
                <p>En este caso el ingrediente estrella son las alcachofas, que quedan muy tiernas y sabrosas además de aportar un sabor único al plato. Y es que uno de los mayores aliados de las dietas vegetarianas es que la comida sea sabrosa y que no nos aburramos con los mismos platos todos los días.</p>
                <button onclick="agregarAlCarrito('Guiso de alcachofas')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/crema.webp"  alt="Crema de calabaza con manzana">
                <h2>Crema de calabaza con manzana</h2>
                <p>La crema de calabaza es un clásico entre clásicos: deliciosa, fácil de preparar y genial para los días en los que apetece un plato de cuchara calentito.</p>
                <button onclick="agregarAlCarrito('Crema de calabaza con manzana')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/pasta.webp"  alt="Pasta integral con verduras">
                <h2>Pasta integral con verduras</h2>
                <p>Si queremos dar un plus de nutrientes a nuestros platos, la pasta integral es siempre una opción de calidad. Todos los beneficios de la fibra natural, que aporta la sémola integral biológica, se combinan a la perfección manteniendo el sabor de una pasta excelente.</p>
                <button onclick="agregarAlCarrito('Pasta integral con verduras')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/hamburguesa.webp"  alt="Hamburguesa vegetal">
                <h2>Hamburguesa vegetal</h2>
                <p>Esta versión vegetariana de la clásica hamburguesa está riquísima y deja un montón de opciones: podemos jugar con los demás ingredientes mientras mantengamos la base de patata machacada, una base de proteína con legumbres o tofu. Además, podemos incorporar distintas salsas para encontrar combinaciones nuevas. ¿Quién dijo que en hamburguesas ya estaba todo dicho?</p>
                <button onclick="agregarAlCarrito('Hamburguesa vegetal')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/arepas.webp"  alt="Arepas vegetarianas">
                <h2>Arepas vegetarianas</h2>
                <p>Cuando hablamos de arepas pensamos inmediatamente en Colombia. Estos panecillos planos de color amarillo son típicos de aquellas tierras, donde se consideran un alimento esencial y diario en el menú de sus gentes. Son lo que la barra de pan para los españoles. Aunque también se preparan y consumen en otros países cercanos como Venezuela, aunque con algunas variaciones en su elaboración o rellenos.</p>
                <button onclick="agregarAlCarrito('Arepas vegetarianas')" class="btn">Agregar al Carrito</button>
            </article>
            <article class="recipe">
                <img src="img/berenjenas.webp"  alt="Berenjenas rellenas de arroz">
                <h2>Berenjenas rellenas de arroz</h2>
                <p>Para esta receta con berenjenas no necesitas ingredientes complicados. Es un plato económico pero muy completo. Prepara una comida de forma fácil y rápida para llevar al trabajo, será un táper perfecto para comer sano y con sabor.</p>
                <button onclick="agregarAlCarrito('Berenjenas rellenas de arroz')" class="btn">Agregar al Carrito</button>
            </article>
        </section>
    </main>

    <footer>
        <p>&copy; 2024 Chef en Casa. Todos los derechos reservados.</p>
    </footer>
</body>
</html>
