package notas;

import java.util.Scanner;

public class main {
	
	public static void main(String[] args) {
		
        @SuppressWarnings("resource")
        
		Scanner scanner = new Scanner(System.in);
        
        estudiante[] estudiantes = new estudiante[3];
        
        // Pedir los datos de los estudiantes
        for (int i = 0; i < estudiantes.length; i++) {
        	
            System.out.println("Ingrese los datos del estudiante " + (i+1));
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("Apellido: ");
            String apellido = scanner.nextLine();
            System.out.print("Nota 1: ");
            double nota1 = scanner.nextDouble();
            System.out.print("Nota 2: ");
            double nota2 = scanner.nextDouble();
            System.out.print("Examen Final: ");
            double examenFinal = scanner.nextDouble();
            scanner.nextLine(); // Limpiar el buffer de entrada
            
            estudiantes[i] = new estudiante(nombre, apellido, nota1, nota2, examenFinal);
        }
        
        // Mostrar la lista de estudiantes y sus calificaciones
        System.out.println("Lista de estudiantes y sus calificaciones:");
        
        for (estudiante estudiante : estudiantes) {
            System.out.printf("%s %s - Nota 1: %.2f - Nota 2: %.2f - Examen Final: %.2f - Nota definitiva: %.2f\n",
                              estudiante.getNombre(), estudiante.getApellido(),
                              estudiante.getNota1(), estudiante.getNota2(), estudiante.getExamenFinal(),
                              estudiante.getNotaDefinitiva());
        }
        
        // Calcular y mostrar el promedio del grupo
        double promedio = 0;
        for (estudiante estudiante : estudiantes) {
            promedio += estudiante.getNotaDefinitiva();
        }
        promedio /= estudiantes.length;
        System.out.printf("Promedio del grupo: %.2f", promedio);
    }

}
