package es.ies.lazaro;

import es.ies.lazaro.model.Producto;

public class PruebaEventos {
  public static void main(String[] args) {
    Producto p = new Producto(1, "Teclado");
    p.setStockMinimo(3);
    p.setStock(10);
    // Oyente 1: registro de todos los cambios
    p.addPropertyChangeListener(
        e -> System.out.println(e.getPropertyName() + ": " + e.getOldValue() + " -> " + e.getNewValue()));
    // Oyente 2: aviso si el stock baja del mínimo
    p.addPropertyChangeListener(e -> {
      if ("stock".equals(e.getPropertyName())) {
        int nuevo = (Integer) e.getNewValue();
        if (nuevo < p.getStockMinimo())
          System.out.println("¡AVISO! Stock bajo de " + p.getDescripcion() + ": quedan " + nuevo);
      }
    });

    p.setStock(5);
    p.setStock(2);
    p.setStock(2); // mismo valor :¿avisa?

    


  }
}
