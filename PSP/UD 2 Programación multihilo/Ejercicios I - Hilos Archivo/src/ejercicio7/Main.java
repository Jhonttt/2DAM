package ejercicio7;

public class Main {
  public static void main(String[] args) {
    for (int i = 0; i < 10; i++) {
      double base = (int) (Math.random() * 9901 + 100) / 100.0;
      double altura = (int) (Math.random() * 9901 + 100) / 100.0;
      new Triangulo(base, altura).start();
    }
  }
}
