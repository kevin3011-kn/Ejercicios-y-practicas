package co.edu.udistrital.model;

import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.NoSuchProviderException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.swing.JOptionPane;



public class GenerarUsuario {
	
	private static String emailFrom = "kevinneisa3011@gmail.com";
	private static String passwordFrom ="qudmyuarecrzcwyy";
	private String emailTO ;
	private String subject;
	private String content;
	private int x=(int)(Math.random()*(1000000+1));
	
	private Properties nProperties = new Properties();
	private Session nSession;
	private MimeMessage nCorreo;
	
	public void createEmail(String Correo,String nombre,String apellido,String telefono) {
		
		emailTO = Correo;
		subject = "Bienvenido a Merca-Rapido";
		content = "El siguiente correo es para la generar su usuario y contraseña para ingresar al aplicativo\n "
				+ "el ususario es :" +nombre.charAt(0)+nombre.charAt(1)+nombre.charAt(2)+apellido.charAt(0)+apellido.charAt(1)+apellido.charAt(2)+"\n"
				+"y la contraseña: " +nombre.charAt(0)+apellido.charAt(0) + telefono;
		
		nProperties.put("mail.smtp.host", "smtp.gmail.com");
		nProperties.put("mail.smtp.ssl.trust", "smtp.gmail.com");
		nProperties.setProperty("mail.smtp.starttls.enable", "true");
		nProperties.setProperty("mail.smtp.port", "587");
		nProperties.setProperty("mail.smtp.user",emailFrom);
		nProperties.setProperty("mail.smtp.ssl.protocols", "TLSv1.2");
		//nProperties.setProperty("mail.smtp.auth", "true");
		
		nSession = Session.getDefaultInstance(nProperties);
		try {
		
			nCorreo = new MimeMessage(nSession);
			nCorreo.setFrom(new InternetAddress(emailFrom));
			nCorreo.setRecipient(Message.RecipientType.TO, new InternetAddress(emailTO));
			nCorreo.setSubject(subject);
			nCorreo.setText(content,"ISO-8859-1","html");
			
		}catch(AddressException ex) {	
			Logger.getLogger(GenerarUsuario.class.getName()).log(Level.SEVERE,null,ex);
		} catch (MessagingException ex) {
			
			Logger.getLogger(GenerarUsuario.class.getName()).log(Level.SEVERE,null,ex);
		}
				}

	public void sendEmail() {
		try {
			Transport nTransport = nSession.getTransport("smtp");
			nTransport.connect(emailFrom,passwordFrom);
			nTransport.sendMessage(nCorreo,nCorreo.getRecipients(Message.RecipientType.TO));
			nTransport.close();
			
			JOptionPane.showMessageDialog(null, "correo enviado");
			
		} catch (NoSuchProviderException ex) {
			Logger.getLogger(GenerarUsuario.class.getName()).log(Level.SEVERE,null,ex);
		}catch(MessagingException ex) {
			Logger.getLogger(GenerarUsuario.class.getName()).log(Level.SEVERE,null,ex);
			
			
		}
	}

	public static String getEmailFrom() {
		return emailFrom;
	}

	public static void setEmailFrom(String emailFrom) {
		GenerarUsuario.emailFrom = emailFrom;
	}

	public static String getPasswordFrom() {
		return passwordFrom;
	}

	public static void setPasswordFrom(String passwordFrom) {
		GenerarUsuario.passwordFrom = passwordFrom;
	}

	public String getEmailTO() {
		return emailTO;
	}

	public void setEmailTO(String emailTO) {
		this.emailTO = emailTO;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public Properties getnProperties() {
		return nProperties;
	}

	public void setnProperties(Properties nProperties) {
		this.nProperties = nProperties;
	}

	public Session getnSession() {
		return nSession;
	}

	public void setnSession(Session nSession) {
		this.nSession = nSession;
	}

	public MimeMessage getnCorreo() {
		return nCorreo;
	}

	public void setnCorreo(MimeMessage nCorreo) {
		this.nCorreo = nCorreo;
	}
	


}
