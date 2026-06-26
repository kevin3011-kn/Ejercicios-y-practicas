package leycoseno;

import java.util.Scanner;

public class triangulo {
	

	public static void main(String[] args) {
		
        @SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in); 
        
      formula lado1 = new formula();
      formula lado3 = new formula();
      formula lado2 = new formula();
      formula resultado = new formula();
      
       
        System.out.print("Ingrese el lado A del triángulo: ");
        lado1.ladoA = scanner.nextDouble();
        System.out.print("Ingrese el lado B del triángulo: ");
        lado2.ladoB = scanner.nextDouble();
        System.out.print("Ingrese el ángulo entre los lados A y B: ");
        lado3.ladoC = scanner.nextDouble();
        
        System.out.print("el resultado es "+ resultado.total);
      
      
    }
}
	


