/*TEMA :PARCIAL 2
 * FECHA; 10/05/23
 * NOMBRE: KEVIN JULIAN NEISA GONZALEZ
 */
package logica;

public class Tiempo extends IntComp{
	// VARIABLES DE INSTANCIA
	private double futuro;
	private double presente;
	private double interes;
	
	
	
	
	public double getFuturo() {
		return futuro;
	}



	public void setFuturo(double futuro) {
		this.futuro = futuro;
	}



	public double getPresente() {
		return presente;
	}



	public void setPresente(double presente) {
		this.presente = presente;
	}



	public double getInteres() {
		return interes;
	}



	public void setInteres(double interes) {
		this.interes = interes;
	}



	public Tiempo(double futuro, double presente, double interes) {
		
		this.futuro = futuro;
		this.presente = presente;
		this.interes = interes;
	}



	public double calcular (double futuro, double presente, double interes) {
		return Math.log(futuro/presente/Math.log(1+interes));
	}

}
