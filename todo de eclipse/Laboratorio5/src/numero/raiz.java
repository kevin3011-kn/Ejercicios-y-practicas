package numero;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class raiz {
	public static void main(String arg[]) throws IOException{
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
		factorial num = new factorial();
		int retorno;
		
		do {
		
		 System.out.print("\nBienvenidos, este programa despliega el factorial, la raiz y el logaritmo natural de un numero "+"\n");
		 System.out.print("\ningrese el numero "+"\n");
		 num.setNumero(Integer.parseInt(in.readLine()));
		
		 System.out.println("El factorial de " + num.getNumero() + " es: " + num.Factorial());
	     System.out.println("La raiz cuadrada de " + num.getNumero() + " es: " + num.RaizCuadrada());
	     System.out.println("El logaritmo natural de " + num.getNumero() + " es: " + num.LogaritmoNatural());
	     
	     System.out.print("\ndesea realizar un nuevo cheque (oprima 1) / desea salir del programa oprima 2 \n");
	     retorno = Integer.parseInt(in.readLine());
		
		}while(retorno==1);
		
		 //despedida
      	System.out.println("\nmuchas gracias por utilizar nuestro programa");
		
	}
	
}
