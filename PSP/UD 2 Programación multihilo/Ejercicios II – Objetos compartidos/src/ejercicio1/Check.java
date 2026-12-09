package ejercicio1;

public class Check {
  public static void main(String[] args) {
    boolean monitor = args.length > 0;

    int[] buffer = new int[10_000];

    Thread escritor = new Escritor(buffer, monitor);
    Thread lector = new Lector(buffer, monitor);

    escritor.start();
    lector.start();
  }
}