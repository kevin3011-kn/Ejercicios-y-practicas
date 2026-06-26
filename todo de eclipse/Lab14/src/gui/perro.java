package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;

public class perro {

	private JFrame frame;
	private JTextField txtNombre2;
	private JTextField txtEdad2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					perro window = new perro();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public perro() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setForeground(new Color(0, 255, 255));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNombrePerro = new JLabel("Ingrese el nombre del perro");
		lblNombrePerro.setBounds(29, 47, 143, 26);
		frame.getContentPane().add(lblNombrePerro);
		
		JLabel lblEdad = new JLabel("Ingrese la edad del perro");
		lblEdad.setBounds(29, 92, 143, 14);
		frame.getContentPane().add(lblEdad);
		
		txtNombre2 = new JTextField();
		txtNombre2.setBounds(212, 50, 86, 20);
		frame.getContentPane().add(txtNombre2);
		txtNombre2.setColumns(10);
		
		txtEdad2 = new JTextField();
		txtEdad2.setBounds(212, 89, 86, 20);
		frame.getContentPane().add(txtEdad2);
		txtEdad2.setColumns(10);
		
		JButton btnComer = new JButton("Comer");
		btnComer.setBounds(29, 148, 89, 23);
		frame.getContentPane().add(btnComer);
		
		JButton btnDormir = new JButton("Dormir");
		btnDormir.setBounds(157, 148, 89, 23);
		frame.getContentPane().add(btnDormir);
		
		JButton btnSonido = new JButton("Sonido");
		btnSonido.setBounds(276, 148, 89, 23);
		frame.getContentPane().add(btnSonido);
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.setBounds(29, 204, 89, 23);
		frame.getContentPane().add(btnVolver);
		
		JLabel lblInformacion = new JLabel("Informacion y movimientos");
		lblInformacion.setBounds(91, 22, 143, 14);
		frame.getContentPane().add(lblInformacion);
	}
}
