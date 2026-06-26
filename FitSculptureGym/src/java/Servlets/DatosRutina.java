package Servlets;

import Logica.Datos;
import Logica.PechoYBrazo;
import Logica.CuerpoCompleto;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 *
 * @author Luis Rojas
 */
public class DatosRutina extends HttpServlet {

    public static Datos datos;

    public static void liskov(Datos dt) {
        datos = dt;
    }

    private String generarCalendario(int mes, int ano, String[] diasEntrenamiento) {
        String[] nombresDias = {"Domingo", "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado"};
        String[] coloresDias = {"indigo", "red", "blue", "dodgerblue", "green", "darkslategray"}; // Define tus colores aquí
        String calendario = "<table>";
        calendario += "<tr>";
        for (String dia : nombresDias) {
            calendario += "<th>" + dia + "</th>";
        }
        calendario += "</tr><tr>";

        Calendar cal = new GregorianCalendar(ano, mes - 1, 1);
        int diasEnMes = cal.getActualMaximum(Calendar.DAY_OF_MONTH);

        for (int i = 1; i < cal.get(Calendar.DAY_OF_WEEK); i++) {
            calendario += "<td></td>";
        }

        for (int dia = 1; dia <= diasEnMes; dia++) {
            if (Arrays.asList(diasEntrenamiento).contains(nombresDias[cal.get(Calendar.DAY_OF_WEEK) - 1])) {
                int indiceColor = Arrays.asList(diasEntrenamiento).indexOf(nombresDias[cal.get(Calendar.DAY_OF_WEEK) - 1]);
                String colorDeFondo = coloresDias[indiceColor % coloresDias.length]; // Usa el índice para seleccionar el color
                calendario += "<td style='background-color: " + colorDeFondo + "; color: white;'>" + dia + "</td>";
            } else {
                calendario += "<td>" + dia + "</td>";
            }
            if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
                calendario += "</tr><tr>";
            }
            cal.add(Calendar.DAY_OF_MONTH, 1);
        }

        calendario += "</tr></table>";
        return calendario;
    }

    private int generarRepeticiones(int diasSeleccionados) {
        Random rand = new Random();
        if (diasSeleccionados >= 2 && diasSeleccionados <= 4) {
            return rand.nextInt(7) + 14 - diasSeleccionados;  // Número aleatorio entre 10 y 16
        } else if (diasSeleccionados >= 5 && diasSeleccionados <= 6) {
            return rand.nextInt(7) + 12 - diasSeleccionados;  // Número aleatorio entre 6 y 12
        } else if (diasSeleccionados == 7) {
            return rand.nextInt(6) + 10 - diasSeleccionados;  // Número aleatorio entre 3 y 8
        } else {
            return 0;
        }
    }

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        Datos dt = new Datos();
        dt.setEdad(request.getParameter("edad"));
        dt.setPeso(request.getParameter("peso"));
        dt.setAltura(request.getParameter("altura"));
        dt.setMusculo(request.getParameter("musculo"));

        String recomendaciones = dt.generarRecomendaciones();
        String musculoSeleccionado = request.getParameter("musculo");
        String selectedDias = request.getParameter("selectedDias");
        int diasSeleccionados = selectedDias != null ? selectedDias.split(",").length : 0;
        int repeticiones = generarRepeticiones(diasSeleccionados);

        // Define las rutinas de ejercicios
        Map<String, String> rutinas;
        rutinas = new HashMap<>();

        if (selectedDias != null) {
            String[] diasArray = selectedDias.split(",");
            switch (diasArray.length) {
                case 2 -> {
                    if (musculoSeleccionado.equals("Pecho y Brazo")) {
                        PechoYBrazo rutinaDeEjercicios = new PechoYBrazo(repeticiones);
                        rutinas.put("Pecho y Brazo", rutinaDeEjercicios.RutinaPechoyTriceps2());
                        break;
                    } else if (musculoSeleccionado.equals("Entrenamiento de Cuerpo Completo")) {
                        CuerpoCompleto rutinaDeEjercicios = new CuerpoCompleto(repeticiones);
                        rutinas.put("Entrenamiento de Cuerpo Completo", rutinaDeEjercicios.CuerpoCompleto2());
                        break;
                    }
                }
                case 3 -> {
                    if (musculoSeleccionado.equals("Pecho y Brazo")) {
                        PechoYBrazo rutinaDeEjercicios = new PechoYBrazo(repeticiones);
                        rutinas.put("Pecho y Brazo", rutinaDeEjercicios.RutinaPechoyTriceps3());
                        break;
                    } else if (musculoSeleccionado.equals("Entrenamiento de Cuerpo Completo")) {
                        CuerpoCompleto rutinaDeEjercicios = new CuerpoCompleto(repeticiones);
                        rutinas.put("Entrenamiento de Cuerpo Completo", rutinaDeEjercicios.CuerpoCompleto3());
                        break;
                    }
                }
                case 4 -> {
                    if (musculoSeleccionado.equals("Pecho y Brazo")) {
                        PechoYBrazo rutinaDeEjercicios = new PechoYBrazo(repeticiones);
                        rutinas.put("Pecho y Brazo", rutinaDeEjercicios.RutinaPechoyTriceps4());
                        break;
                    } else if (musculoSeleccionado.equals("Entrenamiento de Cuerpo Completo")) {
                        CuerpoCompleto rutinaDeEjercicios = new CuerpoCompleto(repeticiones);
                        rutinas.put("Entrenamiento de Cuerpo Completo", rutinaDeEjercicios.CuerpoCompleto4());
                        break;
                    }
                }
                case 5 -> {
                    if (musculoSeleccionado.equals("Pecho y Brazo")) {
                        PechoYBrazo rutinaDeEjercicios = new PechoYBrazo(repeticiones);
                        rutinas.put("Pecho y Brazo", rutinaDeEjercicios.RutinaPechoyTriceps5());
                        break;
                    } else if (musculoSeleccionado.equals("Entrenamiento de Cuerpo Completo")) {
                        CuerpoCompleto rutinaDeEjercicios = new CuerpoCompleto(repeticiones);
                        rutinas.put("Entrenamiento de Cuerpo Completo", rutinaDeEjercicios.CuerpoCompleto5());
                        break;
                    }
                }
                case 6 -> {
                    if (musculoSeleccionado.equals("Pecho y Brazo")) {
                        PechoYBrazo rutinaDeEjercicios = new PechoYBrazo(repeticiones);
                        rutinas.put("Pecho y Brazo", rutinaDeEjercicios.RutinaPechoyTriceps6());
                        break;
                    } else if (musculoSeleccionado.equals("Entrenamiento de Cuerpo Completo")) {
                        CuerpoCompleto rutinaDeEjercicios = new CuerpoCompleto(repeticiones);
                        rutinas.put("Entrenamiento de Cuerpo Completo", rutinaDeEjercicios.CuerpoCompleto6());
                        break;
                    }
                }

                default -> {
                }
            }
        }
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<link rel='stylesheet' type='text/css' href='css/estilo1.css'>");
            out.println("<title>Fit Sculpture</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='texto-centrado-justificado'>");
            out.println("<h2>Tus Datos son:</h2>");
            out.println("<h3>*Edad:" + dt.getEdad() + "</h3>");
            out.println("<h3>*Peso:" + dt.getPeso() + "</h3>");
            out.println("<h3>*Altura:" + dt.getAltura() + "</h3>");
            out.println("<h3>*" + dt.calcularIMC() + "</h3>");
            out.println("<h3>*Recomendaciones de alimentación: " + recomendaciones + "</h3>");
            out.println("<h3>*Musculo a trabajar:" + dt.getMusculo() + "</h3>");
            String[] diasOrdenados = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
            if (selectedDias != null) {
                String[] diasSeleccionadosArray = selectedDias.split(",");
                Arrays.sort(diasSeleccionadosArray, (String dia1, String dia2)
                        -> Arrays.asList(diasOrdenados).indexOf(dia1) - Arrays.asList(diasOrdenados).indexOf(dia2));
                out.println("<h2>- Días seleccionados: " + String.join(", ", diasSeleccionadosArray) + "</h2>");
            }

            // Muestra la rutina de ejercicios
            String rutina = rutinas.get(dt.getMusculo());
            if (rutina != null) {
                out.println("<h1>Tu rutina de ejercicios es:</h1>");
                out.println("<pre>" + rutina + "</pre>");
            }
            out.println("</div>");

            // Genera el calendario de entrenamiento
            String[] diasEntrenamiento = selectedDias.split(",");
            Calendar hoy = Calendar.getInstance();
            String calendario = generarCalendario(hoy.get(Calendar.MONTH) + 1, hoy.get(Calendar.YEAR), diasEntrenamiento);

            out.println("<style>");
            out.println("@media print {");
            out.println("    .pagebreak { page-break-before: always; }");
            out.println("    #printButton { display: none; }");
            out.println("}");
            out.println("</style>");

            out.println("<div class='pagebreak'></div>"); // Se usa para realizar una nueva página

            out.println("<div class='contenedor-padre'>");
            out.println("<div class='calendario'>");
            out.println("<h1>Calendario de entrenamiento:</h1>");
            out.println("<pre>" + calendario + "</pre>");
            out.println("</div>");

            out.println("<button id='printButton' onclick='window.print()'>Imprimir página</button>");

            out.println("</body>");
            out.println("</html>");

        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
