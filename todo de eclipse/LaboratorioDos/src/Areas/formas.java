/*
 * DESCRIPCION: HALLAR LAS ARREAS CORRESPONDIENTES
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 14/02/2023
 */
package Areas;

// se importan las librerias
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class formas {
	public static void main(String arg[]) throws IOException {
	BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
	//se declaran las variables
	double cuadrado=0;
	double circulo=0;
	double rombo1=0;
	double rombo2=0;
	int area=0;
	int retorno=5;
	
	do {	
		
	//BIENVENIDA
    System.out.print("\nBienvenidos, este programa calcula el area correspondiente"+"\n");
    
   //menu de opciones
    System.out.println("Escoja el Area que desea calcular");
    System.out.println("1.cuadrado");
    System.out.println("2.circulo");
    System.out.println("3.rombo");
    System.out.println("oprima cualquier otro numero para salir del programa");
    
    // respuesta de opciones
	area = Integer.parseInt(in.readLine());
	//se plantea el condicional
	
	
	switch (area)  {
		
		case 1:
			do {
		System.out.println("ingrese el lado del cuadrado o oprima cero para volver al menu principal");
		cuadrado = Double.parseDouble(in.readLine());
		//condicional interno
		if(cuadrado>0) {
		System.out.println("el area del cuadrado es igual:"+Math.pow(cuadrado, 2));
		}
		
		else {
			System.out.println("por favor ingrese valores positivos");
		}
			}while(cuadrado!=0);
			
		
		
		break;
		
		
	case 2:
		
		do {
	
		System.out.println("ingrese el radio del circulo o oprima 0 para volver al menu principal");
		circulo = Double.parseDouble(in.readLine());
		//condicional interno
		if(circulo>0) {
		System.out.println("el area del cuadrado es igual:"+Math.PI*Math.pow(circulo, 2));
		}
		
		else {
			System.out.println("por favor ingrese valores positivos");
		}
			}while(circulo!=0);
		
		break;
	
	
	case 3:
		
		do {
		
		System.out.println("ingrese diagonal mayor  o oprima 0 para volver al menu principal");
		rombo1 = Double.parseDouble(in.readLine());
		
		System.out.println("ingrese diagonal menor o oprima cero para volver al menu principal");
		rombo2 = Double.parseDouble(in.readLine());
		//condicional interno
		if(rombo1>0 && rombo2>0) {
		
		
		System.out.println("el area del rombo es igual:"+rombo1*rombo2/2);
		}
		else {
			System.out.println("por favor ingrese valores positivos y mayores a ceros");
		}
			}while(rombo1!=0 && rombo2!=0);	
		break;
		
		
	
	default: 
		//despedida
		System.out.println("muchas gracias por utilizar nuestro programa");
		
	}
	

	System.out.println("para volver al menu principal oprima 0");
	retorno = Integer.parseInt(in.readLine());
	
	}while(retorno==0);
    
	}

}
