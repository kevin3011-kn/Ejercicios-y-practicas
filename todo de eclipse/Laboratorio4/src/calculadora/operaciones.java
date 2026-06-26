package calculadora;

public class operaciones {

	private double programa;
	private double seno;
	private double coseno;
	private double tangente;
	
	
	
public double getPrograma() {
		return programa;
	}
	public void setPrograma(double programa) {
		this.programa = programa;
	}
	public double getSeno() {
		return seno;
	}
	public void setSeno(double seno) {
		this.seno = seno;
	}
	public double getCoseno() {
		return coseno;
	}
	public void setCoseno(double coseno) {
		this.coseno = coseno;
	}
	public double getTangente() {
		return tangente;
	}
	public void setTangente(double tangente) {
		this.tangente = tangente;
	}
	
	
	
double resultado1(double seno) {
	Math.sin(seno);
	System.out.println("el seno del angulo es"+ seno);
	return 0;
		
}
double resultado2(double coseno) {
	Math.cos(coseno);
	System.out.println("el coseno del anguloes:"+ coseno);
	return 0;
		
}
double resultado3(double tangente) {
	Math.tan(tangente);
	System.out.println("la tangente del angulo es:"+tangente);
	return 0;
		
}


	

		
		
}
