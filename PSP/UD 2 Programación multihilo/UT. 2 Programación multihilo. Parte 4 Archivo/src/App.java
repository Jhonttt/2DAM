import java.nio.file.Path;

public class App {
    public static void main(String[] args) throws Exception {
        Consumidor consumidor = new Consumidor(Path.of("ruta.txt"));
    }
}
