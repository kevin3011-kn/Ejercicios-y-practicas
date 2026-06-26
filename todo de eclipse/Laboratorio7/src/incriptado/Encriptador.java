package incriptado;

public class Encriptador {
private int desplazamiento; // Cantidad de letras que se desplazarán en el alfabeto
    
    public Encriptador() {
        this.desplazamiento = 3;
    }
    
    public String encriptar(String palabra) {
        // Convertir la palabra a un arreglo de caracteres
        char[] caracteres = palabra.toCharArray();
        
        // Encriptar la palabra usando el método Julio César
        for (int i = 0; i < caracteres.length; i++) {
            // Si el carácter es una letra minúscula
            if (caracteres[i] >= 'a' && caracteres[i] <= 'z') {
                caracteres[i] = (char)('a' + (caracteres[i] - 'a' + desplazamiento) % 26);
            }
            // Si el carácter es una letra mayúscula
            else if (caracteres[i] >= 'A' && caracteres[i] <= 'Z') {
                caracteres[i] = (char)('A' + (caracteres[i] - 'A' + desplazamiento) % 26);
            }
        }
        
        // Convertir el arreglo de caracteres a una cadena y devolver la palabra encriptada
        return new String(caracteres);
    }

}
