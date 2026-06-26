package Banco;

public class InterfazCajero extends InterfazUsuario implements Transaccion{
	
	double deposito;

	public InterfazCajero(String nombre, String apellido, String fecha, double dinero, int monto) {
		super(nombre, apellido, fecha, dinero);
		this.deposito=deposito;
		
	}
	
	static double deposito(double monto) {
		return monto;
		
	}
	
	static double transferencia(double monto) {
		return monto;
		
	}
	
	static double retiro(double monto) {
		return monto;
		
	}
	
	static double Consulta(double monto) {
		return monto;
		
	}
	static double recarga(double monto, int numero) {
		return monto;
		
	}


}
