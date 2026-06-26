package divisores;

public class numdivisor {
	int  num;
	
		int resultado(int  num) {
			
			for (int i = 2; i < num / 2; i++) {
			    
			    if (num % i == 0) {
			    	System.out.println("encontramos el divisor"+" " + i);
			    }
			    else if(num%i==1) {
			    	System.out.println("no se encuentran valores enteros divisbles");
			    }
			    else {
			    	i+=1;
			
			    	}
		

		 
		 
		
	}
			return num;
}
}
