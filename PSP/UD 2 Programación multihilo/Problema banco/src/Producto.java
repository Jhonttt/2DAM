public class Producto {
  private int cantidad = 100;
  private boolean ocupado = false;

  public int getCantidad() {
    return cantidad;
  }

  public void setCantidad(int cantidad) {
    this.cantidad = cantidad;
  }

  public synchronized boolean intentarEntrar() {
    if (ocupado) {
      return false;
    }
    ocupado = true;
    return true;
  }
  
  public synchronized void salir() {
    ocupado = false;
  }
  
  public synchronized boolean ingresarOperacion() {
    if (ocupado) {
      return false;
    }
    ocupado = true;
    return true;
  }
}