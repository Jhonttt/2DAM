import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Productor extends Thread {
  private Path p;
  private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

  public Productor(Path p) {
    this.p = p;
  }

  @Override
  public void run() {
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(p.toFile(), StandardCharsets.UTF_8))) {
      while (!isInterrupted()) {
        bw.write(LocalDateTime.now().format(FORMATO));
        bw.newLine();
        bw.flush();
        Thread.sleep(100);
      }
    } catch (IOException e) {
      System.err.println("Error de E/S: " + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

}
