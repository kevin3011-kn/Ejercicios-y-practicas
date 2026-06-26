package palindroma;

import java.util.Scanner;

public class main {
	
	 public static void main(String[] args) {
	        @SuppressWarnings("resource")
			Scanner scanner = new Scanner(System.in);
	        System.out.println("Ingrese una frase:");
	        String frase = scanner.nextLine();
	        Palindromo palindromo = new Palindromo(frase);
	        if (palindromo.esPalindromo()) {
	            System.out.println("La frase es un palíndromo.");
	        } else {
	            System.out.println("La frase no es un palíndromo.");
	        }
	    }

}
