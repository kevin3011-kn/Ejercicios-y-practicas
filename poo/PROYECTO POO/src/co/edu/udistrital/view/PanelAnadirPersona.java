package co.edu.udistrital.view;

import java.awt.Color;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

public class PanelAnadirPersona extends JPanel{
		
		private JLabel nombres1;
		private JLabel apellidos1;
		private JLabel direccion1;
		private JLabel correo1;
		private JLabel telefono1;
		private JTextField nombres;
		private JTextField apellidos;
		private JTextField direccion;
		private JTextField correo;
		private JTextField telefono;
		private JButton guardarPersona;
		private JLabel Lportada;
		
		
		public PanelAnadirPersona() {
				setLayout(null);
				setBackground(Color.WHITE);
				setBorder(new TitledBorder("Modulo Registro"));
				inicializarComponentes();
				setVisible(false);
			}

		public void inicializarComponentes() {
			nombres = new JTextField();
			nombres.setBounds(150, 100, 200, 30);
			nombres.setForeground(Color.black);
			add(nombres);
			
			nombres1 = new JLabel("Nombre:");
			nombres1.setBounds(50,100, 150, 30);
			nombres1.setForeground(Color.black);
			add(nombres1);
			
			apellidos = new JTextField();
			apellidos.setBounds(150, 140, 200, 30);
			apellidos.setForeground(Color.black);
			add(apellidos);
			
			apellidos1 = new JLabel("Apellido:");
			apellidos1.setBounds(50, 140, 200, 30);
			apellidos1.setForeground(Color.black);
			add(apellidos1);
			
			direccion = new JTextField();
			direccion.setBounds(150, 180, 200, 30);
			direccion.setForeground(Color.black);
			add(direccion);
			direccion1 = new JLabel("Direccion:");
			direccion1.setBounds(50, 180, 200, 30);
			direccion1.setForeground(Color.black);
			add(direccion1);
			
			correo = new JTextField();
			correo.setBounds(150, 230, 200, 30);
			correo.setForeground(Color.black);
			add(correo);
			correo1 = new JLabel("Correo:");
			correo1.setBounds(50, 230, 200, 30);
			correo1.setForeground(Color.black);
			add(correo1);
			
			telefono = new JTextField();
			telefono.setBounds(150, 270, 200, 30);
			telefono.setForeground(Color.black);
			add(telefono);
			telefono1 = new JLabel("Telefono:");
			telefono1.setBounds(50, 270, 200, 30);
			telefono1.setForeground(Color.black);
			add(telefono1);
			
			
			
			guardarPersona = new JButton("Guardar");
			guardarPersona.setBounds(100, 350, 190, 40);
			guardarPersona.setForeground(Color.black);
			guardarPersona.setBackground(Color.red);
			guardarPersona.setBorder(null);
			guardarPersona.setActionCommand("GuardarP");
			add(guardarPersona);
			
			ImageIcon portada = new ImageIcon ("src\\imagenes\\portada2.jpg");
			ImageIcon logo = new ImageIcon(portada.getImage().getScaledInstance(1200,700,Image.SCALE_AREA_AVERAGING)); 
			Lportada = new JLabel(logo);
			Lportada.setBounds(0,0,1200,700);
			add(Lportada);
			
		}

		public JLabel getNombres1() {
			return nombres1;
		}

		public void setNombres1(JLabel nombres1) {
			this.nombres1 = nombres1;
		}

		public JLabel getApellidos1() {
			return apellidos1;
		}

		public void setApellidos1(JLabel apellidos1) {
			this.apellidos1 = apellidos1;
		}

		public JLabel getDireccion1() {
			return direccion1;
		}

		public void setDireccion1(JLabel direccion1) {
			this.direccion1 = direccion1;
		}

		public JLabel getCorreo1() {
			return correo1;
		}

		public void setCorreo1(JLabel correo1) {
			this.correo1 = correo1;
		}

		public JLabel getTelefono1() {
			return telefono1;
		}

		public void setTelefono1(JLabel telefono1) {
			this.telefono1 = telefono1;
		}

		public JTextField getNombres() {
			return nombres;
		}

		public void setNombres(JTextField nombres) {
			this.nombres = nombres;
		}

		public JTextField getApellidos() {
			return apellidos;
		}

		public void setApellidos(JTextField apellidos) {
			this.apellidos = apellidos;
		}

		public JTextField getDireccion() {
			return direccion;
		}

		public void setDireccion(JTextField direccion) {
			this.direccion = direccion;
		}

		public JTextField getCorreo() {
			return correo;
		}

		public void setCorreo(JTextField correo) {
			this.correo = correo;
		}

		public JTextField getTelefono() {
			return telefono;
		}

		public void setTelefono(JTextField telefono) {
			this.telefono = telefono;
		}

		public JButton getGuardarPersona() {
			return guardarPersona;
		}

		public void setGuardarPersona(JButton guardarPersona) {
			this.guardarPersona = guardarPersona;
		}

		public JLabel getLportada() {
			return Lportada;
		}

		public void setLportada(JLabel lportada) {
			Lportada = lportada;
		}
		
		

}

		
		

	
