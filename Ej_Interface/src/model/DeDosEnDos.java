package model;

public class DeDosEnDos implements Series{
  private int termino;

  public DeDosEnDos(){
    termino = 0;
  }

  @Override
  public int getSiguiente(){
    termino = termino + 2;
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