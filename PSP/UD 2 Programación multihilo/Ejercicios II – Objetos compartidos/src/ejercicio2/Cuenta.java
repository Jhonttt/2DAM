package ejercicio2;

import ejercicio2.utils.Colors;

public class Cuenta {
  private double saldo;
  private int numero_reintegros = 0;

  public Cuenta(double saldo) {
    this.saldo = saldo;
  }

  public Cuenta() {
  }

  public double consultarSaldo() {
    return saldo;
  }

  public synchronized boolean retirarSaldo(String nombre, double cantidad) {
    if (!checkSaldo(cantidad)) {
      System.out.println(Colors.RED + "No hay suficiente dinero | " + Colors.YELLOW + "Actual: " + saldo);
      return false;
    }
    saldo -= cantidad;
    numero_reintegros++;
    System.out.println(Colors.PURPLE + nombre + " ha retirado " + cantidad + "$ |" + Colors.BLUE + " Actual: " + saldo + Colors.WHITE + " | Reintegro: " + numero_reintegros);
    return true;
  }

  public boolean checkSaldo(double cantidad) {
    return saldo >= cantidad;
  }
}
