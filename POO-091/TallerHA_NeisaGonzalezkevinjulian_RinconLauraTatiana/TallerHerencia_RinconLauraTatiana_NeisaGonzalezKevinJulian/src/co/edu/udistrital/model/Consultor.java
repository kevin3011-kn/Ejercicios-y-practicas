package co.edu.udistrital.model;

public class Consultor extends Empleado {
    private int aniosExperiencia;
    private int equiposDesarrolloLiderados;

   

    public Consultor(String nombre, int edad, int cedula, double salario, int aniosExperiencia,
			int equiposDesarrolloLiderados) {
		super(nombre, edad, cedula, salario);
		this.aniosExperiencia = aniosExperiencia;
		this.equiposDesarrolloLiderados = equiposDesarrolloLiderados;
	}

	// Getters y setters 
    public int getAniosExperiencia() {
		return aniosExperiencia;
	}

	public void setAniosExperiencia(int aniosExperiencia) {
		this.aniosExperiencia = aniosExperiencia;
	}

	public int getEquiposDesarrolloLiderados() {
		return equiposDesarrolloLiderados;
	}

	public void setEquiposDesarrolloLiderados(int equiposDesarrolloLiderados) {
		this.equiposDesarrolloLiderados = equiposDesarrolloLiderados;
	}
	

	public String calcularSalario() {
		if(aniosExperiencia>=15 &&  equiposDesarrolloLiderados>=10) {
			return "Aumento de un 35%" + "\nAumento "+salario*0.35+"\nTotal:"+(salario+(salario*0.35));
		}
		else if (aniosExperiencia>=10 &&  equiposDesarrolloLiderados>=5 ) {
			
			return"Aumento de un 25%" + "\nAumento "+salario*0.25+"\nTotal:"+(salario+(salario*0.25));
		}
		
		else {
			return "Aumento de un 15%" + "\nAumento "+salario*0.15+"\nTotal:"+(salario+(salario*0.15));
		}
	}
    

    @Override
    public String toString() {
        return super.toString() + "\nAñosExperiencia=" + aniosExperiencia 
        		+"\nEquiposDesarrolloLiderados=" + equiposDesarrolloLiderados ;
    }

	

	
}
