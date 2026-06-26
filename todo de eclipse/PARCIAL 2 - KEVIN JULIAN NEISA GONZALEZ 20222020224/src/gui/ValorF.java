package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Toolkit;

public class ValorF {

	private JFrame frame;
	private JTextField txtValorP1;
	private JTextField txtTasa1;
	private JTextField txtTiempo1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ValorF window = new ValorF();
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
	public ValorF() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage(ValorF.class.getResource("/imagenes/icono.png")));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblValorP = new JLabel("Ingrese el valor presente");
		lblValorP.setBounds(53, 37, 141, 14);
		frame.getContentPane().add(lblValorP);
		
		JLabel lblTasa = new JLabel("Ingrese la tasa de interes");
		lblTasa.setBounds(53, 65, 141, 14);
		frame.getContentPane().add(lblTasa);
		
		JLabel lblTiempo = new JLabel("Ingrese el tiempo");
		lblTiempo.setBounds(53, 96, 141, 14);
		frame.getContentPane().add(lblTiempo);
		
		txtValorP1 = new JTextField();
		txtValorP1.setBounds(238, 34, 86, 20);
		frame.getContentPane().add(txtValorP1);
		txtValorP1.setColumns(10);
		
		txtTasa1 = new JTextField();
		txtTasa1.setBounds(238, 62, 86, 20);
		frame.getContentPane().add(txtTasa1);
		txtTasa1.setColumns(10);
		
		txtTiempo1 = new JTextField();
		txtTiempo1.setBounds(238, 93, 86, 20);
		frame.getContentPane().add(txtTiempo1);
		txtTiempo1.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon(ValorF.class.getResource("/imagenes/ValorFuturo.png")));
		lblNewLabel_3.setBounds(21, 121, 177, 118);
		frame.getContentPane().add(lblNewLabel_3);
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.setBounds(310, 176, 89, 23);
		frame.getContentPane().add(btnVolver);
		
		JButton btnCalcular = new JButton("Calcular");
		btnCalcular.setBounds(310, 214, 89, 23);
		frame.getContentPane().add(btnCalcular);
	}
}
