<%-- 
    Document   : index2
    Created on : 27 mar 2024, 17:35:57
    Author     : Luis Rojas
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>

<html>
    <head>
        <title>Fit Sculpture</title>
        <link rel="stylesheet" type="text/css" href="css/estilo1.css">
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
    </head>
    <body>

        <div class="titulo"> Para asignarte una rutina por favor ingresa los siguiente datos </div> <br><br>
        <div class="contenedor-padre">
            <div class="container">
                <form action="DatosRutina" method="post">
                    Ingrese su edad: <input type="text" name="edad"> <br>
                    Ingrese su peso(kg): <input type="text" name="peso"> <br>
                    Ingrese su altura(cm): <input type="text" name="altura"> <br><br>
                    ¿Qué entrenamiento desea realizar?
                    <select name="musculo">
                        <option value="Pecho y Brazo">Pecho y Brazo</option>
                        <option value="Entrenamiento de Cuerpo Completo">Entrenamiento de Cuerpo Completo</option>
                    </select><br><br>

                    <div> Seleccione los días que desea realizar la actividad física</div>
                    <div id="dias">
                        <div class="dia">Lunes</div>
                        <div class="dia">Martes</div>
                        <div class="dia">Miércoles</div>
                        <div class="dia">Jueves</div>
                        <div class="dia">Viernes</div>
                        <div class="dia">Sábado</div>
                        <div class="dia">Domingo</div>
                    </div>
                    <input type="hidden" id="selectedDias" name="selectedDias">
                    <input type="submit" value="Crear Rutina">
                </form>
            </div>
        </div>

        <script>
            var selectedDias = [];
            var diaDivs = document.querySelectorAll('.dia');
            diaDivs.forEach(function (div) {
                div.addEventListener('click', function () {
                    var index = selectedDias.indexOf(this.textContent);
                    if (index > -1) {
                        selectedDias.splice(index, 1);
                        this.classList.remove('selected');
                    } else {
                        if (selectedDias.length < 6) {
                            selectedDias.push(this.textContent);
                            this.classList.add('selected');
                        } else {
                            alert('Límite de selección: Solo puedes seleccionar 6 días.');
                        }
                    }
                    // Actualiza el valor del campo oculto
                    document.getElementById('selectedDias').value = selectedDias.join(',');
                });
            });

            // Agrega un controlador de eventos al botón de envío
            document.querySelector('form').addEventListener('submit', function (event) {
                var peso = document.querySelector('input[name="peso"]').value;
                var altura = document.querySelector('input[name="altura"]').value;

                // Verifica si el usuario ha seleccionado más de un día
                if (selectedDias.length <= 1) {
                    alert('Advertencia: Debes seleccionar más de un día.');
                    event.preventDefault();  // Evita que se envíe el formulario
                }

                // Verifica si los campos de peso y altura están vacíos
                if (!peso || !altura) {
                    alert('Los valores de peso y altura no pueden ser nulos.');
                    event.preventDefault();  // Evita que se envíe el formulario
                }
            });
        </script>


    </body>
</html>

