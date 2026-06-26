package juego_simon;


import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import javax.swing.JButton;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;

@SuppressWarnings("serial")
public class gui extends JFrame implements ActionListener {

	JFrame frmSimonDice;
	
    JButton btniniciar,btnazul,btnamarillo,btnrojo,btnverde;
    JLabel etiqueta;
    String arreglo[]=new String[200];
    int marcador,mayor,contador,contador1;
    boolean juego1;
    String colores []= {"azul","amarillo","verde","rojo"};
	/**

	/**
	 * Create the application.
	 */
	public gui() {
		initialize();
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmSimonDice = new JFrame();
		frmSimonDice.setIconImage(Toolkit.getDefaultToolkit().getImage(gui.class.getResource("/imagenes/icono.png")));
		frmSimonDice.getContentPane().setBackground(new Color(102, 205, 170));
		frmSimonDice.getContentPane().setForeground(new Color(32, 178, 170));
		frmSimonDice.setTitle("SIMON DICE");
		frmSimonDice.setBounds(100, 100, 450, 300);
		frmSimonDice.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSimonDice.getContentPane().setLayout(null);
		
		JButton btnverde = new JButton("");
		btnverde.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnverde.setBackground(new Color(0, 128, 0));
		btnverde.setForeground(new Color(0, 100, 0));
		btnverde.setBounds(103, 63, 99, 50);
		frmSimonDice.getContentPane().add(btnverde);
		
		JButton btnrojo = new JButton("");
		btnrojo.setBackground(new Color(255, 0, 0));
		btnrojo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		btnrojo.setForeground(new Color(255, 0, 0));
		btnrojo.setBounds(212, 63, 99, 50);
		frmSimonDice.getContentPane().add(btnrojo);
		
		JButton btnazul = new JButton("");
		btnazul.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		btnazul.setBackground(new Color(0, 0, 128));
		btnazul.setForeground(new Color(0, 0, 128));
		btnazul.setBounds(212, 126, 99, 50);
		frmSimonDice.getContentPane().add(btnazul);
		
		JButton btnamarillo = new JButton("");
		btnamarillo.setBackground(new Color(255, 215, 0));
		btnamarillo.setForeground(new Color(255, 215, 0));
		btnamarillo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		btnamarillo.setBounds(103, 126, 99, 50);
		frmSimonDice.getContentPane().add(btnamarillo);
		
		JButton btnsalir = new JButton("Salir");
		btnsalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				System.exit(0);			}
		});
		btnsalir.setBounds(23, 227, 89, 23);
		frmSimonDice.getContentPane().add(btnsalir);
		
		JButton btniniciar = new JButton("INICIAR");
		btniniciar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
			}
		});
		btniniciar.setBounds(165, 227, 89, 23);
		frmSimonDice.getContentPane().add(btniniciar);
		
		
		JLabel lblNewLabel = new JLabel("Bienvenido al juego de simon dice");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel.setBounds(103, 10, 246, 14);
		frmSimonDice.getContentPane().add(lblNewLabel);
		
		JButton guardar = new JButton("Guardar");
		guardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int puntuacion = 0;
				documento persona = new documento (puntuacion);
				
				  try {
					  
			            FileOutputStream fileOut = new FileOutputStream("puntuaciones.ser");
			            ObjectOutputStream out = new ObjectOutputStream(fileOut);
			            out.writeObject(persona);
			            out.close();
			            fileOut.close();
			      
			        } catch (IOException e1) {
			            e1.printStackTrace();
			        }
			}
		});
		guardar.setBounds(309, 224, 89, 23);
		frmSimonDice.getContentPane().add(guardar);
		
		JLabel lblNewLabel_1 = new JLabel("¡¡RECUERDA!!");
		lblNewLabel_1.setForeground(Color.RED);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_1.setBounds(23, 35, 99, 14);
		frmSimonDice.getContentPane().add(lblNewLabel_1);
		
		JLabel lbletiqueta = new JLabel("Marcador : 0       Record : 0");
		lbletiqueta.setFont(new Font("Tahoma", Font.BOLD, 12));
		lbletiqueta.setBounds(217, 35, 207, 14);
		frmSimonDice.getContentPane().add(lbletiqueta);
		
	
	}
	
		
	 private void revisarTurno() {
	        
	        if(contador1==contador) {
	        	contador =0;
	        	marcador++;
	        	etiqueta.setText("Marcador :"+ marcador +"Record: "+mayor);
	        	crearColor();
	        }
	    }
	 public void crearColor() {
		 if(juego1==true) {
			 int i=0;
			 while(i<contador1) {
				 if(arreglo[i].equals("azul"))
				 cambio (btnazul,new Color (255,91,0),Color.blue);
				 if(arreglo[i].equals("amarillo"))
					 cambio(btnamarillo,new Color (66,50,156),Color.yellow);
				 if(arreglo[i].equals("rojo"))
					 cambio(btnrojo,Color.white,Color.red);
				 if(arreglo[i].equals("verde"))
					 cambio(btnverde,Color.white,Color.green);
				 i++;
			 }
			 int aleatorio = (int ) (Math.random()*4);
			 arreglo[contador1] = colores [aleatorio];
			 if(arreglo[i].equals("azul"))
				 cambio (btnazul,new Color (255,91,0),Color.blue);
				 if(arreglo[i].equals("amarillo"))
					 cambio(btnamarillo,new Color (66,50,156),Color.yellow);
				 if(arreglo[i].equals("rojo"))
					 cambio(btnrojo,Color.white,Color.red);
				 if(arreglo[i].equals("verde"))
					 cambio(btnverde,Color.white,Color.green);
				 contador1++;
		 }
	 }

	    public void cambio (JButton boton , Color colorCambio, Color colorOriginal) {
	    	boton.setBackground(colorCambio);
	    	this.update(getGraphics());
	    	Toolkit.getDefaultToolkit().beep();
	    	boton.setBackground(colorOriginal);
	    	this.update(getGraphics());
	    }
	    public void actionPerformed(ActionEvent e ) {
	    	if(juego1==true && e.getSource()!=btniniciar) {
	    		if(contador1>contador) {
	    			String c ="";
	    		if(e.getSource()==btnamarillo)
	    			c="amarillo";
	    		if(e.getSource()==btnazul)
	    			c="azul";
	    		if(e.getSource()==btnrojo)
	    			c="rojo";
	    		if(e.getSource()==btnverde)
	    			c="verde";
	    		this.update(this.getGraphics());
	    		if(c.equals(arreglo[contador])) {
	    			contador++;
	    			Toolkit.getDefaultToolkit().beep();
	    			revisarTurno();
	    		}
	    		else {
	    			JOptionPane.showMessageDialog(null, "Perdiste  Marcador:"+marcador);
	    			if(marcador>mayor) {
	    				mayor=marcador;
	    				
	    			}
	    			etiqueta.setText("Marcador :"+ marcador+"Record:"+mayor);
	    			juego1= false;
	    			contador=0;
	    			contador1=0;
	    			marcador=0;
	    		}

	    		
	    		}
	    	}else {
	    		if(e.getSource()==btniniciar) {
	    			juego1=true;
	    			etiqueta.setText("Marcador :"+ marcador+"Record:"+mayor);
	    			contador=0;
	    			contador1=0;
	    			marcador=0;
	    			
	    		}
	    	}
	    }
	}