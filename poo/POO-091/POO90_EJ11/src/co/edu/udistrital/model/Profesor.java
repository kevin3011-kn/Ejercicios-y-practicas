package co.edu.udistrital.model;

public class Profesor extends Persona{

	private String facultad;
	private int horasClase;
	
	public Profesor(String nombre, int edad, String facultad, int horasClase) {
		super(nombre, edad);
		this.facultad = facultad;
		this.horasClase = horasClase;
	}

	public String getFacultad() {
		return facultad;
	}

	public void setFacultad(String facultad) {
		this.facultad = facultad;
	}

	public int getHorasClase() {
		return horasClase;
	}

	public void setHorasClase(int horasClase) {
		this.horasClase = horasClase;
	}
	
	@Override
	public String determinarClasificacion() {
		if(horasClase > 16) {
			return "Esclavo";
		}else {
			return "Buena vida";
		}
	}

	@Override
	public String toString() {
		return super.toString() + "\nFacultad= " + facultad + "\nHoras Clase= " + horasClase;
	}

	@Override
	public String calcularCansancio() {
		if(horasClase > 16) {
			return "Muerto";
		}else {
			return "Paseo";
		}
	}
	
}
