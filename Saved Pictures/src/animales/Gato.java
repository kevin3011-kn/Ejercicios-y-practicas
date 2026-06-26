package animales;

public class Gato  {
	
	String nombre;
	int edad;
	
	public Gato(String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
	}
	
	public static void sonido () {
		
		System.out.println("¡Miau!");
		
	}
	public static void dormir (String nombre) {
		
		System.out.println(nombre);
		
	}
	public static void comer () {
		
		System.out.println("¨Que rica esta la comida¨");
	
}

}
