package matriz;

import java.util.Scanner;

public class determ {
	public static void main(String[] args) {
		
        matriz m = new matriz();
        double[][] matriz = new double[3][3];
        
        @SuppressWarnings("resource")
		Scanner input = new Scanner(System.in);
        
        System.out.println("Ingrese los números de la matriz: ");
        for(int i=0; i<3; i++) {
            for(int j=0; j<3; j++) {
                matriz[i][j] = input.nextInt();
            }
        }
        System.out.println("El determinante de la matriz (iterativo) es: " + m.calcularDeterminanteRecursivo());
        System.out.println("El determinante de la matriz (recursivo) es: " + m.calcularDeterminanteRecursivo());
    }

}
