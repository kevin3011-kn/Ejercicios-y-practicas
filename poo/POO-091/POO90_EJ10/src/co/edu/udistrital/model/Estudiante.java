package co.edu.udistrital.model;

public class Estudiante extends Persona{

	private int creditos;
	
	public Estudiante(String nombre, int edad, int creditos) {
		super(nombre, edad);
		this.creditos = creditos;
	}

	public int getCreditos() {
		return creditos;
	}

	public void setCreditos(int creditos) {
		this.creditos = creditos;
	}
	
	@Override
	public String determinarClasificacion() {
		if(creditos <= 10) {
			return "Dormilon";
		}else if(creditos >10 && creditos <= 18){
			return "Juicioso";
		}else {
			return "IDIOTA";
		}
	}

	@Override
	public String toString() {
		return super.toString() + "\nCreditos= " + creditos;
	}

}
