/*TEMA :PARCIAL 2
 * FECHA; 10/05/23
 * NOMBRE: KEVIN JULIAN NEISA GONZALEZ
 */
package logica;

public class ValorF extends IntComp{
	
	private double presente;
	private double interes;
	private double tiempo;
	
	
	
	
	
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



	public double getTiempo() {
		return tiempo;
	}



	public void setTiempo(int tiempo) {
		this.tiempo = tiempo;
	}



	public ValorF(double presente, double interes, double tiempo) {
		this.presente = presente;
		this.interes = interes;
		this.tiempo = tiempo;
	}



	public double calcular (double presente, double interes, double tiempo) {
		return presente*Math.pow((1+interes), tiempo);
	}

}
