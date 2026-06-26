/*
 * PROGRAMA: CONVERSION DE MONEDA
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 07/02/2023
 */

package conversion;

public class EuroDolar {
	public static void main(String arg[]) {
		//se declaran las variables
		double euro = 5;
		double peso =5093.03;
		double dolar = 1.07;
		double valor1= 0;
		double valor2 = 0;
		
		//saludo de bienvenida
		System.out.println("bienvenidos al programa de conversion de moneda\n");
		
		//se realizan las operaciones
		valor1=euro*peso;
		valor2=euro*dolar;
		
		//se imprime los resultados
		System.out.println("el valor de cambio de" +" " +  euro +" euros en pesos es :" + valor1 );
		System.out.println("el valor de cambio de" +" " +  euro +" euros en dolares es :" + valor2+ "\n");
		
		//saludo de despedida
		System.out.println("gracias por usar nuestro programa");
		
		
		
	}

}
