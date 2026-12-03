package es.dam.ud3.clientes.utils;

/**
 * Constantes con secuencias ANSI para colorear la salida por consola.
 *
 * <p>Cada constante contiene el código de escape ANSI correspondiente. Para
 * restablecer el color y el estilo predeterminados se utiliza {@link #RESET}.</p>
 *
 * @author Jhont
 * @version 1.0
 */
public final class Colores {

  /** Restablece el color y el estilo predeterminados de la consola. */
  public static final String RESET = "\u001B[0m";

  /** Color blanco con texto resaltado. */
  public static final String WHITE = "\u001B[97;1m";

  /** Color rojo con texto resaltado. */
  public static final String RED = "\u001B[31;1m";

  /** Color verde con texto resaltado. */
  public static final String GREEN = "\u001B[32;1m";

  /** Color azul con texto resaltado. */
  public static final String BLUE = "\u001B[34;1m";

  /** Color amarillo con texto resaltado. */
  public static final String YELLOW = "\u001B[33;1m";

  /** Color morado con texto resaltado. */
  public static final String PURPLE = "\u001B[35;1m";

  /** Constructor privado para evitar instanciar esta clase de utilidades. */
  private Colores() {
  }
}
