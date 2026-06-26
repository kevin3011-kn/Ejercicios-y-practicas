package Logica;

public class Sumar extends Calculadora {
	private double num1;
	private double num2;

	public Sumar (double a, double b) {
		this.num1=a;
		this.num2=b;
	}
	
	public double operacion() {
		double suma= num1+num2;
		return suma;
	}

}
