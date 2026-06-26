package co.edu.udistrital.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Iterator;

import co.edu.udistrital.model.Directorio;
import co.edu.udistrital.model.Persona;
import co.edu.udistrital.view.VentanaPrincipal;

public class Controller implements ActionListener{

	private VentanaPrincipal ventana;
	private Directorio dir;
	
	public Controller() {
		ventana = new VentanaPrincipal();
		dir = new Directorio();
		asignarOyentes();
	}
	
	public void asignarOyentes() {
		ventana.getPd().getLista_genero().addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String comando = e.getActionCommand();
		if(comando.equals("LISTA1")) {
			ventana.getPd().getLista_personas().removeAllItems();
			ventana.getPd().getLista_personas().removeActionListener(this);
			int pos = ventana.getPd().getLista_genero().getSelectedIndex();
			String g = ventana.getPd().getLista_genero().getItemAt(pos);
			for(Persona x : dir.getDirectorio()) {
				if(x.getGenero().equals(g)) {
					ventana.getPd().getLista_personas().addItem(x.getNombre());
				}
			}
			
			ventana.getPi().getEnombre2().setText("");
			ventana.getPi().getEciudad2().setText("");
			ventana.getPi().getEtel2().setText("");
			ventana.getPi().getEmail2().setText("");
			ventana.getPim().cambiarImagen("");
			
			ventana.getPd().getLista_personas().addActionListener(this);
		}else if(comando.equals("LISTA2")) {
			int pos2 = ventana.getPd().getLista_personas().getSelectedIndex();
			String n = ventana.getPd().getLista_personas().getItemAt(pos2);
			for(Persona x : dir.getDirectorio()) {
				if(x.getNombre().equals(n)) {
					ventana.getPi().getEnombre2().setText(x.getNombre());
					ventana.getPi().getEciudad2().setText(x.getCiudad());
					ventana.getPi().getEtel2().setText(x.getTelefono());
					ventana.getPi().getEmail2().setText(x.getEmail());
					ventana.getPim().cambiarImagen(x.getNfoto());
				}
			}
		}
				
	}
}


