package calculadora;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class angulos {
	public static void main(String arg[]) throws IOException{
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
		
		operaciones opcion1=new operaciones();
		operaciones opcion2=new operaciones();
		operaciones opcion3=new operaciones();
		
		int funcion1=0;
		int retorno=0;
		int retorno1=0;
		
		do {
		
		System.out.print("\nBienvenidos, este programa calcula el seno, coseno y tangente de un angulo "+"\n");
	    System.out.print("\ningrese lo que desea calcular\n");
	    System.out.print("\n1.seno\n");	    
	    System.out.print("\n2.coseno\n");
	    System.out.print("\n3.tangente\n");
	    
	    funcion1 = Integer.parseInt(in.readLine());
	    
	    switch(funcion1) {
		
		
		case 1:
			
		do {	
		System.out.println("ingrese el seno del angulo");
		opcion1.setSeno(Double.parseDouble(in.readLine()));
		
		opcion1.resultado1(funcion1);
		
		System.out.println("para realizar otra operacion ingrese 1/ para volver al menu principal ingrese 2 ");
		retorno = Integer.parseInt(in.readLine());
		}while(retorno==1);
	
		break;
		
		
		case 2: 
		
		do {

		System.out.println("ingrese el coseno del angulo");
		opcion2.setCoseno(Double.parseDouble(in.readLine()));
		
		opcion2.resultado2(funcion1);
		
		System.out.println("para realizar otra operacion ingrese 1/ para volver al menu principal ingrese 2 ");
		retorno = Integer.parseInt(in.readLine());
		}while(retorno==1);
		
		
		break;

	
		case 3:
		
		
		do {
		System.out.println("ingrese la tangente del angulo");
		opcion3.setTangente(Double.parseDouble(in.readLine()));
		
		opcion3.resultado3(funcion1);
		
		System.out.println("para realizar otra operacion ingrese 1/ para volver al menu principal ingrese 2 ");
		retorno = Integer.parseInt(in.readLine());
		}while(retorno==1);
	    
	    }
		
	    System.out.println(" para volver al menu principal ingrese 2 o 3 para salir del programa ");
		retorno1 = Integer.parseInt(in.readLine());
		
	   
		}while(retorno1==2);
		
		//despedida
		System.out.println("muchas gracias por utilizar nuestro programa");
		
		
	
	
	}

}
