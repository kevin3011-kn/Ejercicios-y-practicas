/*
 * PROGRAMA: VOLUMEN DE UN CONO
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 07/02/2023
 */
package volumen;

public class cono {
	public static void main(String arg[]) {
		//se declaran las variables
		double pi=3.14;
		double radio=5;
		double altura=4;
		double volumen=0;
		double radiocuadrado=0;
		
		//saludo de bienvenida
		System.out.println("bienvenidos al programa que muestra el volumen de un cono\n");
		
		//se declaran las operacion
		radiocuadrado=radio*radio;
		volumen=pi*radiocuadrado*altura/altura;
		
		//se imprime el resultado
		System.out.println("el volumen de un cono teniendo un radio de"+" "+radio+ ", su altura de"+ " "+altura+" "+"y pi valiendo "+" "+pi+" "+ "todo dividido sobre 3 es igual a: "+ volumen+"\n");
		
		//saludo de despedida
		System.out.println("gracias por usar nuestro programa");
	}

}
