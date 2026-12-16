public class App {
    public static void main(String[] args) throws Exception {
        Producto p = new Producto();

        for (int i = 0; i < 40; i++) {
            new Cliente(p, 100, true).start();
        }
        for (int i = 0; i < 20; i++) {
            new Cliente(p, 50, true).start();
        }
        for (int i = 0; i < 60; i++) {
            new Cliente(p, 20, true).start();
        }

        for (int i = 0; i < 40; i++) {
            new Cliente(p, 100, false).start();
        }
        for (int i = 0; i < 20; i++) {
            new Cliente(p, 50, false).start();
        }
        for (int i = 0; i < 60; i++) {
            new Cliente(p, 20, false).start();
        }
    }
}
