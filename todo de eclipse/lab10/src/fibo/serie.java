package fibo;

import java.util.Scanner;

public class serie {
	 public static void main(String[] args){
		 
	        @SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);
	        int numero,fibo1,fibo2,i;
	  
	        do{
	        	System.out.print("Bienvenido, este programa muestra el numero de fibonacci segun el orden de la serie(x)\n");
	            System.out.print("Introduce numero mayor que 1: ");
	            numero = sc.nextInt();
	        }while(numero<=1);
	  
	        System.out.println("Los " + numero + " primeros términos de la serie de Fibonacci son:");                 

	        fibo1=0;
	        fibo2=1;
	        
	        
	        System.out.print(numero+"= fibonacci("+(numero-1)+")+fibonacci("+(numero-2)+")\n" );
	        
	        System.out.print("y la serie es:\n" );

	        System.out.print(fibo1 + " ");
	        
	        for(i=2;i<=numero;i++){
	        	
	        	
	            System.out.print(fibo2 + " ");
	            
	            fibo2 = fibo1 + fibo2;
	            
	            fibo1 = fibo2 - fibo1;
	            
	          
	        }
	      
	        
	        
	        
	    }
	 
		
		 
		 
	 }

