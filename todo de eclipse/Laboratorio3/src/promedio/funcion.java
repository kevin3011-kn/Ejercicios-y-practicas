package promedio;

public class funcion {
	
float num1;
float num2;
float num3;
float promedio;
	
	float resultado(float  num1, float num2,float num3) {
		
		num1=num1*30/100;
		num2=num2*30/100;
		num3=num3*40/100;
		
		promedio=num1+num2+num3;
		
		if(promedio>4.5 ) {
			
			System.out.println("felicidades va a llegar muy lejos");
		}
		else if(promedio>4.0 && promedio<=4.5) {
			System.out.println("ha estado super");
		}
		else if(promedio>=3.0 && promedio<=4.0) {
			System.out.println("pudo estar mejor");
		}
		else {
			System.out.println("has perdido");
		}
		
		
		
		
		
		
		
		
		return 0;
		
		
	}	
		
	}


