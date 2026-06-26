/*
 * DESCRIPCION: TEOREMA DE PITAGORAS
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 12/02/2023
 */
package TeoremaPitagoras;

// se declaran las librerias
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Hipotenusa {
	public static void main(String arg[]) throws IOException{
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
		double cateto1;
		double cateto2;
		double hipo=0;
		
		//BIENVENIDA
		System.out.print("\nBienvenidos, este programa muestra el teorema de pitagoras"+"\n");
		
		//se solicitan los datos
		System.out.print("ingrese numero el cateto 1" +"\n");
		cateto1 = Double.parseDouble(in.readLine());
		
		System.out.print("ingrese numero el cateto 2" +"\n");
		cateto2 = Double.parseDouble(in.readLine());
		
		//se declara la operacion 
		hipo= Math.hypot(cateto1, cateto2);
		
		//se imprime el resultado
		System.out.println("segun el teorema de pitagoras, podemos determinar que la hipotenusa es: "+hipo+"\n");
		
		//despedida
		System.out.println("muchas gracias por utilizar nuestro programa");
		
		
	}

}
