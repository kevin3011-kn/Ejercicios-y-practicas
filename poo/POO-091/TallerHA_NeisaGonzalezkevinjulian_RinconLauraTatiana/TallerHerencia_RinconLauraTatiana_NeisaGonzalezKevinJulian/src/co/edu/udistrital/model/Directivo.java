package co.edu.udistrital.model;

public class Directivo extends Empleado {
 
    private int area;
    private int añosexperiencia;

  
    	
    public Directivo(String nombre, int edad, int cedula, double salario,
			 int area, int añosexperiencia) {
		super(nombre, edad, cedula, salario);
		this.area = area;
		this.añosexperiencia = añosexperiencia;
	}

	// Getters y setters 													++	    

	

	
	public String calcularSalario() {
		if(area>=5 && añosexperiencia>=15) {
			return "Aumento de un 35%" + "\nAumento "+salario*0.35+"\nTotal:"+(salario+(salario*0.35));
		}
		else if (area>=3 && añosexperiencia>=10 ) {
			
			return"Aumento de un 25%" + "\nAumento "+salario*0.25+"\nTotal:"+(salario+(salario*0.25));
		}
		
		else {
			return"Aumento de un 15%" + "\nAumento "+salario*0.15+"\nTotal:"+(salario+(salario*0.15));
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

	@Override
    public String toString() {
        return super.toString() + "\nAños de Experiencia=" 
        		+"\nArea=" + area;
	}
}


	






	
		
	
 