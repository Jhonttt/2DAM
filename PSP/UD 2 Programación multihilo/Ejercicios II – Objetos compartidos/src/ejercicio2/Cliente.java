package ejercicio2;

import ejercicio2.utils.Colors;

public class Cliente extends Thread {
  private Cuenta cuenta;
  private String nombre;
  private double cantidad;
  private double total = 0;

  public Cliente(Cuenta cuenta, String nombre, double cantidad) {
    this.cuenta = cuenta;
    this.nombre = nombre;
    this.cantidad = cantidad;
  }

  @Override
  public void run() {
    try {
      while (true) {
        sleep(50);
        if (!cuenta.retirarSaldo(nombre, cantidad)) {
          break;
        }
        total += cantidad;
      }
      
      System.out.println(Colors.GREEN + nombre + " ha retirado un total de " + total);

    } catch (InterruptedException e) {
      currentThread().interrupt();
    }
  }

  @Override
  public String toString() {
    return "Cliente [cuenta=" + cuenta + ", nombre=" + nombre + ", cantidad=" + cantidad + ", total=" + total + "]";
  }

}
