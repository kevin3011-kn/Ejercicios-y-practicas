/*TEMA :PARCIAL 2
 * FECHA; 10/05/23
 * NOMBRE: KEVIN JULIAN NEISA GONZALEZ
 */
package logica;

public class ValorP extends IntComp {
	// VARIABLES DE INSTANCIA
	private double futuro;
	private double tasa;
	private double tiempo;
	
	
	
	
	public double getFuturo() {
		return futuro;
	}



	public void setFuturo(double futuro) {
		this.futuro = futuro;
	}



	public double getTasa() {
		return tasa;
	}



	public void setTasa(double tasa) {
		this.tasa = tasa;
	}



	public double getTiempo() {
		return tiempo;
	}



	public void setTiempo(int tiempo) {
		this.tiempo = tiempo;
	}



	public ValorP(double futuro, double tasa, int tiempo) {
		
		this.futuro = futuro;
		this.tasa = tasa;
		this.tiempo = tiempo;
	}



	public double calcular (double futuro, double tasa, double tiempo) {
		
		return futuro/Math.pow((1+tasa), tiempo);
	}
	
	

}
