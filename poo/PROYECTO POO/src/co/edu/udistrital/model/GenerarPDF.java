package co.edu.udistrital.model;

import java.io.FileOutputStream;

import javax.swing.JOptionPane;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

public class GenerarPDF {
	
	public void PDF() {
	  try {
	// Ruta del archivo PDF que se creará
    String rutaArchivoPDF = "archivo.pdf";

    // Crear el documento
    Document documento = new Document();

    
    	
        // Crear el escritor PDF y asociarlo al documento
        PdfWriter.getInstance(documento, new FileOutputStream(rutaArchivoPDF));

        // Abrir el documento para escribir
        documento.open();

        // Agregar contenido al PDF
        documento.add(new Paragraph("Merca-rapido\n"+"En el siguiente documento se muestra el detalle de las compras:"));

        // Cerrar el documento
        documento.close();

        JOptionPane.showMessageDialog(null,"Archivo PDF creado con éxito.");

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null,"Error al crear el archivo PDF: " + e.getMessage());
    }
}
}

