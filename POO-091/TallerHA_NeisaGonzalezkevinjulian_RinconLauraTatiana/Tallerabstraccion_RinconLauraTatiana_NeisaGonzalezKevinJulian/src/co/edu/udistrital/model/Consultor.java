package co.edu.udistrital.model;

public class Consultor extends Empleado {
    private int aniosExperiencia;
    private int equiposDesarrolloLiderados;
    private int salario = 3000000;

   

    public Consultor(String nombre, int edad, int cedula, int aniosExperiencia,
			int equiposDesarrolloLiderados) {
		super(nombre, edad, cedula, equiposDesarrolloLiderados);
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
	

	public int getSalario() {
		return salario;
	}

	public void setSalario(int salario) {
		this.salario = salario;
	}

	public String calcularSalario() {
		if(equiposDesarrolloLiderados>=5 && equiposDesarrolloLiderados>=8) {
			return "Aumento de un 25%" + "\nAumento "+salario*0.25+"\nTotal:"+(salario+(salario*0.25));
		}
		else if (equiposDesarrolloLiderados>8 ) {
			
			return"Aumento de un 50%" + "\nAumento "+salario*0.50+"\nTotal:"+(salario+(salario*0.50));
		}
		
		else {
			return "no tiene aumento"+"\nTotal:"+salario;
		}
	}
    

    @Override
    public String toString() {
        return super.toString() + "\nAñosExperiencia=" + aniosExperiencia 
        		+"\nEquiposDesarrolloLiderados=" + equiposDesarrolloLiderados + "\nSalario="+salario ;
    }

	

	
}

