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
public class SegImag extends JFrame {

	private JPanel SegImg;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SegImag frame = new SegImag();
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
	public SegImag() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		SegImg = new JPanel();
		SegImg.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(SegImg);
		SegImg.setLayout(null);
		
		JLabel lblImagen2 = new JLabel("Esta es la imagen 2");
		lblImagen2.setHorizontalAlignment(SwingConstants.CENTER);
		lblImagen2.setForeground(new Color(0, 0, 255));
		lblImagen2.setEnabled(false);
		lblImagen2.setBounds(52, 32, 130, 14);
		SegImg.add(lblImagen2);
				
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				//System.exit(0);
			}
		});
		btnVolver.setBounds(262, 216, 89, 23);
		SegImg.add(btnVolver);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setIcon(new ImageIcon(SegImag.class.getResource("/imagenes/ima2.jpg")));
		lblNewLabel.setBounds(188, 79, 124, 113);
		SegImg.add(lblNewLabel);
	}

}
