public class App {
    public static void main(String[] args) throws Exception {
        Producto p = new Producto();
        
        for (int i = 0; i < 300; i++) {
            new Cliente(p).start();  
        }
    }
}
