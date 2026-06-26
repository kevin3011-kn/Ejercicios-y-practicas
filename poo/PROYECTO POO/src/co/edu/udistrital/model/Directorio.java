package co.edu.udistrital.model;


import java.util.ArrayList;



import javax.swing.JOptionPane;

public class Directorio {
		
	private ArrayList<Persona> directorio;



		
		public Directorio() {
			
			
			directorio = new ArrayList<Persona>();
				
		}
		
		
		
		public void ingresarDatos(String Genero, String nombre, String apellido, String direccion, String telefono, String email) {
			
			String usuario = "nombre.charAt(0)+nombre.charAt(1)+nombre.charAt(2)+apellido.charAt(0)+apellido.charAt(1)+apellido.charAt(2)";
			String Contraseña ="nombre.charAt(0)+apellido.charAt(0) + telefono";
			
			Persona x;

			x = new Persona(Genero,nombre,apellido,direccion,telefono,email,usuario,Contraseña);
			
			directorio.add(x);
			
		}
		
	
		
			
		
		
		
		
	
		
	

		public ArrayList<Persona> getDirectorio() {
			return directorio;
		}

		public void setDirectorio(ArrayList<Persona> directorio) {
			this.directorio = directorio;
		}

}
