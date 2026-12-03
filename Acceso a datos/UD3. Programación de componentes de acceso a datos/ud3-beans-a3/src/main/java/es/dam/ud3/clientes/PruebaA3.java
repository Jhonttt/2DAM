package es.dam.ud3.clientes;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;

import es.dam.ud3.clientes.model.Cliente;
import es.dam.ud3.clientes.utils.Colores;

/**
 * Programa de prueba de la actividad A3.
 *
 * <p>Crea un {@link Cliente}, le asigna dos teléfonos, modifica el segundo
 * mediante el método indexado y muestra el resultado. Después utiliza
 * {@link Introspector} para listar las propiedades que detecta en el bean
 * junto con su tipo.</p>
 *
 * @author Jhont
 * @version 1.0
 */
public class PruebaA3 {

  /** Constructor privado: la clase solo contiene el método {@code main}. */
  private PruebaA3() {
  }

  /**
   * Punto de entrada del programa.
   *
   * @param args argumentos de la línea de comandos; no se utilizan
   * @throws IntrospectionException si se produce un error durante la
   *                                introspección de {@link Cliente}
   */
  public static void main(String[] args) throws IntrospectionException {

    Cliente cliente = new Cliente();
    cliente.setTelefonos(new String[] { "600 12 31 23", "911 23 45 67" });
    cliente.setTelefonos(1, "652 53 12 14");
    System.out.println(Colores.BLUE + "Teléfono de " + Colores.PURPLE + "Pablo Torrecilla Laiglesia" + Colores.BLUE
        + " para llamar: " + Colores.GREEN + "+34 " + cliente.getTelefonos(1));

    // La introspección recorre las propiedades del bean: pd.getName() devuelve
    // el nombre de la propiedad y pd.getPropertyType().getSimpleName(), su tipo.
    // Para un boolean, la convención JavaBeans admite el getter isVip(): el
    // introspector elimina el prefijo "is" y registra la propiedad como "vip",
    // no como "isVip". Del mismo modo, getTelefonos/setTelefonos definen la
    // propiedad indexada "telefonos" de tipo String[].
    BeanInfo info = Introspector.getBeanInfo(Cliente.class, Object.class);
    for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
      System.out.println(Colores.YELLOW + pd.getName() + Colores.WHITE + " -> " + Colores.BLUE + pd.getPropertyType().getSimpleName());
    }
  }
}
