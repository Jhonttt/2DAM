package es.dam.ud3.clientes;

import java.beans.PropertyVetoException;
import java.util.ArrayList;
import java.util.List;

import es.dam.ud3.clientes.modelo.Cliente;
import es.dam.ud3.clientes.modelo.ValidadorEmail;
import es.dam.ud3.clientes.utils.Colores;

public class PruebaA4 {

  public static void main(String[] args) {
    Cliente cliente = new Cliente(1, "Cliente de prueba", "inicial@example.com", 300.0);
    List<String> historial = new ArrayList<>();

    cliente.addPropertyChangeListener(evt -> {
      if ("saldoPendiente".equals(evt.getPropertyName())) {
        double nuevoSaldo = (Double) evt.getNewValue();
        double exceso = nuevoSaldo - cliente.getLimiteCredito();
        if (exceso > 0) {
          System.out.println(Colores.YELLOW + "AVISO: " + cliente.getNombre()
              + " supera su límite de crédito en " + exceso + " €" + Colores.RESET);
        }
      }
    });
    cliente.addPropertyChangeListener(evt -> {
      if ("saldoPendiente".equals(evt.getPropertyName())) {
        historial.add("saldoPendiente: " + evt.getOldValue() + " -> " + evt.getNewValue());
      }
    });
    cliente.addVetoableChangeListener(new ValidadorEmail());

    cliente.setSaldoPendiente(100.0);
    cliente.setSaldoPendiente(350.0);
    // Si pongo el mismo saldo otra vez, no salta ningún aviso ni se añade nada al historial porque el saldo no cambia y el listener solo detecta cambios nuevos.
    cliente.setSaldoPendiente(350.0);

    for (String email : new String[] {"ana@example.com", "ana.example.com", "ana@ejemplo.es", "ana.perez@ejemplo"}) {
      try {
        cliente.setEmail(email);
        System.out.println(Colores.GREEN + "Correo aceptado: " + cliente.getEmail() + Colores.RESET);
      } catch (PropertyVetoException e) {
        System.out.println(Colores.RED + e.getMessage() + ". El correo sigue siendo " + cliente.getEmail() + Colores.RESET);
      }
    }

    System.out.println(Colores.PURPLE + "Historial" + Colores.RESET);
    historial.forEach(cambio -> System.out.println(Colores.BLUE + cambio + Colores.RESET));
  }
}
