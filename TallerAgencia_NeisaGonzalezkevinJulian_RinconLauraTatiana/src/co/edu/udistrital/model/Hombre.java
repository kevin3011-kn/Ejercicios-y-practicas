package co.edu.udistrital.model;

public class Hombre extends Persona {
    private int ingresosMensuales;

    public Hombre(String nombre, String alias, int edad, double estatura, int ingresosMensuales) {
        super(nombre, alias, edad, estatura);
        this.ingresosMensuales = ingresosMensuales;
    }

    public double getIngresosMensuales() {
		return ingresosMensuales;
	}

	public void setIngresosMensuales(int ingresosMensuales) {
		this.ingresosMensuales = ingresosMensuales;
	}
	
	public String mostrarIngresos() {
		
		return "Hombre ingresosMensuales=" + ingresosMensuales;
		
	}

	@Override
	public String toString() {
		return super.toString()+"\nHombre ingresosMensuales=" + ingresosMensuales ;
	}
	

	
}
