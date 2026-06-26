package matematicas;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
    	
        @SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
        
        int retorno=0;
        
        do {
        System.out.println("bienvenido este programa soluciona ecuaciones de segundo grado \n");
        
        double a, b, c;
        try {
            System.out.print("Ingrese el coeficiente a: ");
            a = scanner.nextDouble();
            System.out.print("Ingrese el coeficiente b: ");
            b = scanner.nextDouble();
            System.out.print("Ingrese el coeficiente c: ");
            c = scanner.nextDouble();
        } catch (Exception e) {
            System.out.println("Error: ingrese valores numéricos válidos.");
            return;
        }
        
        EcuacionSegundoGrado ecuacion = new EcuacionSegundoGrado(a, b, c);
        
        try {
            double[] soluciones = ecuacion.solucion();
            System.out.println("Las soluciones de la ecuación son: x1 = " + soluciones[0] + ", x2 = " + soluciones[1]);
            
            if(soluciones[0]==soluciones[1]) {
            	System.out.println(" la ecuacion tiene unica respuesta" );
            }
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error: " + e.getMessage());
            
        }
        
        System.out.println("para buscar la solucion a otra ecuacion ingrese 1 - para salir del programa ingrese 2 \n");
        retorno = scanner.nextInt();
        
        }while(retorno==1);
    }

}
