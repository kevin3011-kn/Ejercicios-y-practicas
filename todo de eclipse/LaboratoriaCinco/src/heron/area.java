package heron;

import java.util.Scanner;

public class area {
	
	public static void main(String[] args) {
		
        @SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
        
        int retorno=0;
        double a=0;
        double b=0;
        double c=0;
        double area;
        calculo triangulo = new calculo(a, b, c);
        
        do {
        System.out.print("\nBienvenidos, este programa clacula el area de un triangulo(metodo de heron) "+"\n");
        System.out.print("Ingrese el lado A del triángulo: ");
        a = scanner.nextDouble();
        System.out.print("Ingrese el lado B del triángulo: ");
         b = scanner.nextDouble();
        System.out.print("Ingrese el lado C del triángulo: ");
         c = scanner.nextDouble();
        
        if(a>=0 && b>=0 && c>=0) {
        
        
         area = triangulo.calcularArea();
        
        System.out.println("El área del triángulo es: " + area);
        }
        else {
        	 System.out.println("por favor ingrese valores positivos");
        }
        System.out.print("desea realizar un nuevo cheque (oprima 1) / desea salir del programa oprima 2 ");
        retorno = scanner.nextInt();;
        
	}while(retorno==1);
        
      //despedida
      	System.out.println("\nmuchas gracias por utilizar nuestro programa");
	}
}


