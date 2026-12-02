public class AgregarDinero extends Thread {
  private final Cuenta c;
  private int amount;

  // constructor recibe una cadena para dar nombre al hilo y cuenta compartida por
  // varias personas.
  public AgregarDinero(String n, Cuenta c, int amount) {
    super(n);
    this.c = c;
    this.amount = amount;
  }

  public void run() {
    c.ingresarDinero(amount, getName()); // se saca siempre la cantidad de 10
  }
}
