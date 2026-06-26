package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;

public class comer {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					comer window = new comer();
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
	public comer() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(comer.class.getResource("/imagenes/3.jpg")));
		lblNewLabel.setBounds(44, 24, 312, 158);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("New label");
		lblNewLabel_1.setBounds(167, 82, 46, 14);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblComiendo = new JLabel("¡Que delicia la comida!");
		lblComiendo.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblComiendo.setBounds(119, 193, 152, 14);
		frame.getContentPane().add(lblComiendo);
	}

}
