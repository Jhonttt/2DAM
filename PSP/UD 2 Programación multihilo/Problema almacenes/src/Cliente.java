import utils.Colors;

public class Cliente extends Thread {
  private Cuenta producto;
  private int id;

  public Cliente(Cuenta producto, int id) {
    this.producto = producto;
    this.id = id;
  }

  @Override
  public void run() {
    boolean entro = false;
    for (int i = 0; i < 10; i++) {
      if (producto.intentarEntrar()) {
        entro = true;
        try {
          if (producto.getCantidad() > 0) {
            producto.setCantidad(producto.getCantidad() - 1);
            System.out.printf("%s%-3d%s %-29s%s| Disponibles: %-3d%n",
                Colors.YELLOW, id, Colors.GREEN, "ha cogido un producto", Colors.BLUE,
                producto.getCantidad());
          } else {
            System.out.printf("%s%-3d%s %-29s%s| Disponibles: %-3d%n",
                Colors.YELLOW, id, Colors.PURPLE, "no hay productos disponibles", Colors.GRAY,
                producto.getCantidad());
          }
        } finally {
          producto.salir();
        }
        break;
      } else {
        try {
          sleep(100);
        } catch (InterruptedException e) {
          System.out.println(Colors.RED + "Error de interrupción: " + e.getMessage());
        }
      }
    }
    if (!entro)
      System.out.printf("%s%-3d%s no entró%n", Colors.YELLOW, id, Colors.RED);
  }
}
