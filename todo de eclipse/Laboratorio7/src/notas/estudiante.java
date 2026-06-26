package notas;

public class estudiante{
	private String nombre;
    private String apellido;
    private double nota1;
    private double nota2;
    private double examenFinal;
    
    public estudiante(String nombre, String apellido, double nota1, double nota2, double examenFinal) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.examenFinal = examenFinal;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public double getNota1() {
        return nota1;
    }
    
    public double getNota2() {
        return nota2;
    }
    
    public double getExamenFinal() {
        return examenFinal;
    }
    
    public double getNotaDefinitiva() {
        return (nota1 * 0.3) + (nota2 * 0.3) + (examenFinal * 0.4);
    }

}
