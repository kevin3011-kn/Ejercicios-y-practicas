package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

@SuppressWarnings("serial")
public class CuartImag extends JFrame {

	private JPanel CuarImg;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CuartImag frame = new CuartImag();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public CuartImag() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		CuarImg = new JPanel();
		CuarImg.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(CuarImg);
		CuarImg.setLayout(null);
		
		JLabel lblImagen4 = new JLabel("Esta es la imagen 4");
		lblImagen4.setHorizontalAlignment(SwingConstants.CENTER);
		lblImagen4.setForeground(new Color(0, 0, 255));
		lblImagen4.setEnabled(false);
		lblImagen4.setBounds(52, 32, 130, 14);
		CuarImg.add(lblImagen4);
				
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				//System.exit(0);
			}
		});
		btnVolver.setBounds(262, 216, 89, 23);
		CuarImg.add(btnVolver);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setIcon(new ImageIcon(CuartImag.class.getResource("/imagenes/ima4.jpg")));
		lblNewLabel.setBounds(188, 43, 124, 149);
		CuarImg.add(lblNewLabel);
	}

}
