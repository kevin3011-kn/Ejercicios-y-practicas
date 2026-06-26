/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package informacion;

/**
 *
 * @author KEVIN
 */
public class InfoPersona extends InfoGeneral {
    
    private String cargo;

    public InfoPersona(String cargo, String nombre, String direccion, String barrio, int documento, int telefono, int celular, String correo) {
        super(nombre, direccion, barrio, documento, telefono, celular, correo);
        this.cargo = cargo;
    }
    
    

   

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    public String mostrarNombre(){
      return nombre;
    }
    
     public String mostrarDireccion(){
        return direccion;
    }
     
     public String mostrarBarrio(){
        return barrio;
    }
     
     public int mostrarDocumento(){
        return documento;
    }
     public int mostrarTelefono(){
        return telefono;
    }
    public int mostrarCelular(){
       return celular;
    }
   
    public String mostrarCorreo(){
        return correo;
    }
    
   public String mostrarCargo(){
        return cargo;
    }
}
