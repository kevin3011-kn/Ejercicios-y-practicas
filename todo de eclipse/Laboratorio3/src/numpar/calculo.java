package numpar;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class calculo {
	public static void main(String arg[]) throws IOException{
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
		ecuacion variable = new ecuacion();
		int retorno=0;
		
	do {
		//BIENVENIDA
	    System.out.print("\nBienvenidos, este programa muestra si un numero es par o impar"+"\n");
	    System.out.print("\ningrese el numero\n");
	    variable.num = Integer.parseInt(in.readLine());
	    
	    
	    variable.resultado(variable.num);
	 
	    System.out.print("\ndesea calcular otro numero 1.si o 2.no\n");
	    retorno = Integer.parseInt(in.readLine());
    	}while(retorno==1);

		//despedida
		System.out.println("muchas gracias por utilizar nuestro programa");

}
}