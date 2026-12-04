package ejercicio8;

import utils.Colors;

public class Pitufo extends Thread {
  private String nombre;

  public Pitufo(String nombre) {
    this.nombre = nombre;
  }

  @Override
  public void run() {
    comer();
  }

  private void comer() {
    for (int i = 0; i < 3; i++) {
      System.out
          .println(Colors.BLUE + nombre + " come un " + Colors.YELLOW + (i + 1) + "º" + Colors.BLUE + " pan con queso");
    }
    System.out.println(Colors.RED + nombre + " terminó");
  }

}
