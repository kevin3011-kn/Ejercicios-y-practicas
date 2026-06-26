package Lab15;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class ArchivoSerializable {
	
	 public static void main(String[] args) {
		 
		 String nombre;
		 int edad;
		 
		 
		 @SuppressWarnings("unused")
		Scanner sc =new Scanner(System.in);
		 
		 System.out.println("ingrese el nombre:");
		 nombre = sc.next();
		 System.out.println("ingrese la edad:");
		 edad = sc.nextInt();
		 
		 
	        Persona persona = new Persona(nombre, edad);
	        
	        // Serializar objeto en un archivo
	        try {
	            FileOutputStream fileOut = new FileOutputStream("persona.ser");
	            ObjectOutputStream out = new ObjectOutputStream(fileOut);
	            out.writeObject(persona);
	            out.close();
	            fileOut.close();
	      
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        
	        // Deserializar objeto desde un archivo
	        Persona personaDeserializada = null;
	        
	        try {
	            FileInputStream fileIn = new FileInputStream("persona.ser");
	            ObjectInputStream in = new ObjectInputStream(fileIn);
	            personaDeserializada = (Persona) in.readObject();
	            in.close();
	            fileIn.close();
	        } catch (IOException | ClassNotFoundException e) {
	            e.printStackTrace();
	        }
	        
	        // Imprimir los datos de la persona deserializada
	        if (personaDeserializada != null) {
	            System.out.println("Nombre: " + personaDeserializada.getNombre());
	            System.out.println("Edad: " + personaDeserializada.getEdad());
	        }
	    }

}
