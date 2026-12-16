import utils.Colors;

public class Cliente extends Thread {
  private Producto producto;
  private int cantidad;
  private boolean ingreso;
  private static int numeroOperacion = 0;

  public Cliente(Producto producto, int cantidad, boolean ingreso) {
    this.producto = producto;
    this.cantidad = cantidad;
    this.ingreso = ingreso;

  }

  @Override
  public void run() {
    boolean entro = false;
    for (int i = 0; i < 100; i++) {
      if (producto.intentarEntrar()) {
        numeroOperacion++;
        entro = true;
        try {
          if (ingreso) {
            if (producto.getCantidad() > 0) {
              producto.setCantidad(producto.getCantidad() + cantidad);
              System.out.printf("%sOperación %-3d | %s%-25s%-4d%s | Actual: %-6d%s%n",
                  Colors.PURPLE, numeroOperacion,
                  Colors.GREEN, "Ingreso de", cantidad, Colors.CYAN, producto.getCantidad(), Colors.RESET);
            } else {
              System.out.printf("%sOperación %-3d | %s%-29s%s | Actual: %-6d%s%n",
                  Colors.PURPLE, numeroOperacion,
                  Colors.PURPLE, "no hay productos disponibles", Colors.GRAY,
                  producto.getCantidad(), Colors.RESET);
            }
          } else {
            if ((producto.getCantidad() - cantidad) > 0) {
              producto.setCantidad(producto.getCantidad() - cantidad);
              System.out.printf("%sOperación %-3d | %s%-25s%-4d%s | Actual: %-6d%s%n",
                  Colors.PURPLE, numeroOperacion,
                  Colors.RED, "Retiro de", cantidad, Colors.CYAN, producto.getCantidad(), Colors.RESET);
            } else {
              System.out.printf("%sOperación %-3d | %s%-25s%-4d%s | Actual: %-6d%s%n",
                  Colors.PURPLE, numeroOperacion,
                  Colors.GRAY, "No es posible retirar", cantidad, Colors.CYAN, producto.getCantidad(), Colors.RESET);
            }
          }
        } finally {
          producto.salir();
        }
        break;
      } else {
        try {
          sleep(50);
        } catch (InterruptedException e) {
          System.out.println(Colors.YELLOW + "Error de interrupción: " + e.getMessage());
        }
      }
    }
    if (!entro)
      System.out.printf("%sOperación %-3d | %s%-25s%-4d%s | Actual: %-6d%s%n",
          Colors.PURPLE, numeroOperacion,
          Colors.YELLOW, "Operación fallida de", cantidad, Colors.CYAN, producto.getCantidad(), Colors.RESET);
  }
}
