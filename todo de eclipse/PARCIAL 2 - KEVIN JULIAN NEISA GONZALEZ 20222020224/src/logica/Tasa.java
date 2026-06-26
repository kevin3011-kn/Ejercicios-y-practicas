/*TEMA :PARCIAL 2
 * FECHA; 10/05/23
 * NOMBRE: KEVIN JULIAN NEISA GONZALEZ
 */
package logica;

public class Tasa extends IntComp{
	
	// VARIABLES DE INSTANCIA
	private double futuro;
	private double tiempo;
	private double presente;
	

//METODOS GET Y SET
	
	public double getFuturo() {
		return futuro;
	}



	public void setFuturo(double futuro) {
		this.futuro = futuro;
	}



	public double getTiempo() {
		return tiempo;
	}



	public void setTiempo(int tiempo) {
		this.tiempo = tiempo;
	}



	public double getPresente() {
		return presente;
	}



	public void setPresente(double presente) {
		this.presente = presente;
	}


//CONTRUCTOR
	public Tasa(double futuro, double tiempo, double presente) {
	
		this.futuro = futuro;
		this.tiempo = tiempo;
		this.presente = presente;
	}


//METODO ABSTARCTO
	
	public double calcular (double futuro, double tiempo, double presente) {
		
		return Math.pow(((futuro/presente)-1),1/tiempo);
	}

}
