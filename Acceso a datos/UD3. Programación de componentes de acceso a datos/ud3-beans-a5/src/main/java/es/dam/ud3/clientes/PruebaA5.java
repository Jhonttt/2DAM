package es.dam.ud3.clientes;

import java.beans.PropertyVetoException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import es.dam.ud3.clientes.modelo.Cliente;
import es.dam.ud3.clientes.modelo.ValidadorEmail;
import es.dam.ud3.clientes.utils.Colores;

public class PruebaA5 {

  public static void main(String[] args) throws IOException, ClassNotFoundException {
    // Cliente cliente = new Cliente(1, "Cliente de prueba", "inicial@example.com",
    // 300.0);
    // List<String> historial = new ArrayList<>();

    // cliente.addPropertyChangeListener(evt -> {
    // if ("saldoPendiente".equals(evt.getPropertyName())) {
    // double nuevoSaldo = (Double) evt.getNewValue();
    // double exceso = nuevoSaldo - cliente.getLimiteCredito();
    // if (exceso > 0) {
    // System.out.println(Colores.YELLOW + "AVISO: " + cliente.getNombre()
    // + " supera su límite de crédito en " + exceso + " €" + Colores.RESET);
    // }
    // }
    // });
    // cliente.addPropertyChangeListener(evt -> {
    // if ("saldoPendiente".equals(evt.getPropertyName())) {
    // historial.add("saldoPendiente: " + evt.getOldValue() + " -> " +
    // evt.getNewValue());
    // }
    // });
    // cliente.addVetoableChangeListener(new ValidadorEmail());

    // cliente.setSaldoPendiente(100.0);
    // cliente.setSaldoPendiente(350.0);
    // Si pongo el mismo saldo otra vez, no salta ningún aviso ni se añade nada al
    // historial porque el saldo no cambia y el listener solo detecta cambios
    // nuevos.
    // cliente.setSaldoPendiente(350.0);

    // for (String email : new String[] { "ana@example.com", "ana.example.com",
    // "ana@ejemplo.es", "ana.perez@ejemplo" }) {
    // try {
    // cliente.setEmail(email);
    // System.out.println(Colores.GREEN + "Correo aceptado: " + cliente.getEmail() +
    // Colores.RESET);
    // } catch (PropertyVetoException e) {
    // System.out
    // .println(Colores.RED + e.getMessage() + ". El correo sigue siendo " +
    // cliente.getEmail() + Colores.RESET);
    // }
    // }

    // System.out.println(Colores.PURPLE + "Historial" + Colores.RESET);
    // historial.forEach(cambio -> System.out.println(Colores.BLUE + cambio +
    // Colores.RESET));

    Cliente clienteA5 = new Cliente();
    clienteA5.setTelefonos(new String[] { "600 12 31 23", "911 23 45 67" });
    clienteA5.setSaldoPendiente(200);
    System.out.println(Colores.BLUE + "Saldo: " + Colores.PURPLE + clienteA5.getSaldoPendiente() + " euros");

    clienteA5.addPropertyChangeListener(
        evt -> System.out.println(Colores.BLUE + "Nuevo Saldo: " + Colores.PURPLE + evt.getNewValue() + " euros"));

    try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("cliente.ser"))) {
      out.writeObject(clienteA5);
    }

    Cliente recuperado;
    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("cliente.ser"))) {
      recuperado = (Cliente) in.readObject();
    }

    System.out.println(Colores.BLUE + "Original: " + Colores.YELLOW + clienteA5);
    System.out.println(Colores.BLUE + "Recuperado: " + Colores.YELLOW + recuperado);

    System.out.println(Colores.GREEN + "3.- " + Colores.WHITE
        + "En el original sale la ultimaConsulta que se registro al acceder a saldoPendiente con getSaldoPendiente pues ahí se registra ultimaConsulta, una vez serilizado al ser la variable transient cuando se recupera pasa a su valor por defecto que en este caso es null.");

    recuperado.setSaldoPendiente(500);
    System.out.println(Colores.GREEN + "4.- " + Colores.WHITE
        + "No se ejecuta el oyente porque se esta aplicando sobre el cliente recuperado el cuál ya no tiene oyente pues las lambdas no se guardan al deserializar pues no forma parte de una propiedad del objeto para poder recordarlo como sus atributos");

    System.out.println(Colores.GREEN + "5.- El error: " + Colores.WHITE +  "Exception in thread \"main\" java.io.InvalidClassException: es.dam.ud3.clientes.modelo.Cliente; local class incompatible: stream classdesc serialVersionUID = 1, local class serialVersionUID = 2\r\n" + //
            "        at java.base/java.io.ObjectStreamClass.initNonProxy(Unknown Source)\r\n" + //
            "        at java.base/java.io.ObjectInputStream.readNonProxyDesc(Unknown Source)\r\n" + //
            "        at java.base/java.io.ObjectInputStream.readClassDesc(Unknown Source)\r\n" + //
            "        at java.base/java.io.ObjectInputStream.readOrdinaryObject(Unknown Source)\r\n" + //
            "        at java.base/java.io.ObjectInputStream.readObject0(Unknown Source)\r\n" + //
            "        at java.base/java.io.ObjectInputStream.readObject(Unknown Source)\r\n" + //
            "        at java.base/java.io.ObjectInputStream.readObject(Unknown Source)\r\n" + //
            "        at es.dam.ud3.clientes.PruebaA5.main(PruebaA5.java:79)" + Colores.WHITE
        + Colores.GREEN + "\nSale este error porque el cliente se guardó con serialVersionUID = 1 y luego lo intentamos recuperar con la clase cambiada a serialVersionUID = 2. Como los números no coinciden, Java entiende que son versiones incompatibles y no deja recuperar el objeto. Si volvemos a poner el serialVersionUID a 1, se puede leer otra vez el archivo que habíamos guardado.");
    
  }
}
