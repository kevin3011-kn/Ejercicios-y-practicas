package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import java.awt.Toolkit;

public class ValorP {

	private JFrame frame;
	private JTextField txtValorF4;
	private JTextField txtTasa4;
	private JTextField txtTiempo4;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ValorP window = new ValorP();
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
	public ValorP() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage(ValorP.class.getResource("/imagenes/icono.png")));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblValorF = new JLabel("Ingresar valor futuro");
		lblValorF.setBounds(83, 25, 123, 14);
		frame.getContentPane().add(lblValorF);
		
		JLabel lblTasa3 = new JLabel("Ingrese la tasa de interes");
		lblTasa3.setBounds(83, 50, 146, 14);
		frame.getContentPane().add(lblTasa3);
		
		JLabel lblTiempo3 = new JLabel("Ingrese el tiempo");
		lblTiempo3.setHorizontalAlignment(SwingConstants.LEFT);
		lblTiempo3.setBounds(83, 75, 110, 14);
		frame.getContentPane().add(lblTiempo3);
		
		txtValorF4 = new JTextField();
		txtValorF4.setBounds(239, 22, 86, 20);
		frame.getContentPane().add(txtValorF4);
		txtValorF4.setColumns(10);
		
		txtTasa4 = new JTextField();
		txtTasa4.setBounds(239, 47, 86, 20);
		frame.getContentPane().add(txtTasa4);
		txtTasa4.setColumns(10);
		
		txtTiempo4 = new JTextField();
		txtTiempo4.setBounds(239, 72, 86, 20);
		frame.getContentPane().add(txtTiempo4);
		txtTiempo4.setColumns(10);
		
		JButton btnCalcular2 = new JButton("Calcular");
		btnCalcular2.setBounds(311, 158, 89, 23);
		frame.getContentPane().add(btnCalcular2);
		
		JButton btnVolver2 = new JButton("Volver");
		btnVolver2.setBounds(311, 204, 89, 23);
		frame.getContentPane().add(btnVolver2);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(ValorP.class.getResource("/imagenes/ValorPresente.png")));
		lblNewLabel.setBounds(23, 114, 206, 113);
		frame.getContentPane().add(lblNewLabel);
	}
}
