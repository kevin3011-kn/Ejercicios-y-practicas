package controller;

import model.DeDosEnDos;
import view.VistaConsola;
import view.VistaVentana;

public class Controlador1{
  private VistaVentana vista;
  private DeDosEnDos ob;

  public Controlador1(){
    vista = new VistaVentana();
    ob = new DeDosEnDos();
    funcionar();
  }

  public void funcionar(){

    int a = 5;
    int b = 3;

    int suma = a + b;

    for (int i=0;i<5;i++)
    {
      vista.mostarInformacion("Siguiente valor es: " + ob.getSiguiente());
    }
    vista.mostarInformacion("\nReiniciando");
    ob.reiniciar();
    for (int i=0;i<5;i++)
    {
      vista.mostarInformacion("Siguiente valor es: "+ob.getSiguiente());
    }
    vista.mostarInformacion("\nIniciando en 100");
    ob.setComenzar(100);
    for (int i=0;i<5;i++)
    {
      vista.mostarInformacion("Siguiente valor es: "+ob.getSiguiente());
    }
  }
}