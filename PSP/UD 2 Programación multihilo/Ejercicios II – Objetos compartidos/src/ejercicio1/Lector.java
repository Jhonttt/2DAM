package ejercicio1;

public class Lector extends Thread {
  private int[] buffer;
  private boolean monitor;

  public Lector(int[] buffer, boolean monitor) {
    this.buffer = buffer;
    this.monitor = monitor;
  }

  @Override
  public void run() {
    read();
  }

  public void read() {
    for (int i = 0; i < buffer.length; i++) {
      // if (buffer[0] == ?) {

      // }
    }
  }

}
