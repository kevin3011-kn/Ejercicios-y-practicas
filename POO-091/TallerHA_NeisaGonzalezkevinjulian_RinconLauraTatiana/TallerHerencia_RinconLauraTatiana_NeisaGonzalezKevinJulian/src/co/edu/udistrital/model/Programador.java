package co.edu.udistrital.model;

public class Programador extends Empleado {
	
    private String lenguajeDominante;
    private int lineasCodigoPorHora;


    

	public Programador(String nombre, int edad, int cedula, double salario, String lenguajeDominante,
			int lineasCodigoPorHora) {
		super(nombre, edad, cedula, salario);
		this.lenguajeDominante = lenguajeDominante;
		this.lineasCodigoPorHora = lineasCodigoPorHora;
	}

	// Getters y setters 
    public String getLenguajeDominante() {
		return lenguajeDominante;
	}

	public void setLenguajeDominante(String lenguajeDominante) {
		this.lenguajeDominante = lenguajeDominante;
	}

	public int getLineasCodigoPorHora() {
		return lineasCodigoPorHora;
	}

	public void setLineasCodigoPorHora(int lineasCodigoPorHora) {
		this.lineasCodigoPorHora = lineasCodigoPorHora;
	}
	
	
	public String calcularSalario() {
		if(lineasCodigoPorHora>500 ) {
			return "Aumento de un 35%" + "\nAumento "+salario*0.35+"\nTotal:"+(salario+(salario*0.35));
		}
		else if (lineasCodigoPorHora<=500 && lineasCodigoPorHora>250 ) {
			return"aumento del 25%" + "\nAumento "+salario*0.25+"\nTotal:"+(salario+(salario*0.25));
		}
		
		else {
			return "Aumento del 15%"+ "\nAumento "+salario*0.15+"\nTotal:"+(salario+(salario*0.15));
		}
	}
	

    @Override
    public String toString() {
        return super.toString() + "\nLenguajeDominante=" + lenguajeDominante 
        		+"\n LineasCodigoPorHora=" + lineasCodigoPorHora;
    }


	
}
