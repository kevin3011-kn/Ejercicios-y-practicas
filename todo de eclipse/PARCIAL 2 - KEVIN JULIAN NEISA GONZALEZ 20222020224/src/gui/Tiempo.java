package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Toolkit;

public class Tiempo {

	private JFrame frame;
	private JTextField txtValorF6;
	private JTextField txtValorP6;
	private JTextField txtTasa6;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tiempo window = new Tiempo();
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
	public Tiempo() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage(Tiempo.class.getResource("/imagenes/icono.png")));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblValorF6 = new JLabel("Ingrese el valor futuro");
		lblValorF6.setBounds(39, 30, 135, 14);
		frame.getContentPane().add(lblValorF6);
		
		JLabel lblValorP6 = new JLabel("Ingrese el valor presente");
		lblValorP6.setBounds(39, 65, 135, 14);
		frame.getContentPane().add(lblValorP6);
		
		JLabel lblTasa6 = new JLabel("Ingrese la tasa de interes");
		lblTasa6.setBounds(39, 101, 135, 14);
		frame.getContentPane().add(lblTasa6);
		
		txtValorF6 = new JTextField();
		txtValorF6.setBounds(230, 27, 86, 20);
		frame.getContentPane().add(txtValorF6);
		txtValorF6.setColumns(10);
		
		txtValorP6 = new JTextField();
		txtValorP6.setBounds(230, 62, 86, 20);
		frame.getContentPane().add(txtValorP6);
		txtValorP6.setColumns(10);
		
		txtTasa6 = new JTextField();
		txtTasa6.setBounds(230, 95, 86, 20);
		frame.getContentPane().add(txtTasa6);
		txtTasa6.setColumns(10);
		
		JButton btnCalcular4 = new JButton("Calcular");
		btnCalcular4.setBounds(309, 159, 89, 23);
		frame.getContentPane().add(btnCalcular4);
		
		JButton btnVolver4 = new JButton("Volver");
		btnVolver4.setBounds(309, 206, 89, 23);
		frame.getContentPane().add(btnVolver4);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon(Tiempo.class.getResource("/imagenes/Tiempo.png")));
		lblNewLabel_3.setBounds(39, 145, 194, 84);
		frame.getContentPane().add(lblNewLabel_3);
	}

}
