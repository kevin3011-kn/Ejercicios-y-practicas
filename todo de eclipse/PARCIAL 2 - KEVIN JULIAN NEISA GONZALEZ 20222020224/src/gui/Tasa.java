package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Toolkit;

public class Tasa {

	private JFrame frame;
	private JTextField txtValorF5;
	private JTextField txtValorP5;
	private JTextField txtTiempo5;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tasa window = new Tasa();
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
	public Tasa() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage(Tasa.class.getResource("/imagenes/icono.png")));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblValorF5 = new JLabel("Ingrese valor futuro");
		lblValorF5.setBounds(65, 34, 142, 14);
		frame.getContentPane().add(lblValorF5);
		
		JLabel lblValorP5 = new JLabel("Ingrese valor presente");
		lblValorP5.setBounds(65, 59, 142, 14);
		frame.getContentPane().add(lblValorP5);
		
		JLabel lblTiempo = new JLabel("Ingrese el tiempo");
		lblTiempo.setBounds(65, 84, 142, 14);
		frame.getContentPane().add(lblTiempo);
		
		txtValorF5 = new JTextField();
		txtValorF5.setBounds(257, 31, 86, 20);
		frame.getContentPane().add(txtValorF5);
		txtValorF5.setColumns(10);
		
		txtValorP5 = new JTextField();
		txtValorP5.setBounds(257, 56, 86, 20);
		frame.getContentPane().add(txtValorP5);
		txtValorP5.setColumns(10);
		
		txtTiempo5 = new JTextField();
		txtTiempo5.setBounds(257, 81, 86, 20);
		frame.getContentPane().add(txtTiempo5);
		txtTiempo5.setColumns(10);
		
		JButton btnCalcular3 = new JButton("Calcular");
		btnCalcular3.setBounds(296, 172, 89, 23);
		frame.getContentPane().add(btnCalcular3);
		
		JButton btnVolver3 = new JButton("Volver");
		btnVolver3.setBounds(296, 215, 89, 23);
		frame.getContentPane().add(btnVolver3);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon(Tasa.class.getResource("/imagenes/Tasa.png")));
		lblNewLabel_3.setBounds(32, 136, 175, 102);
		frame.getContentPane().add(lblNewLabel_3);
	}

}
