package co.edu.udistrital.model;

public class Directivo extends Empleado {
 
    private int area;
    private int añosexperiencia;
    private int salario = 5000000;

  
    	
    public Directivo(String nombre, int edad, int cedula,
			 int area, int añosexperiencia) {
		super(nombre, edad, cedula, añosexperiencia);
		this.area = area;
		this.añosexperiencia = añosexperiencia;
	}

	// Getters y setters 													++	    

	

	
	public String calcularSalario() {
		if(añosexperiencia>=8 && añosexperiencia<=12) {
			return "Aumento de un 30%" + "\nAumento "+salario*0.30+"\nTotal:"+(salario+(salario*0.30));
		}
		else if (añosexperiencia>12 ) {
			
			return"Aumento de un 50%" + "\nAumento "+salario*0.50+"\nTotal:"+(salario+(salario*0.50));
		}
		
		else {
			return"no tiene aumento"+"\nTotal:"+salario;
		}
	}
	
	public int getArea() {
		return area;
	}

	public void setArea(int area) {
		this.area = area;
	}

	public int getAñosexperiencia() {
		return añosexperiencia;
	}

	public void setAñosexperiencia(int añosexperiencia) {
		this.añosexperiencia = añosexperiencia;
	}
	

	public int getSalario() {
		return salario;
	}

	public void setSalario(int salario) {
		this.salario = salario;
	}

	@Override
    public String toString() {
        return super.toString() + "\nAños de Experiencia=" + añosexperiencia
        		+"\nArea=" + area;
	}
}


	
