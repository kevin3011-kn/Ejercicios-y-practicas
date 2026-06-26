package implemento;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
	public static void main (String args[] ){
		
		
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
		
		 String nombre;
		 String primerApellido;
		 String segundoApellido;
		 int edad;
		 double nota1=0;
		 String materia;
		 String nombre1=null;
		 String primerApellido1=null;
		 String segundoApellido1=null;
		 int edad1=0;
		 String nombre2=null;
		 String primerApellido2=null;
		 String segundoApellido2=null;
		 int edad2=0;
		 double nota2=0;
		 String nombre3=null;
		 String primerApellido3=null;
		 String segundoApellido3=null;
		 int edad3=0;
		 double nota3=0;
		 int retorno=0;
		
	do {
		try {
		
			
		System.out.println("bienvenido este programa muestra el nombre del profesor y los estudiantes a su cargo  \n");
		System.out.println("ingrese el nombre del profesor \n");
		nombre=sc.next();
		System.out.println("ingrese el primer apellido del profesor \n");
		primerApellido=sc.next();
		System.out.println("ingrese el segundo apellido del profesor \n");
		segundoApellido=sc.next();
		do {	
		System.out.println("ingrese la edad del profesor\n");
		edad=sc.nextInt();
		}while(edad<0);

		System.out.println("ingrese la asignatura que dicta \n");
		materia=sc.next();
		
		
			System.out.println("ingrese el nombre del estudiante \n");
			nombre1=sc.next();
			System.out.println("ingrese el primer apellido del estudiante \n");
			primerApellido1=sc.next();
			System.out.println("ingrese el segundo apellido del estudiante \n");
			segundoApellido1=sc.next();
			do {
			System.out.println("ingrese la edad del estudiante\n");
			edad1=sc.nextInt();
			}while(edad<0);
			do {
			System.out.println("ingrese la nota del estudiante \n");
			nota1=sc.nextDouble();
			}while(nota1<0 || nota1>5);
			
			System.out.println("ingrese el nombre del estudiante \n");
			nombre2=sc.next();
			System.out.println("ingrese el primer apellido del estudiante \n");
			primerApellido2=sc.next();
			System.out.println("ingrese el segundo apellido del estudiante \n");
			segundoApellido2=sc.next();
			do {
				System.out.println("ingrese la edad del estudiante\n");
				edad2=sc.nextInt();
				}while(edad<0);
				do {
				System.out.println("ingrese la nota del estudiante \n");
				nota2=sc.nextDouble();
				}while(nota2<0 || nota2>5);
			
			System.out.println("ingrese el nombre del estudiante \n");
			nombre3=sc.next();
			System.out.println("ingrese el primer apellido del estudiante \n");
			primerApellido3=sc.next();
			System.out.println("ingrese el segundo apellido del estudiante \n");
			segundoApellido3=sc.next();
			
			do {
				System.out.println("ingrese la edad del estudiante\n");
				edad3=sc.nextInt();
				}while(edad<0);
				do {
				System.out.println("ingrese la nota del estudiante \n");
				nota3=sc.nextDouble();
				}while(nota3<0 || nota3>5);;
			
			
	 } catch (Exception e) {
		 
         System.out.println("Error: ingrese nombres validos, apellidos validos, numeros con coma");
        
              return;
     }	
		 
		
		
		profesor profesor =new profesor(nombre,primerApellido,segundoApellido,edad,materia);
		
		profesor.mostrardatos();
		
		System.out.println("\nlos estudiantes a su cargo son: \n");
		
       estudiante estudiante =new estudiante(nombre1,primerApellido1,segundoApellido1,edad1,nota1);
		
		estudiante.mostrardatos3(); 
		
		estudiante estudiante1 =new estudiante(nombre2,primerApellido2,segundoApellido2,edad2,nota2);
		
		estudiante1.mostrardatos3(); 
		
		estudiante estudiante2 =new estudiante(nombre3,primerApellido3,segundoApellido3,edad3,nota3);
		
		estudiante2.mostrardatos3(); 
		
		System.out.println("\npara realizar una nueva lista ingrese 1 - para salir del programa ingrese 2\n");
		retorno=sc.nextInt();
		
	}while(retorno==1);
	
	}
}
	
