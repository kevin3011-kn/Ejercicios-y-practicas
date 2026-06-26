package leycoseno;

public class formula {

	  	double ladoA;
	    double ladoB;
	    double ladoC;
	    
	    	
	    
	   
	    
	   double total =  Math.pow(ladoA, 2) + Math.pow(ladoB, 2) -(2*(ladoA*ladoB))*Math.sin(ladoC);
	    
	   
			
	   public double calcularArea() {
	        double s = (ladoA + ladoB + ladoC) / 2;
	        return Math.sqrt(s * (s - ladoA) * (s - ladoB) * (s - ladoC));
	    }

	    }
	        
	    
		

		
    



