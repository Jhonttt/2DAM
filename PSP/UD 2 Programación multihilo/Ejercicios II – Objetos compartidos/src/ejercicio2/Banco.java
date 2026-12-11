package ejercicio2;

public class Banco {
  public static void main(String[] args) {
    Cuenta cuenta = new Cuenta(1000);
    Cliente c1 = new Cliente(cuenta, "Juan", 55, 50);
    Cliente c2 = new Cliente(cuenta, "Pablo",  25, 50);

    c1.start();
    c2.start();
  }
}
