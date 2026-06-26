package controller;

import model.DeDosEnDos;
import model.DeTresEnTres;
import model.Series;
import view.VistaConsola;
import view.VistaVentana;

public class Controlador2{
  private VistaVentana vista;
  private DeDosEnDos dosOb;
  private DeTresEnTres tresOb;

  public Controlador2(){
    vista = new VistaVentana();
    dosOb = new DeDosEnDos();
    tresOb = new DeTresEnTres();
    funcionar();
  }

  public void funcionar(){

    Series ob;

    for (int i=0;i<5;i++)
    {
      ob = dosOb;
      vista.mostarInformacion("Siguiente valor DeDos es: " + ob.getSiguiente());
      ob = tresOb;
      vista.mostarInformacion("Siguiente valor DeTres es: " + ob.getSiguiente());
    }
      
  }
}