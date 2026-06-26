package promedio;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class calculo {
	public static void main(String arg[]) throws IOException{
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
		funcion estudiante1 = new funcion();
		funcion estudiante2 = new funcion();
		funcion estudiante3 = new funcion();
		funcion total = new funcion();
		int retorno=0;
		
		do {
		//BIENVENIDA
	    System.out.print("\nBienvenidos, este programa califica el la nota final de un estudiante con base a las tres notas "+"\n");
	    System.out.print("\ningrese la primer nota\n");
	    estudiante1.num1 = Float.parseFloat(in.readLine());
	    System.out.print("\ningrese la segunda nota\n");
	    estudiante2.num2 = Float.parseFloat(in.readLine());
	    System.out.print("\ningrese la tercer nota\n");
	    estudiante3.num3 = Float.parseFloat(in.readLine());
		
	    total.resultado(estudiante1.num1,estudiante2.num2,estudiante3.num3);
	    
	    System.out.print("\n¿desea calcular otra nota? 1.si o 2.no\n");
	    retorno = Integer.parseInt(in.readLine());
		}while(retorno==1);
		
		//despedida
		System.out.println("muchas gracias por utilizar nuestro programa");
	}

}
