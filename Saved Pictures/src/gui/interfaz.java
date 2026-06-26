package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class interfaz {

	private JFrame frmAnimales;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					interfaz window = new interfaz();
					window.frmAnimales.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public interfaz() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmAnimales = new JFrame();
		frmAnimales.setTitle("ANIMALES");
		frmAnimales.getContentPane().setForeground(new Color(0, 255, 255));
		frmAnimales.setBounds(100, 100, 450, 300);
		frmAnimales.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmAnimales.getContentPane().setLayout(null);
		
		JLabel lblSeleccion = new JLabel("seleccione la opcion que desea ");
		lblSeleccion.setBounds(25, 87, 180, 14);
		frmAnimales.getContentPane().add(lblSeleccion);
		
		JRadioButton rdbtnPerro = new JRadioButton("Perro");
		rdbtnPerro.setBounds(25, 120, 61, 23);
		frmAnimales.getContentPane().add(rdbtnPerro);
		
		JRadioButton rdbtnGato = new JRadioButton("Gato");
		rdbtnGato.setBounds(25, 157, 109, 23);
		frmAnimales.getContentPane().add(rdbtnGato);
		
		JRadioButton rdbtnCaballo = new JRadioButton("Caballo");
		rdbtnCaballo.setBounds(25, 195, 109, 23);
		frmAnimales.getContentPane().add(rdbtnCaballo);
		
		JLabel lblPresentacion = new JLabel("Bienvenido este progama muesta las caracteristicas de animales");
		lblPresentacion.setBounds(61, 30, 311, 23);
		frmAnimales.getContentPane().add(lblPresentacion);
		
		JButton btnSalir = new JButton("Salir");
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSalir.setBounds(298, 212, 89, 23);
		frmAnimales.getContentPane().add(btnSalir);
	}
}
