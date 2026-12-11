import utils.Colors;

public class Cliente extends Thread {
  private Producto producto;

  public Cliente(Producto producto) {
    this.producto = producto;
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
            System.out.println(
                Colors.GREEN + "Se ha cogido un producto " + Colors.BLUE + "| Disponibles: "
                    + producto.getCantidad());
          } else {
            System.out.println(
                Colors.PURPLE + "No hay productos disponibles " + Colors.BLUE + "| Disponibles: "
                    + producto.getCantidad());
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
      System.out.println(Colors.RED + "No entró");
  }
}