package numprimo;

public class calculonumeros {
	
	int  num;
	
	int resultado(int  num) {

		if (num == 0 || num == 1 || num == 4) {
			
			System.out.println("no es primo");
		    
		  }
		if(num==2 || num==3||num==5) {
			System.out.println(" es un numero primo");
		}
		
		 for (int i = 2; i < num / 2; i++) {
		    
		    if (num % i == 0) {
		    	System.out.println("no es primo");
		    }
		    else {
				  System.out.println("es un numero primo");
		
		    	}
	

		 }
		 
		return num;
	}
}

