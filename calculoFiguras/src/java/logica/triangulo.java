/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

/**
 *
 * @author Estudiantes
 */
public class triangulo extends Figura{
    
    int base;
    int altura;
    int lado;
    int lado2;
    int lado3;
    
    public void area(){
        this.area= base*altura;
    }
    
    public void perimetro(){
       this.perimetro=lado+lado2+lado3;
               
    }
    
    
}
