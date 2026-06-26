package co.edu.udistrital.view;

import java.util.Scanner;

public class VistaConsola {
	
	private Scanner leer;
	
	public VistaConsola() {
		leer = new Scanner(System.in);
	}
	
	public void mostraInformacion(String mensaje) {
		System.out.println(mensaje);
	}
	
	public int leerDatoEntero(String mensaje) {
		System.out.println(mensaje);
		int dato = leer.nextInt();
		return dato;
	}
	
	public String leerDatoCadenaCaracteres(String mensaje) {
		System.out.println(mensaje);
		String dato = leer.nextLine();
		return dato;
	}

}