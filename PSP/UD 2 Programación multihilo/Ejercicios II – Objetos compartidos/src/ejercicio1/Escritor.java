package ejercicio1;

public class Escritor extends Thread {
  private int[] buffer;
  private boolean monitor;

  public Escritor(int[] buffer, boolean monitor) {
    this.buffer = buffer;
    this.monitor = monitor;
  }

  @Override
  public void run() {
    write();
  }

  public void write() {
    for (int i = 0; i < 1000; i++) {
      for (int j = 0; j < buffer.length; j++) {
        buffer[j] = (i+1);
      }
    }
  }
}
