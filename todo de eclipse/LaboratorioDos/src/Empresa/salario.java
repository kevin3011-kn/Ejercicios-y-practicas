/*
 * DESCRIPCION: SALARIO DE LOS TRABAJADORES
 * AUTOR: KEVIN JULIAN NEISA GONZALEZ
 * FECHA: 14/02/2023
 */
package Empresa;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class salario {
	public static void main(String arg[]) throws IOException{
	BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
	
	//se crea la variable
	double salario=0;
	int retorno=0;
	
	do {
	//BIENVENIDA
    System.out.print("\nBienvenidos, este programa calcula el porcentaje de cada trabajador y el sueldo que se le va asignar"+"\n");
    System.out.print("\nIngrese el salario / orpima 0 para salir del programa\n ");
    salario = Double.parseDouble(in.readLine());
    
    if(salario>=1000000) {
    	 
    	salario+=(salario*3/100);
    	
    	System.out.println("Este salario aumentara en un 3% el cual quedara en:"+salario);
    	
    }
    else if(salario>=700000 && salario<=999000) {
    	
    	salario+=(salario*5/100);
    	System.out.println("Este salario aumentara en un 5% el cual quedara en:"+salario);
    }
    
     else if(salario>=400000 && salario<=699000) {
    	
    	salario+=(salario*7/100);
    	System.out.println("Este salario aumentara en un 7% el cual quedara en:"+salario);
    }
    
     else if (salario>=399900 && salario<0){
    	 salario+=(salario*20/100);
     	 System.out.println("Este salario aumentara en un 20% el cual quedara en:"+salario);
     }
    
     else if(salario==0){
    	 //despedida
    	  	System.out.println("\nMuchas gracias por utilizar nuestro programa");
     }
	

    
  	System.out.println("para volver al menu principal oprima 0");
	retorno = Integer.parseInt(in.readLine());
	
		}while(retorno==0);
	}
}
