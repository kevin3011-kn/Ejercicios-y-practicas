package figuras;

public class circulo extends figura {
	
	

	public double area(double radio ,double y) {
		
		return Math.PI*Math.pow(radio, 2);
}

	
	public double perimetro(double radio,double y, double j) {
		
		return (radio*2)*Math.PI;
	}



}