package arreglo;

import java.util.Scanner;

public class main {
	
	
	public static void main(String args[]) {
        @SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el tamaño del arreglo:");
        int n = scanner.nextInt();
        
        ordenararreglo total = new ordenararreglo(n);
        
        total.leerArreglo();
        
        int opcion;
        
        do {
            System.out.println("Seleccione una opcion:");
            System.out.println("1. Ordenar ascendente");
            System.out.println("2. Ordenar descendente");
            System.out.println("3. Salir");
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1:
                    total.ordenarAscendente();
                    total.imprimirArreglo();
                    break;
                case 2:
                    total.ordenarDescendente();
                    total.imprimirArreglo();
                    break;
                case 3:
                    System.out.println("gracias por utilizar nuestro programa!");
                    break;
                default:
                    System.out.println("Opcion invalida, intente de nuevo.");
            }
        } while (opcion != 3);
    }
}


