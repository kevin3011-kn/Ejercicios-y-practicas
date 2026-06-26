package co.edu.udistrital.model;

public class Mujer extends Persona {
    private String haTenidoDivorcios;

    public Mujer(String nombre, String alias, int edad, double estatura, String haTenidoDivorcios) {
        super(nombre, alias, edad, estatura);
        this.haTenidoDivorcios = haTenidoDivorcios;
    }

   
	public String isHaTenidoDivorcios() {
		return haTenidoDivorcios;
	}

	public void setHaTenidoDivorcios(String haTenidoDivorcios) {
		this.haTenidoDivorcios = haTenidoDivorcios;
	}
	

	@Override
	public String toString() {
		return super.toString()+"\nMujer haTenidoDivorcios=" + haTenidoDivorcios ;
	}


	
}
