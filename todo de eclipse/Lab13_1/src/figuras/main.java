package figuras;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
public static void main (String args[] ){
		
		
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
		
		int retorno=0;
		do {
		System.out.println("bienvenido este programa realiza una aplicacion geometrica  \n");
		try {
		System.out.println("ingrese el area y perimetro que desea calcular \n");
		System.out.println("1.circulo  \n");
		System.out.println("2.rectangulo \n");
		System.out.println("3.triangulo \n");
		System.out.println("4.cuadrado \n");
		int opcion=sc.nextInt();
		
		switch(opcion) {
		
		case 1: 
			System.out.println("ingrese el radio del circulo \n");
			double radio=sc.nextInt();
			
			circulo area1 = new circulo();
			circulo perimetro1 = new circulo();
			
			System.out.println("el area del ciculo es:"+area1.area(radio, 0));
			System.out.println("el perimetro del ciculo es:"+perimetro1.perimetro(radio, 0, 0));
			break;
		case 2: 
			System.out.println("ingrese la base y la altura  \n");
			double base=sc.nextInt();
			double altura=sc.nextInt();
			
			
			
			rectangulo area2 = new rectangulo();
			rectangulo perimetro2 = new rectangulo();
			
			System.out.println("el area del ciculo es:"+area2.area(base, altura));
			System.out.println("el perimetro del ciculo es:"+perimetro2.perimetro(base, altura, 0));
			break;
		case 3: 
			System.out.println("ingrese la base y la altura \n");
			double base1=sc.nextInt();
			double altura1=sc.nextInt();
			
			System.out.println("ingrese los 3 lados del triangulo \n");
			double lado1=sc.nextInt();
			double lado2=sc.nextInt();
			double lado3=sc.nextInt();
			
			triangulo area3 = new triangulo();
			triangulo perimetro3 = new triangulo();
			
			System.out.println("el area del ciculo es:"+area3.area(base1, altura1));
			System.out.println("el perimetro del ciculo es:"+perimetro3.perimetro(lado1, lado2, lado3));
			break;
		case 4: 
			System.out.println("ingrese la base y la altura  \n");
			double base2=sc.nextInt();
			double altura2=sc.nextInt();
			

			cuadrado area4 = new cuadrado();
			cuadrado perimetro4 = new cuadrado();
			
			System.out.println("el area del ciculo es:"+area4.area(base2, altura2));
			System.out.println("el perimetro del ciculo es:"+perimetro4.perimetro(base2, altura2, 0));
		break;
		}
		
		System.out.println("para realizar una nueva aplicacion geometrica oprima 1 - para salir oprima 2");
		retorno=sc.nextInt();
		}catch(NumberFormatException e) {
			System.out.println("error ingrese solo numeros");
		}
		catch(InputMismatchException e2) {
			System.out.println("error ingrese solo numeros");
		}
}while(retorno==1);

		}	
}

