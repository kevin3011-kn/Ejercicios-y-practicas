package calculo;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
	 public static void main(String[] args) {
		 
	 
	        Scanner sc = new Scanner(System.in);
	        ArrayList<Docente> docentes = new ArrayList<>();

	        System.out.print("Ingrese el número de docentes: ");
	        int n = sc.nextInt();

	        for (int i = 1; i <= n; i++) {
	            System.out.println("Docente #" + i);

	            System.out.print("Nombre: ");
	            String nombre = sc.next();

	            System.out.print("Apellido: ");
	            String apellido = sc.next();

	            System.out.print("Nivel de estudios (Doctorado/Maestría/Especialización/Sin postgrado): ");
	            String nivelEstudios = sc.next();

	            System.out.print("Tipo de contratación (De planta/Vinculación especial/Catedrático): ");
	            String tipoContratacion = sc.next();

	            int horasDictadas = 0;

	            if (tipoContratacion.equals("Catedrático")) {
	                while (horasDictadas <= 0) {
	                    try {
	                        System.out.print("Horas dictadas por semana: ");
	                        horasDictadas = sc.nextInt();
	                    } catch (InputMismatchException e) {
	                        System.out.println("Error: debe ingresar un número entero positivo.");
	                        sc.nextLine();
	                    }
	                }
	            }

	            docentes.add(new Docente(nombre, apellido, nivelEstudios, tipoContratacion, horasDictadas));
	            
	        }
	        
	 }
	 
}
