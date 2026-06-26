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
public class TercImag extends JFrame {

	private JPanel TercImg;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TercImag frame = new TercImag();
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
	public TercImag() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		TercImg = new JPanel();
		TercImg.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(TercImg);
		TercImg.setLayout(null);
		
		JLabel lblImagen3 = new JLabel("Esta es la imagen 3");
		lblImagen3.setHorizontalAlignment(SwingConstants.CENTER);
		lblImagen3.setForeground(new Color(0, 0, 255));
		lblImagen3.setEnabled(false);
		lblImagen3.setBounds(52, 32, 130, 14);
		TercImg.add(lblImagen3);
				
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				//System.exit(0);
			}
		});
		btnVolver.setBounds(245, 229, 89, 23);
		TercImg.add(btnVolver);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setIcon(new ImageIcon(TercImag.class.getResource("/imagenes/ima3.jpg")));
		lblNewLabel.setBounds(208, 24, 143, 181);
		TercImg.add(lblNewLabel);
	}

}
