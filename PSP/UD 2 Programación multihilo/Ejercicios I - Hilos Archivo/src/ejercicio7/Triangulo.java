package ejercicio7;

import java.util.Locale;
import utils.Colors;

public class Triangulo extends Thread {
  private double base;
  private double altura;

  public Triangulo(double altura, double base) {
    this.altura = altura;
    this.base = base;
  }

  private double area(double base, double altura) {
    return base * altura / 2;
  }

  @Override
  public void run() {
    System.out.println(
        Colors.BLUE + "Con base " + Colors.PURPLE + base + Colors.BLUE + " y altura " + Colors.PURPLE + altura
            + Colors.BLUE + " el área del triangulo es " + Colors.GREEN
            + String.format(Locale.US, "%.2f", area(base, altura)));
  }
}
