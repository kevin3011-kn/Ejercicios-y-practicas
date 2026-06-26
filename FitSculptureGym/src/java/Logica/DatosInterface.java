
package Logica;

public interface DatosInterface {

    String getNombre();

    void setNombre(String nombre);

    String getEdad();

    void setEdad(String edad);

    String getPeso();

    void setPeso(String peso);

    String getAltura();

    void setAltura(String altura);

    String getMusculo();

    void setMusculo(String musculo);

    String calcularIMC();

    String generarRecomendaciones();

}

/*
 *Dependency Inversion Principle (DIP)
 *De esta manera, DatosRutina ya no depende de la clase concreta Datos, sino de la 
 *abstracción DatosInterface. Esto hace que el código sea más flexible y fácil de 
 *mantener, ya que puedes cambiar la implementación de DatosInterface sin tener que 
 *modificar DatosRutina.
 */
