/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package informacion;

/**
 *
 * @author KEVIN
 */
public class InfoEmpresa extends InfoGeneral{
    

    private int telefono3;
    private int fax;
    private String correo2;
    private String paginaW;
    private String paginaW2;
    private String horario;
    private String sector;
    private String tipo;
    private String descripcion;
    private String servicio;

    public InfoEmpresa( int telefono3, int fax, String correo2, String paginaW, String paginaW2, String horario, String sector, String tipo, String descripcion, String servicio, String nombre, String direccion, String barrio, int documento, int telefono, int celular, String correo) {
        super(nombre, direccion, barrio, documento, telefono, celular, correo);
  
        this.telefono3 = telefono3;
        this.fax = fax;
        this.correo2 = correo2;
        this.paginaW = paginaW;
        this.paginaW2 = paginaW2;
        this.horario = horario;
        this.sector = sector;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.servicio = servicio;
    }

  

    public int getTelefono3() {
        return telefono3;
    }

    public void setTelefono3(int telefono3) {
        this.telefono3 = telefono3;
    }

    public int getFax() {
        return fax;
    }

    public void setFax(int fax) {
        this.fax = fax;
    }

    public String getCorreo2() {
        return correo2;
    }

    public void setCorreo2(String correo2) {
        this.correo2 = correo2;
    }

    public String getPaginaW() {
        return paginaW;
    }

    public void setPaginaW(String paginaW) {
        this.paginaW = paginaW;
    }

    public String getPaginaW2() {
        return paginaW2;
    }

    public void setPaginaW2(String paginaW2) {
        this.paginaW2 = paginaW2;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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
    
  
    
    public int mostrarTelefono3(){
      return telefono3;
    }
    
    public int mostrarFax(){
       return fax;
    }
    
    public String mostrarCorreo2(){
        return correo2;
    }
    
    public String mostrarPaginaw(){
        return paginaW;
    }
    
    public String mostrarPaginaw2(){
       return paginaW2;
    }
    public String mostrarhorario(){
       return horario;
    }
    
    public String mostrarSector(){
        return sector;
    }
    
    public String mostrarTipo(){
       return tipo;
    }
    public String mostrarDescripcion(){
        return descripcion;
    }
    
    public String mostrarServicio(){
        return servicio;
    }
}
