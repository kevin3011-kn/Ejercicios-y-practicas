package empleado;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class bono {
	public static void main(String arg[]) throws IOException{
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
		
		cheque id = new cheque();
		cheque name = new cheque();
		cheque name2 = new cheque();
		cheque cuenta = new cheque();
        cheque total =new cheque();
        
        int retorno=0;
        
        do {
	
        System.out.print("\nBienvenidos, este programa despliega un cheque mensual de cada trabajador "+"\n");
        System.out.print("Ingrese la identificación del empleado: ");
        id.setIdentificacion(Integer.parseInt(in.readLine()));
        System.out.print("Ingrese el nombre del empleado: ");
        name.setNombre(String.valueOf(in.readLine()));
        System.out.print("Ingrese el apellido del empleado: ");
        name2.setApellido(String.valueOf(in.readLine()));
        System.out.print("Ingrese el salario mensual del empleado: ");
        cuenta.setSalario(Double.parseDouble(in.readLine()));
        
        System.out.print("datos del empleado: ");
        System.out.print("\nnombre: "+name.getNombre() );
        System.out.print("\napellido "+name2.getApellido() +"\n");
        total.total(cuenta.getSalario());
        
        System.out.print("desea realizar un nuevo cheque (oprima 1) / desea salir del programa oprima 2 ");
        retorno = Integer.parseInt(in.readLine());
        
        }while(retorno==1);
        
      //despedida
      	System.out.println("\nmuchas gracias por utilizar nuestro programa");
       
        
        
    
	}
}


