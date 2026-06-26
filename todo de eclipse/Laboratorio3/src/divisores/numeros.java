package divisores;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;



public class numeros {
	public static void main(String arg[]) throws IOException{
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
		numdivisor divisor = new numdivisor();
		int retorno=0;
		
		do {
		//BIENVENIDA
	    System.out.print("\nBienvenidos, este programa muestra los divisores positivos de un numero"+"\n");
	    System.out.print("\ningrese el numero\n");
	    divisor.num = Integer.parseInt(in.readLine());
	    
	    divisor.resultado(divisor.num);
		 
	    System.out.print("\ndesea calcular otro numero 1.si o 2.no\n");
	    retorno = Integer.parseInt(in.readLine());
	    
    	}while(retorno==1);

		//despedida
		System.out.println("muchas gracias por utilizar nuestro programa");
		
	
	
	
	
	
	}

}
