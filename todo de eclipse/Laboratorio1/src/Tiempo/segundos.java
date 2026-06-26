/*
 * PROGRAMA: CONVERSION DE SEGUNDOS
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 07/02/2023
 */
package Tiempo;

public class segundos {
	public static void main(String arg[]) {
		//declaramos la variables
		double segundos=86400;
		double minutos=0.0166667;
		double horas=0.000277778;
		double dias=0.0000115741;
		double totalminutos=0;
		double totalhoras=0;
		double totaldias=0;
		
		//saludo de bienvenida
		System.out.println("bienvenidos al programa que convierte los segundos en minutos,horas y dias\n");
		
		//se declaran las operaciones
		totalminutos=segundos*minutos;
		totalhoras=segundos*horas;
		totaldias=segundos*dias;
		
		//imprime el resultado
		
		
		System.out.println("si ingresamos"+" "+segundos+" "+"segundos, estos equivalen a"+" "+totalminutos+" "+" minutos");
		System.out.println("si ingresamos"+" "+segundos+" "+"segundos, estos equivalen a"+" "+totalhoras+" "+" horas");
		System.out.println("si ingresamos"+" "+segundos+" "+"segundos, estos equivalen a"+" "+totaldias+" "+" dias");
		
		//saludo de despedida
		System.out.println("gracias por usar nuestro programa");
	}

}
