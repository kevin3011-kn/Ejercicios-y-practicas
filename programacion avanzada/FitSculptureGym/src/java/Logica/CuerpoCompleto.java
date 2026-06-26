/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Logica;

public class CuerpoCompleto {

    private final int repeticiones;

    public CuerpoCompleto(int repeticiones) {
        this.repeticiones = repeticiones;
    }

    /* Crea la rutina para 2 días */
    public String CuerpoCompleto2() {
        return "<h2> <span style=\"background-color: #e8c39e;\"> Día 1: </span> </h2>"
                + "*Sentadillas - 3 series de " + repeticiones + " repeticiones\n"
                + "*Press de banca - 3 series de " + repeticiones + " repeticiones\n"
                + "*Remo con barra - 3 series de " + repeticiones + " repeticiones\n"
                + "*Elevaciones laterales con mancuernas - 3 series de " + repeticiones + " repeticiones\n"
                + "*Crunches - 3 series de " + repeticiones + " repeticiones\n"
                + "*Plancha - 3 series de " + repeticiones + " segundos\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 2: </span> </h2>"
                + "*Peso muerto - 3 series de " + repeticiones + " repeticiones\n"
                + "*Press militar - 3 series de " + repeticiones + " repeticiones\n"
                + "*Dominadas o Pull-ups (si no puedes hacerlas, intenta con asistencia o negativas) - 3 series de " + repeticiones + " repeticiones\n"
                + "*Curl de bíceps - 3 series de " + repeticiones + " repeticiones\n"
                + "*Extensiones de tríceps en polea alta - 3 series de " + repeticiones + " repeticiones\n"
                + "*Elevación de piernas colgando - 3 series de " + repeticiones + " repeticiones";
    }

    /* Crea la rutina para 3 días */
    public String CuerpoCompleto3() {
        return "<h2> <span style=\"background-color: #e8c39e;\"> Día 1: Tren Superior </span> </h2>"
                + "*Press de banca - 4 series de " + repeticiones + " repeticiones\n"
                + "*Remo con barra - 4 series de " + repeticiones + " repeticiones\n"
                + "*Press militar con mancuernas - 3 series de " + repeticiones + " repeticiones\n"
                + "*Pull-ups o Dominadas - 3 series al fallo (usa asistencia si es necesario)\n"
                + "*Curl de bíceps con barra - 3 series de " + repeticiones + " repeticiones\n"
                + "*Tríceps en polea alta - 3 series de " + repeticiones + " repeticiones\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 2: Tren Inferior </span> </h2>"
                + "*Sentadillas - 4 series de " + repeticiones + " repeticiones\n"
                + "*Peso muerto rumano - 4 series de " + repeticiones + " repeticiones\n"
                + "*Zancadas con mancuernas - 3 series de " + repeticiones + " repeticiones por pierna\n"
                + "*Elevación de talones (gemelos) - 4 series de " + repeticiones + " repeticiones\n"
                + "*Abdominales bicicleta - 3 series de " + repeticiones + " repeticiones por lado\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 3: Full Body & Core </span> </h2>"
                + "*Thrusters (sentadilla con press de hombros) - 3 series de " + repeticiones + " repeticiones\n"
                + "*Peso muerto con barra - 3 series de " + repeticiones + " repeticiones\n"
                + "*Flexiones de pecho - 3 series al fallo\n"
                + "*Remo horizontal con mancuernas - 3 series de " + repeticiones + " repeticiones\n"
                + "*Plancha - 3 series de 1 minuto\n"
                + "*Russian twists (giros rusos) - 3 series de " + repeticiones + " repeticiones por lado";
    }

    /* Crea la rutina para 4 días */
    public String CuerpoCompleto4() {
        return "<h2> <span style=\"background-color: #e8c39e;\"> Día 1: Enfoque en piernas y glúteos </span> </h2>"
                + "*Sentadillas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Peso muerto con piernas rígidas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Zancadas: 3 series de " + repeticiones + " repeticiones por pierna\n"
                + "*Prensa de piernas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Elevación de talones: 3 series de " + repeticiones + " repeticiones\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 2: Enfoque en pecho y tríceps </span> </h2>"
                + "*Press de banca: 3 series de " + repeticiones + " repeticiones\n"
                + "*Fondos en paralelas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Flexiones: 3 series de " + repeticiones + " repeticiones\n"
                + "*Press de pecho con mancuernas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Extensión de tríceps sobre la cabeza: 3 series de " + repeticiones + " repeticiones\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 3: Enfoque en espalda y bíceps </span> </h2>"
                + "*Pull-ups o dominadas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Remo con barra: 3 series de " + repeticiones + " repeticiones\n"
                + "*Peso muerto: 3 series de " + repeticiones + " repeticiones\n"
                + "*Curl de bíceps con barra: 3 series de " + repeticiones + " repeticiones\n"
                + "*Curl de bíceps con mancuernas: 3 series de " + repeticiones + " repeticiones\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 4: Enfoque en hombros y abdominales </span> </h2>"
                + "*Press militar: 3 series de " + repeticiones + " repeticiones\n"
                + "*Elevaciones laterales: 3 series de " + repeticiones + " repeticiones\n"
                + "*Elevaciones frontales: 3 series de " + repeticiones + " repeticiones\n"
                + "*Crunches: 3 series de " + repeticiones + " repeticiones\n"
                + "*Plancha: 3 series de " + repeticiones + " segundos";
    }

    /* Crea la rutina para 5 días */
    public String CuerpoCompleto5() {
        return "<h2> <span style=\"background-color: #e8c39e;\"> Día 1: Pecho y Tríceps </span> </h2>"
                + "*Press de banca: 4 series de " + repeticiones + " repeticiones\n"
                + "*Aperturas con mancuernas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Fondos en paralelas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Press francés: 3 series de " + repeticiones + " repeticiones\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 2: Espalda y Bíceps </span> </h2>"
                + "*Pull-ups: 4 series de " + repeticiones + " repeticiones\n"
                + "*Remo con barra: 3 series de " + repeticiones + " repeticiones\n"
                + "*Peso muerto: 3 series de " + repeticiones + " repeticiones\n"
                + "*Curl de bíceps con barra: 3 series de " + repeticiones + " repeticiones\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 3: Piernas y Glúteos </span> </h2>"
                + "*Sentadillas: 4 series de " + repeticiones + " repeticiones\n"
                + "*Prensa de piernas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Zancadas: 3 series de " + repeticiones + " repeticiones por pierna\n"
                + "*Elevación de talones: 3 series de " + repeticiones + " repeticiones\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 4: Hombros y Abdominales </span> </h2>"
                + "*Press militar: 4 series de " + repeticiones + " repeticiones\n"
                + "*Elevaciones laterales: 3 series de " + repeticiones + " repeticiones\n"
                + "*Crunches: 3 series de " + repeticiones + " repeticiones\n"
                + "*Plancha: 3 series de " + repeticiones + " segundos\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 5: Cuerpo Completo </span> </h2>"
                + "*Burpees: 3 series de " + repeticiones + " repeticiones\n"
                + "*Flexiones: 3 series de " + repeticiones + " repeticiones\n"
                + "*Sentadillas con salto: 3 series de " + repeticiones + " repeticiones\n"
                + "*Mountain climbers: 3 series de " + repeticiones + " segundos";
    }

    public String CuerpoCompleto6() {
        return "<h2> <span style=\"background-color: #e8c39e;\"> Día 1: Pecho y Tríceps </span> </h2>"
                + "*Press de banca: 4 series de " + repeticiones + " repeticiones\n"
                + "*Aperturas con mancuernas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Fondos en paralelas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Press francés: 3 series de " + repeticiones + " repeticiones\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 2: Espalda y Bíceps </span> </h2>"
                + "*Pull-ups: 4 series de " + repeticiones + " repeticiones\n"
                + "*Remo con barra: 3 series de " + repeticiones + " repeticiones\n"
                + "*Peso muerto: 3 series de " + repeticiones + " repeticiones\n"
                + "*Curl de bíceps con barra: 3 series de " + repeticiones + " repeticiones\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 3: Piernas y Glúteos </span> </h2>"
                + "*Sentadillas: 4 series de " + repeticiones + " repeticiones\n"
                + "*Prensa de piernas: 3 series de " + repeticiones + " repeticiones\n"
                + "*Zancadas: 3 series de " + repeticiones + " repeticiones por pierna\n"
                + "*Elevación de talones: 3 series de " + repeticiones + " repeticiones\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 4: Hombros y Abdominales </span> </h2>"
                + "*Press militar: 4 series de " + repeticiones + " repeticiones\n"
                + "*Elevaciones laterales: 3 series de " + repeticiones + " repeticiones\n"
                + "*Crunches: 3 series de " + repeticiones + " repeticiones\n"
                + "*Plancha: 3 series de " + repeticiones + " segundos\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 5: Cardio y Agilidad </span> </h2>"
                + "*Saltos al cajón: 3 series de " + repeticiones + " repeticiones\n"
                + "*Burpees: 3 series de " + repeticiones + " repeticiones\n"
                + "*Salto a la cuerda: 10 minutos\n"
                + "*Carreras de velocidad: 5 sprints de 30 metros\n"
                + "<h2> <span style=\"background-color: #e8c39e;\"> Día 6: Movilidad y Estiramiento </span> </h2>"
                + "*Yoga o Pilates: 45 minutos\n"
                + "*Estiramientos dinámicos: 15 minutos\n"
                + "*Foam rolling: 10 minutos";
    }

}
