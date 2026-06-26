/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Informacion;

/**
 *
 * @author Estudiantes
 */
public class InfoGeneral {
       
    private String nombre;
    private String direccion;
    private String barrio;
    private int nit;

    public InfoGeneral(String nombre, String direccion, String barrio, int nit) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.barrio = barrio;
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getBarrio() {
        return barrio;
    }

    public int getNit() {
        return nit;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public void setNit(int nit) {
        this.nit = nit;
    }
}
