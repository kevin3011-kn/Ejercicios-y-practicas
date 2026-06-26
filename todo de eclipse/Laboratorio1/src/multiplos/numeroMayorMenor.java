/*
 * PROGRAMA: MULTIPLOS
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 07/02/2023
 */
package multiplos;

public class numeroMayorMenor {
	public static void main(String arg[]) {
		//se declaran las variables
		int numeromayor = 9;
		int numeromenor = 6;
		int multiplo1 = 0;
		int multiplo2=0;
	
		
		//saludo de bienvenida
		System.out.println("bienvenidos al programa de verificacion de multiplos\n");
		
		//se declaran las operaciones correspondientes
		multiplo1=numeromayor*numeromenor;
		multiplo2=numeromenor*numeromayor;
		
		//se imprime los resultados
		System.out.println("el numero " +numeromayor +" "+ "es multiplo del"+" " + numeromenor +" "+ "ya que si multiplicamos" +" "+ numeromayor + "X" + numeromenor +" "+ "eso es igual a:" + multiplo1 );
		System.out.println("pero tambien nos podemos dar cuenta que si mutiplicamos el numero"+" "+numeromenor+"X"+numeromayor+" "+"el resultado de igual manera sera:"+multiplo2+"\n");
		
		//saludo de despedida
		System.out.println("gracias por usar nuestro programa");
		
				
		
		
	}

}
