package co.edu.udistrital.model;

public class Programador extends Empleado {
	
    private String lenguajeDominante;
    private int lineasCodigoPorHora;
    private int salario = 1500000;


    

	public Programador(String nombre, int edad, int cedula, String lenguajeDominante,
			int lineasCodigoPorHora) {
		
		super(nombre, edad, cedula, lineasCodigoPorHora);
		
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
	
	
	
	public int getSalario() {
		return salario;
	}

	public void setSalario(int salario) {
		this.salario = salario;
	}

	public String calcularSalario() {
		if(lineasCodigoPorHora>=500 && lineasCodigoPorHora<1000 ) {
			return "Aumento de un 20%" + "\nAumento "+salario*0.20+"\nTotal:"+(salario+(salario*0.20));
		}
		else if (lineasCodigoPorHora>=1000) {
			return"aumento del 40%" + "\nAumento "+salario*0.40+"\nTotal:"+(salario+(salario*0.40));
		}
		
		else {
			return "no tiene aumento"+"\nTotal:"+salario;
		}
	}
	

    @Override
    public String toString() {
        return super.toString() + "\nLenguajeDominante=" + lenguajeDominante 
        		+"\n LineasCodigoPorHora=" + lineasCodigoPorHora + "\nSalario="+salario;
    }


	
}
