package matematicas;

public class EcuacionSegundoGrado {
	private double a;
    private double b;
    private double c;

    public EcuacionSegundoGrado(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double[] solucion() throws Exception {
    	
        double discriminante = Math.pow(b, 2) - 4 * a * c;
        
        if (a == 0) {
        	
            throw new Exception("La ecuación no es de segundo grado");
        }
        if (discriminante < 0) {
        	
            throw new Exception("La ecuación no tiene soluciones reales");
        }
        double x1 = (-b + Math.sqrt(discriminante)) / (2 * a);
        double x2 = (-b - Math.sqrt(discriminante)) / (2 * a);
        
        return new double[] {x1, x2};

}}
