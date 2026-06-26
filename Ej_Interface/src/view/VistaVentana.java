package view;

import java.util.Scanner;


import javax.swing.JOptionPane;

public class VistaVentana {
	
	
	public VistaVentana () {

	}
	
	public String leerDato(String mensaje) {
		String dato = JOptionPane.showInputDialog(mensaje);
		return dato;
	}
	
	public void mostarInformacion(String mensaje) {
		JOptionPane.showMessageDialog(null, mensaje, "INFORMACI�N", JOptionPane.INFORMATION_MESSAGE);
	}
}
