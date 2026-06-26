package figuras;

public class circulo extends figura {
	
	int radio;
	
	
	public double area(int radio ,int y) {
		
		return Math.PI*Math.pow(radio, 2);
}

	
	public double perimetro(int radio,int y, int j, int k) {
		
		return (radio*2)*Math.PI;
	}



}