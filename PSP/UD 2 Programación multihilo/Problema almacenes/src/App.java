public class App {
    public static void main(String[] args) throws Exception {
        Cuenta p = new Cuenta();

        for (int i = 0; i < 300; i++) {
            new Cliente(p, (i + 1)).start();
        }
    }
}
