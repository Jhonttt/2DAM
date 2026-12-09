package es.ies.lazaro;

import java.beans.PropertyVetoException;

import es.ies.lazaro.model.Producto;
import es.ies.lazaro.model.ValidadorPrecio;

public class PruebaVeto {
  public static void main(String[] args) {
    Producto p = new Producto(1, "Teclado");
    p.addVetoableChangeListener(new ValidadorPrecio());

    double[] precios = {20, 25, -5, 100};

    for (double precio : precios) {
      try {
        p.setPvp(precio);
        System.out.println("Aceptado: " + p.getPvp());
      } catch (PropertyVetoException e) {
        System.err.println("Vetado: " + e.getMessage() + "-> sigue en " + p.getPvp());
      }
    }
  }
}