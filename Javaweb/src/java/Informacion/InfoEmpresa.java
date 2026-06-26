/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Informacion;

/**
 *
 * @author Estudiantes
 */
public class InfoEmpresa extends InfoGeneral{

    private String descripcion;
    private String servicio;

    public InfoEmpresa(String descripcion, String servicio, String nombre, String direccion, String barrio, int nit) {
        super(nombre, direccion, barrio, nit);
        this.descripcion = descripcion;
        this.servicio = servicio;
    }

   
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

 
   

    
    
    
}
