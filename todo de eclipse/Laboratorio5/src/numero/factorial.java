package numero;

public class factorial {
	
	private int numero;
	
	
	
	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	
	int Factorial() {
        int factorial = 1;
        for (int i = 1; i <= numero; i++) {
            factorial *= i;
        }
        return factorial;
    }
        
   double RaizCuadrada() {
            return Math.sqrt(numero);
        }
   double LogaritmoNatural() {
       return Math.log(numero);
   }
    
}
