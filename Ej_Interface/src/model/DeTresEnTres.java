package model;

public class DeTresEnTres implements Series{
  private int termino;

  public DeTresEnTres(){
    termino = 0;
  }

  @Override
  public int getSiguiente(){
    termino = termino + 3;
    return termino;
  }

  @Override
  public void reiniciar(){
    termino = 0;
  }

  @Override
  public void setComenzar(int x){
    termino = x;
  }
  
}