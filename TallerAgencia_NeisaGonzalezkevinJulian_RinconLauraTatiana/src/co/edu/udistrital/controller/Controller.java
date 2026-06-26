package co.edu.udistrital.controller;
import co.edu.udistrital.model.Persona;
import co.edu.udistrital.view.VistaConsola;
import co.edu.udistrital.view.VistaVentana;
import co.edu.udistrital.model.Mujer;
import co.edu.udistrital.model.Hombre;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.JOptionPane;
public class Controller {
	
	Scanner sc = new Scanner( System.in);
	
 //private VistaConsola vista;
private VistaVentana vista2;
private Persona lista[];
private int cantidad;
private int numero ;



	
	public Controller() {
		
		cantidad =0;
		numero = 1;
		vista2 = new VistaVentana();
		lista = new Persona[10];
		funcionar();
	}
	public void funcionar() {
		
		
		JOptionPane.showMessageDialog(null,"BIENVENIDO A CUPIDO EXPRESS \n");
		
		JOptionPane.showMessageDialog(null,"Esta es la lista de registro\n");
		
		
		
		

		Persona a = new Hombre("Davis", "El precioso", 32, 1.85, 1200000);
		lista[0] = a;
		cantidad++;
		
		
		lista[1] = new Mujer("zaray", "la toxica", 23, 0, "no");
		cantidad++;
		
		lista[2] = new Mujer("valentina", "gatita69", 33,1.60, "si");
		cantidad++;
		
		for (int i = 0; i < cantidad; i++) {
			JOptionPane.showMessageDialog(null,"\nparticipante numero" + numero ++ +"\n"+"\n"+lista[i]);
			
			
			
			System.out.println("__________________________________");
		
	}
		
		String dato = JOptionPane.showInputDialog("\n¿Desea escoger algun participanten?\n");
		
		
		if (dato.equals("1")) {
			
			JOptionPane.showMessageDialog(null,a.mostrardatos() );
			
			
			JOptionPane.showMessageDialog(null,lista[1]);
			
			
			JOptionPane.showMessageDialog(null,lista[2] );
			
			
			
			
	}
		
		else if(dato.equals("2")) {
		
			
			JOptionPane.showMessageDialog(null,lista[0]);
			
			
			JOptionPane.showMessageDialog(null,lista[1].mostrardatos() );
			
			
			JOptionPane.showMessageDialog(null,lista[2] );
			
		}
		
		else if(dato.equals("3")) {
			
			JOptionPane.showMessageDialog(null,lista[0]);
			
			
			JOptionPane.showMessageDialog(null,lista[1]);
			
			
			JOptionPane.showMessageDialog(null,lista[2].mostrardatos()  );
			
		}


	

	}
}
