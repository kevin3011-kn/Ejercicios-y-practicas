package lab10;

public class calculo {
	
	private int n;
    private int factorial = 1;
    
    

  public int getN() {
		return n;
	}



	public void setN(int n) {
		this.n = n;
	}



	public int getFactorial() {
		return factorial;
	}



	public void setFactorial(int factorial) {
		this.factorial = factorial;
	}



void resultado(int n) {
	   
	   for (int j = n; j >=1; j--) {
       
       	
       	System.out.print(+j+"x");
	   }
	   
   }
	   
       	
	  
	 int resultado1(int n) {
		   
		   for (int j = n; j >=1; j--) {
	       
			   factorial=factorial*j;
	       }
		return factorial;
  
}}
