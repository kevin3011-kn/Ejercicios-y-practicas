package animales;

public class Caballo {
	
	String nombre;
	int edad;
	
	public Caballo(String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
	}
	
	public static void sonido () {
		
		System.out.println("¡Hiii,hiii!");
		
	}
	public static void dormir (String nombre) {
		
		System.out.println(nombre);
		
	}
	public static void comer () {
		
		System.out.println("¨Es un exelente pasto¨");
	
}

}
