package view;

import java.util.Scanner;

public class VistaConsola {
	
	private Scanner leer;
	
	public VistaConsola () {
		leer = new Scanner(System.in);
	}
	
	public String leerDato(String mensaje) {
		System.out.println(mensaje);
		String dato = leer.nextLine();
		return dato;
	}
	
	public void mostarInformacion(String mensaje) {
		System.out.println(mensaje);
	}
}