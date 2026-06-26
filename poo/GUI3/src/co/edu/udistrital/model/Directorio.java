package co.edu.udistrital.model;

import java.util.ArrayList;

public class Directorio {

	private ArrayList<Persona> directorio;
	
	public Directorio() {
		directorio = new ArrayList<Persona>();
		cargarDatosIniciales();
	}
	
	public void cargarDatosIniciales() {
		Persona x; 
		
		x = new Persona("Luis", "Bogota", "Masculino", "3168899777", "luis@gmail.com", "h1");
		directorio.add(x);
		
		x = new Persona("Ana", "Cali", "Femenino", "3206554433", "anaperez@gmail.com", "m1");
		directorio.add(x);
		
		x = new Persona("Marcos", "Medellin", "Masculino", "3236895542", "mrios@hotmail.com", "h2");
		directorio.add(x);
		
		x = new Persona("Paola", "Bogota", "Femenino", "3258997744", "paola_torres@gmail.com", "m2");
		directorio.add(x);
		
		x = new Persona("Hugo", "Cali", "Masculino", "3245561989", "hugo@hotmail.com", "h3");
		directorio.add(x);
		
		x = new Persona("Martha", "Medellin", "Femenino", "3016524163", "mperez@gmail.com", "m3");
		directorio.add(x);
	}

	public ArrayList<Persona> getDirectorio() {
		return directorio;
	}

	public void setDirectorio(ArrayList<Persona> directorio) {
		this.directorio = directorio;
	}
	
}
