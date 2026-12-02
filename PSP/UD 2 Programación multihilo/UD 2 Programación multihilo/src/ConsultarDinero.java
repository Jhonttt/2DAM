public class ConsultarDinero extends Thread {
  private final Cuenta c;

  // constructor recibe una cadena para dar nombre al hilo y cuenta compartida por
  // varias personas.
  public ConsultarDinero(String n, Cuenta c) {
    super(n);
    this.c = c;
  }

  public void run() {
    c.consultarDinero(getName()); // se saca siempre la cantidad de 10
  }
}
