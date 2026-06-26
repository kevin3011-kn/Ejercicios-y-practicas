/*
 * PROGRAMA: AREA TRAPECIO
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 07/02/2023
 */
package area;

public class Trapecio {
	public static void main(String arg[]) {
		//se declaran las variables
		int basemenor=8;
		int basemayor=10;
		int altura=4;
		int area=0;
		
		//saludo de bienvenida
		System.out.println("bienvenidos al programa que muestra el area de un trapecio\n");
		
		//se declaran las operacion
		area=(basemayor+basemenor)/2*altura;
		
		//se imprime el resultado
		System.out.println("el area de un trapecio con su base menor de"+" "+basemenor+ ", su base mayor de"+ " "+basemayor+" "+"y altura de "+" "+altura+" "+ "es igual a: "+ area+"\n");
		
		//saludo de despedida
		System.out.println("gracias por usar nuestro programa");
	}

}
