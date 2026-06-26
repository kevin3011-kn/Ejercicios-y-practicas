package co.edu.udistrital.controller;




import co.edu.udistrital.model.Consultor;
import co.edu.udistrital.model.Directivo;
import co.edu.udistrital.model.Empleado;
import co.edu.udistrital.model.Programador;


public class Controller {
	
		
		private int cantidad;
		private Empleado directorio[];
		
		public Controller() {		
			cantidad= 0;
			directorio = new Empleado[10];
			funcionar();
		}
	
	public void funcionar() {
		

		Empleado a = new Programador("pedro", 38, 10002474, 2000000,"python", 600);
		directorio[0] = a;
		cantidad++;
		
		directorio[1] = new Consultor("carmen", 55, 4567843, 2500000,12,6);
		cantidad++;
		
		directorio[2] = new Directivo("Alfonso ", 47, 53846485 , 3000000, 4, 5);
		cantidad++;
		
		for (int i = 0; i < cantidad; i++) {
			System.out.println(directorio[i]);
			System.out.println("Clasificación: " + directorio[i].calcularSalario());
			
			System.out.println("__________________________________");
		}
	}
}

   
        