package palindroma;

public class Palindromo {
	
	
	    private String frase;

	    public Palindromo(String frase) {
	        this.frase = frase;
	    }

	    public boolean esPalindromo() {
	        String fraseSinEspacios = this.frase.replaceAll("\\s+", "").toLowerCase();
	        int longitud = fraseSinEspacios.length();
	        for (int i = 0; i < longitud / 2; i++) {
	            if (fraseSinEspacios.charAt(i) != fraseSinEspacios.charAt(longitud - 1 - i)) {
	                return false;
	            }
	        }
	        return true;
	    }
}

