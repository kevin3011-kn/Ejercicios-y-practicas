package co.edu.udistrital.model;

public class Persona {
	private String nombre;
	private String alias;
	private int edad;
	private double estatura;
	private String estado;
	
	public Persona(String nombre, String alias, int edad, double estatura) {
        this.nombre = nombre;
        this.alias = alias;
        this.edad = edad;
        this.estatura = estatura;
        this.estado = "disponible"; 

    }
	public boolean cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
		return false;
    }

    public boolean estaDisponible() {
    	
    	
        return estado.equals("disponible");
    }
	
   
	
	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getAlias() {
		return alias;
	}


	public void setAlias(String alias) {
		this.alias = alias;
	}


	public int getEdad() {
		return edad;
	}


	public void setEdad(int edad) {
		this.edad = edad;
	}


	public double getEstatura() {
		return estatura;
	}


	public void setEstatura(double estatura) {
		this.estatura = estatura;
	}
	
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	public String mostrardatos() {
			
	return "Persona nombre=" + nombre + "\nalias=" + alias + "\nedad=" + edad + "\nestatura=" + estatura
			+ "\nestado= Comprometido(a)";
	
}

	@Override
	public String toString() {
		return "Persona nombre=" + nombre + "\nalias=" + alias + "\nedad=" + edad + "\nestatura=" + estatura
				+ "\nestado=" + estado ;
	}
	
	
	
}



