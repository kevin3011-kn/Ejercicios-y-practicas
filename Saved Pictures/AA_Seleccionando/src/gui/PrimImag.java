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
public class PrimImag extends JFrame {

	private JPanel PrimImg;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PrimImag frame = new PrimImag();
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
	public PrimImag() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		PrimImg = new JPanel();
		PrimImg.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(PrimImg);
		PrimImg.setLayout(null);
		
		JLabel lblImagen1 = new JLabel("Esta es la imagen 1");
		lblImagen1.setHorizontalAlignment(SwingConstants.CENTER);
		lblImagen1.setForeground(new Color(0, 0, 255));
		lblImagen1.setEnabled(false);
		lblImagen1.setBounds(52, 32, 130, 14);
		PrimImg.add(lblImagen1);
				
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				//System.exit(0);
			}
		});
		btnVolver.setBounds(262, 216, 89, 23);
		PrimImg.add(btnVolver);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setIcon(new ImageIcon(PrimImag.class.getResource("/imagenes/ima1.jpg")));
		lblNewLabel.setBounds(188, 79, 124, 113);
		PrimImg.add(lblNewLabel);
	}

}
