package co.edu.udistrital.controller;

import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import co.edu.udistrital.model.Directorio;
import co.edu.udistrital.model.GenerarUsuario;
import co.edu.udistrital.model.Persona;
import co.edu.udistrital.view.PanelIniciarSesion;
import co.edu.udistrital.view.VistaPrincipal;

public class Controller implements ActionListener{
	
	private VistaPrincipal ventana;
	
	public Controller () {
		
		ventana = new VistaPrincipal();
		
		asignarOyentes();
		
	}
	
	public void asignarOyentes() {
		
		ventana.getPp().getIniciarSesion().addActionListener(this);
		ventana.getPp().getRegistro().addActionListener(this);
		ventana.getPr().getAñadirPersona().addActionListener(this);
		ventana.getPis().getAtras().addActionListener(this);
		ventana.getPr().getAtras().addActionListener(this);
		ventana.getPis().getContinuar().addActionListener(this);
		ventana.getPh().getConfirmar().addActionListener(this);
		ventana.getPc().getCerrarSesion().addActionListener(this);
		ventana.getPp().getSalir().addActionListener(this);
		ventana.getPap().getGuardarPersona().addActionListener(this);
		ventana.getPr().getGuardarPersona().addActionListener(this);
	}
	
	
	public void actionPerformed(ActionEvent e) {
		String comando = e.getActionCommand();
		if(comando.equals("VALIDAR")) {
			
			ventana.getPp().setVisible(false);
			ventana.getPis().setVisible(true);
			
	
			
		}else if(comando.equals("VALIDAR2")) {
			
			ventana.getPp().setVisible(false);
			ventana.getPr().setVisible(true);
	
			
		}else if(comando.equals("NUEVO_USUARIO")) {
			
			
			ventana.getPr().setVisible(false);
			ventana.getPap().setVisible(true);
			
		}else if(comando.equals("validarAtras")) {
			
			ventana.getPp().setVisible(true);
			ventana.getPis().setVisible(false);
			
			
		}else if(comando.equals("validarAtras1")) {
				
			ventana.getPr().setVisible(false);
			ventana.getPp().setVisible(true);
			
		}else if(comando.equals("validar")) {
			
		/*	Directorio dr = new Directorio();
			Persona usuario = dr.getDirectorio().get(6);
			
			String Usuario1 = usuario.getUsuario();
			
			Persona clave = dr.getDirectorio().get(7);
			String clave1 = clave.getContraseña();
			
			*/
				ventana.getPis().setVisible(false);
				ventana.getPh().setVisible(true);
				
			
			
		
		
	}else if(comando.equals("VALIDAR4")) {
		
	ventana.getPc().setVisible(true);
	ventana.getPh().setVisible(false);
	
	}else if(comando.equals("Cerrar")) {
	
		
		ventana.getPp().setVisible(true);
		ventana.getPc().setVisible(false);

	}
	else if(comando.equals("salir")) {
		
		System.exit(0);
	}
	else if(comando.equals("GuardarP")) {
		
		Directorio dr = new Directorio();
		
		dr.ingresarDatos(ventana.getPr().getGenero().getText(), ventana.getPr().getNombres().getText(), ventana.getPr().getApellidos().getText(), ventana.getPr().getDireccion().getText(), ventana.getPr().getCorreo().getText(), ventana.getPr().getTelefono().getText() );
	
		
		GenerarUsuario correo = new GenerarUsuario();
		
		correo.createEmail(ventana.getPr().getCorreo().getText(),ventana.getPr().getNombres().getText(), ventana.getPr().getApellidos().getText(),ventana.getPr().getTelefono().getText());
		correo.sendEmail();
		
		ventana.getPr().setVisible(true);
		ventana.getPap().setVisible(false);
		
		JOptionPane.showMessageDialog(null, "Persona guardada con exito");
	}
		
		else if(comando.equals("VALIDAR3")) {
			
		Directorio dr = new Directorio();
		
		dr.ingresarDatos(ventana.getPr().getGenero().getText(), ventana.getPr().getNombres().getText(), ventana.getPr().getApellidos().getText(), ventana.getPr().getDireccion().getText(), ventana.getPr().getCorreo().getText(), ventana.getPr().getTelefono().getText() );
		
			GenerarUsuario correo = new GenerarUsuario();
			
			correo.createEmail(ventana.getPr().getCorreo().getText(),ventana.getPr().getNombres().getText(), ventana.getPr().getApellidos().getText(),ventana.getPr().getTelefono().getText());
			correo.sendEmail();
		}
			
	
	


}}
