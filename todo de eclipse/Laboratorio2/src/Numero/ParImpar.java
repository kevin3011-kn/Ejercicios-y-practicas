/*
 * DESCRIPCION: CALCULAR NUMERO PAR O IMPAR
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 12/02/2023
 */
package Numero;

// se declaran las bibliotecas
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ParImpar {
	public static void main(String arg[]) throws IOException{
	BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
	
	//se declara la variable
	int num;
	
	//BIENVENIDA
    System.out.print("\nBienvenidos, este programa muestra si un numero es par o impar"+"\n");
    
    // pido el numero
	System.out.print("ingrese numero el numero ");
	num = Integer.parseInt(in.readLine());
	
	//se realiza la condicion
	if(num % 2 == 0) {
		
		System.out.println("el numero es par"+"\n");
		
	}
	
	else {
		System.out.println("el numero es impar"+"\n");
	}
	
	//despedida
	System.out.println("muchas gracias por utilizar nuestro programa");
	
	
	}
	

}
