/*
 * DESCRIPCION: HALLAR EL AREA DEL CIRCULO
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 12/02/2023
 */
package Area;

// se declaran las bibliotecas
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Circulo {
	public static void main(String arg[]) throws IOException{
	BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
	
	//se declara la variable
	double radio;
	double area=0;
	
	//BIENVENIDA
	System.out.print("\nBienvenidos, este programa calcula el perimetro de un rectangulo"+"\n");
	
	//se solicitan los datos
	System.out.print("ingrese numero el radio" +"\n");
	radio = Double.parseDouble(in.readLine());
	
	area= Math.PI*Math.pow(radio, 2);
	
	//se imprime el reslutado
	System.out.println("el area del circulo es: " + area + "\n");
	
	//despedida
	System.out.println("muchas gracias por utilizar nuestro programa");
	
	}

}
