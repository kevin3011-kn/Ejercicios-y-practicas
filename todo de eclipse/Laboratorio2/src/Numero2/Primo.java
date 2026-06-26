/*
 * DESCRIPCION: CALCULAR NUMERO PRIMO
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 12/02/2023
 */
package Numero2;

import java.io.*;

public class Primo {
	public static void main(String arg[]) throws IOException{
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
		//se declara la variable 
		
		int num;
		
		//BIENVENIDA
	    System.out.print("\nBienvenidos, este programa muestra si un numero es primo o no"+"\n");
	    
	    // pido el numero
		System.out.print("ingrese numero el numero ");
		num = Integer.parseInt(in.readLine());
		
		// se crea el condicional
		if( num%2==0 ||num%3==0||num%5==0) {
			
			System.out.println("el numero  no es primo\n");
		}
			
		
		
		else {
			System.out.println("el numero  es primo\n");
		}
		
		//despedida
		System.out.println("muchas gracias por utilizar nuestro programa");
	}

}
