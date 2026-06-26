package tablademultiplicar;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class resultado {
	public static void main(String arg[]) throws IOException{
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
		proceso num = new proceso();
		int retorno=0;
		
		do {
		 System.out.print("\nBienvenidos, este programa despliega la tabla de multiplicar que el usuario indique"+"\n");
		 System.out.print("\ningrese el numero "+"\n");
		 num.numero=Integer.parseInt(in.readLine());
		 
		 num.Tabla();
		 
		 System.out.print("\n¿desea generar otra tabla de multiplicar? (oprima 1) / ¿desea salir del programa?( oprima 2) \n");
	     retorno = Integer.parseInt(in.readLine());
		
		 
		}while(retorno==1);
		
		 //despedida
      	System.out.println("\nmuchas gracias por utilizar nuestro programa");
		
	}

}
