package numprimo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class primos {
	public static void main(String arg[]) throws IOException{
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
		calculonumeros primo = new calculonumeros();
		int retorno=0;
		
	do {
		//BIENVENIDA
	    System.out.print("\nBienvenidos, este programa muestra si un numero es primo o no"+"\n");
	    System.out.print("\ningrese el numero\n");
	    primo.num = Integer.parseInt(in.readLine());
	    
	    
	    primo.resultado(primo.num);
	 
	    System.out.print("\ndesea calcular otro numero 1.si o 2.no\n");
	    retorno = Integer.parseInt(in.readLine());
    	}while(retorno==1);

		//despedida
		System.out.println("muchas gracias por utilizar nuestro programa");
		
	
	
	
	
	
	
	}
	 

}
