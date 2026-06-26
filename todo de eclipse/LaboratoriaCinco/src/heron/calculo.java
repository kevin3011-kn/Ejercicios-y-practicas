package heron;

public class calculo {
	    private double ladoA;
	    private double ladoB;
	    private double ladoC;
	    
	   
	    
	    
	    public double getLadoA() {
			return ladoA;
		}

		public void setLadoA(double ladoA) {
			this.ladoA = ladoA;
		}

		public double getLadoB() {
			return ladoB;
		}

		public void setLadoB(double ladoB) {
			this.ladoB = ladoB;
		}

		public double getLadoC() {
			return ladoC;
		}

		public void setLadoC(double ladoC) {
			this.ladoC = ladoC;
		}

		public  calculo(double a, double b, double c) {
	        ladoA = a;
	        ladoB = b;
	        ladoC = c;
	    }
	    
	    public double calcularArea() {
	        double s = (ladoA + ladoB + ladoC) / 2;
	        return Math.sqrt(s * (s - ladoA) * (s - ladoB) * (s - ladoC));
	    }

}
