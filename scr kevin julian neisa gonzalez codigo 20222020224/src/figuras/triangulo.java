package figuras;

public class triangulo extends figura{

   public double area(int base, int altura) {
		
		return (base*altura)/2;
}

	
	public double perimetro(int lado1, int lado2, int lado3, int z) {
		
		return lado1+lado2+lado3;
	}


}
