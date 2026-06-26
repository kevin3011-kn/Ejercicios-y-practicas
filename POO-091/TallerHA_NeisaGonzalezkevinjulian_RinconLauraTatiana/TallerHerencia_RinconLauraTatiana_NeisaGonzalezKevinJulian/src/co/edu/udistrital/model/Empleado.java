package co.edu.udistrital.model;

public abstract class Empleado {
	
    protected String nombre;
    protected int edad;
    protected int cedula;
    protected double salario;

    public Empleado(String nombre, int edad,int cedula,double salario) {
        this.nombre = nombre;
        this.edad = edad;
        this.cedula = cedula;
        this.salario = salario;
    }

    // Getters y setters 
    
    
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

	public int getCedula() {
		return cedula;
	}

	public void setCedula(int cedula) {
		this.cedula = cedula;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}
	
	public abstract String calcularSalario();

	@Override
    public String toString() {
        return "Nombre=" + nombre 
        		+"\nedad=" + edad 
        		+"\ncedula=" + cedula 
        		+"\nsalario=" + salario ;
    }
}
