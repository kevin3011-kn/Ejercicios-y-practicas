package co.edu.udistrital.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import co.edu.udistrital.model.Numero;
import co.edu.udistrital.view.VentanaPrincipal;

public class Controller implements ActionListener {
	
	private VentanaPrincipal ventana;
	
	public Controller () {
		ventana = new VentanaPrincipal();
		asignarOyentes();
	}

	public VentanaPrincipal getVentana() {
		return ventana;
	}

	public void setVentana(VentanaPrincipal ventana) {
		this.ventana = ventana;
	}
	
	public void asignarOyentes() {
		
		ventana.getPanel().getBotonvalidar().addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		String comando =e.getActionCommand();
		
		if(comando.equals("Validar")) {
			
			String aux = ventana.getPanel().getCampo_numero().getText();
			int z = Integer.parseInt(aux);
			Numero num = new Numero(z);
			
			if(num.esPar()) {
				ventana.getPanel().getEmostrar().setText("Numero ingresado es par");
			}else {
				ventana.getPanel().getEmostrar().setText("Numero ingresado es impar");
			}
			
		}


		
	}
	
	

}
