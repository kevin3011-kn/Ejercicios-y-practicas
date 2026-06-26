package co.edu.udistrital.model;

public abstract class Persona {
	
	protected String nombre;
	protected int edad;
	
	public Persona(String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	public String determinarClasificacion() {
		if(edad >= 18) {
			return "Adulto";
		}else {
			return "Joven";
		}
	}
	
	public abstract String calcularCansancio();

	@Override
	public String toString() {
		return "Nombre= " + nombre + "\nEdad= " + edad ;
	}
	
}
