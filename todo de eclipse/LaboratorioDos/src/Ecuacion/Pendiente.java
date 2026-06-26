/*
 * DESCRIPCION: CALCULO DE LA ECUACION
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 14/02/2023
 */
package Ecuacion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Pendiente {
	public static void main(String arg[]) throws IOException{
	BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
	
	//se declaran las variables
	int x;
	int m;
	int b;
	int y=0;
	
	//BIENVENIDA
    System.out.print("\nBienvenidos, este programa calcula la ecuacion de una linea recta y=mx+b"+"\n");
    //se crea el menu
    System.out.println("Segun la ecuacion de una linea recta, proporcione los valores para las variables x,m,b");
    //se solicitan los datos
    System.out.println("ingrese el valor de x");
    x = Integer.parseInt(in.readLine());
    System.out.println("ingrese el valor de m");
    m = Integer.parseInt(in.readLine());
    System.out.println("ingrese el valor de b");
    b = Integer.parseInt(in.readLine());
    //se plantea la ecuacion
    y=m*x+b;
    
    //se imprimen los resultados
    System.out.println("\nEl resultado de la ecuacion es igual a:"+ y);
    
  //despedida
  	System.out.println("\nMuchas gracias por utilizar nuestro programa");
	
	}

}
