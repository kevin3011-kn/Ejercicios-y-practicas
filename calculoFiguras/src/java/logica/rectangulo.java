/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

/**
 *
 * @author Estudiantes
 */
public class rectangulo extends Figura {
    
    int lado;
    int lado1;
    int lado2;
    int lado3;
    
    public void area(){
        this.area= lado*lado1;
    }
    
    public void perimetro(){
       this.perimetro=lado+lado1+lado2+lado3;
               
    }
    
    
}
