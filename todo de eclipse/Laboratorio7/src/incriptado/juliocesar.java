package incriptado;

import java.util.Scanner;

public class juliocesar {
	 public static void main(String[] args) {
	        @SuppressWarnings("resource")
			Scanner scanner = new Scanner(System.in);
	        
	        // Pedir la palabra a encriptar
	        System.out.print("Ingrese una palabra para encriptar: ");
	        String palabra = scanner.nextLine();
	        
	        // Crear un objeto de la clase Encriptador
	        Encriptador encriptador = new Encriptador();
	        
	        // Encriptar la palabra usando el método de la clase Encriptador
	        String palabraEncriptada = encriptador.encriptar(palabra);
	        
	        // Mostrar la palabra original y la palabra encriptada
	        System.out.printf("Palabra original: %s\nPalabra encriptada: %s", palabra, palabraEncriptada);
	    }
}
