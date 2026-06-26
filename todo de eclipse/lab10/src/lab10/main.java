package lab10;

import java.util.Scanner;

public class main {
	 public static void main(String[] args) {
		 
	      
	       double factorial = 1;
	       int retorno=0;
	        
	   
	        calculo num =new calculo();
	        calculo total = new calculo();
	        calculo total1 = new calculo();
	        
	        @SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);
	        do {
	        System.out.print("Bienvenido, este programa muestra el resultado de un numero factorial \n");
			
	        do {  //introducir por teclado un número mayor o igual a cero
	            System.out.print("Introduce un numero entero mayor o igual a 0: \n");
	            num.setN(sc.nextInt());
	        } while (num.getN()< 0);
	        
	        total.resultado(num.getN());

	        factorial=factorial*total1.resultado1(num.getN());
	        
	        System.out.print("\nel factorial es :"+factorial);
	        
	        System.out.print("\npara calcular otro factorial oprima 1 y para salir del programa oprima 2\n");
            retorno = sc.nextInt();

          
            
	        }while(retorno==1);
	       
	               

}
}