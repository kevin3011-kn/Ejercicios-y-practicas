/*
 * DESCRIPCION: HALLAR EL PERIMETRO DE UN RECTANGULO
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 12/02/2023
 */
package PerimetroRectangulo;

// se declaran las librerias

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LargoAncho {
	public static void main(String arg[]) throws IOException{
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
		//se declaran las variables
		int largo;
		int ancho;
		int perimetro=0;
		
		//BIENVENIDA
		System.out.print("\nBienvenidos, este programa calcula el perimetro de un rectangulo"+"\n" );
		
		//se solicita el largo y ancho del rectangulo
		System.out.print("ingrese numero el largo ");
		largo = Integer.parseInt(in.readLine());
		
		System.out.print("ingrese numero el ancho ");
		ancho = Integer.parseInt(in.readLine());
		
		//se plantea la formula 
		perimetro=2*largo+2*ancho;
		
		//se imprime el resultado
		System.out.println("el perimetro del rectangulo es: "+ perimetro +"\n");
		
		//despedida
		System.out.println("muchas gracias por utilizar nuestro programa");
		
		
	
}

}
