package animales;

public class Perro {
	
	String nombre;
	int edad;
	
	public Perro(String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
	}
	
	public static void sonido () {
		
		System.out.println("¡Guau!");
		
	}
	public static void dormir (String nombre) {
		
		System.out.println(nombre);
		
	}
	public static void comer () {
		
		System.out.println("¨Que delicia de comida¨");
	
}
	
	

}
