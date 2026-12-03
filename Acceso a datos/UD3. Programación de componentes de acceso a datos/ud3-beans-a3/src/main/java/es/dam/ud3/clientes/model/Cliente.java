package es.dam.ud3.clientes.model;

import java.io.Serializable;
import java.util.Arrays;

/**
 * Representa un cliente del sistema y está implementado como un JavaBean.
 *
 * <p>La clase cumple las cuatro reglas de la especificación JavaBeans:</p>
 * <ol>
 *   <li>Tiene un constructor público sin argumentos.</li>
 *   <li>Implementa {@link Serializable}.</li>
 *   <li>Todos sus atributos son privados.</li>
 *   <li>Expone sus propiedades mediante métodos {@code get}/{@code set} con la
 *       nomenclatura establecida.</li>
 * </ol>
 *
 * <p>Las propiedades simples son {@code id}, {@code nombre}, {@code email},
 * {@code limiteCredito}, {@code saldoPendiente} y {@code vip}. La propiedad
 * {@code telefonos} es indexada y dispone de métodos para obtener y modificar
 * tanto el array completo como un elemento concreto.</p>
 *
 * <p>El getter de la propiedad booleana {@code vip} es {@link #isVip()}; el
 * introspector de JavaBeans elimina el prefijo {@code is} y registra la
 * propiedad como {@code vip}.</p>
 *
 * @author Jhont
 * @version 1.0
 * @see java.beans.Introspector
 * @see Serializable
 */
public class Cliente implements Serializable {

  /** Identificador de versión usado durante la serialización. */
  private static final long serialVersionUID = 1L;

  /** Identificador único del cliente. */
  private int id;

  /** Nombre completo del cliente. */
  private String nombre;

  /** Dirección de correo electrónico del cliente. */
  private String email;

  /** Límite de crédito concedido al cliente. */
  private double limiteCredito;

  /** Saldo pendiente del cliente. */
  private double saldoPendiente;

  /** Indica si el cliente es VIP. */
  private boolean vip;

  /** Teléfonos de contacto del cliente. */
  private String[] telefonos;

  /**
   * Crea un cliente sin datos inicializados.
   *
   * <p>Este constructor público sin argumentos es obligatorio para que las
   * herramientas de introspección y los contenedores puedan instanciar el
   * bean.</p>
   */
  public Cliente() {
  }

  /**
   * Crea un cliente con sus datos básicos.
   *
   * @param id            identificador del cliente
   * @param nombre        nombre completo del cliente
   * @param email         dirección de correo electrónico
   * @param limiteCredito límite de crédito concedido
   */
  public Cliente(int id, String nombre, String email, double limiteCredito) {
    this.id = id;
    this.nombre = nombre;
    this.email = email;
    this.limiteCredito = limiteCredito;
  }

  /**
   * Devuelve el identificador del cliente.
   *
   * @return el identificador del cliente
   */
  public int getId() {
    return id;
  }

  /**
   * Establece el identificador del cliente.
   *
   * @param id el nuevo identificador
   */
  public void setId(int id) {
    this.id = id;
  }

  /**
   * Devuelve el nombre completo del cliente.
   *
   * @return el nombre del cliente
   */
  public String getNombre() {
    return nombre;
  }

  /**
   * Establece el nombre completo del cliente.
   *
   * @param nombre el nuevo nombre
   */
  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  /**
   * Devuelve el correo electrónico del cliente.
   *
   * @return la dirección de correo electrónico
   */
  public String getEmail() {
    return email;
  }

  /**
   * Establece el correo electrónico del cliente.
   *
   * @param email la nueva dirección de correo electrónico
   */
  public void setEmail(String email) {
    this.email = email;
  }

  /**
   * Devuelve el límite de crédito del cliente.
   *
   * @return el límite de crédito
   */
  public double getLimiteCredito() {
    return limiteCredito;
  }

  /**
   * Establece el límite de crédito del cliente.
   *
   * @param limiteCredito el nuevo límite de crédito
   */
  public void setLimiteCredito(double limiteCredito) {
    this.limiteCredito = limiteCredito;
  }

  /**
   * Devuelve el saldo pendiente del cliente.
   *
   * @return el saldo pendiente
   */
  public double getSaldoPendiente() {
    return saldoPendiente;
  }

  /**
   * Establece el saldo pendiente del cliente.
   *
   * @param saldoPendiente el nuevo saldo pendiente
   */
  public void setSaldoPendiente(double saldoPendiente) {
    this.saldoPendiente = saldoPendiente;
  }

  /**
   * Indica si el cliente es VIP.
   *
   * @return {@code true} si el cliente es VIP; {@code false} en caso contrario
   */
  public boolean isVip() {
    return vip;
  }

  /**
   * Establece si el cliente es VIP.
   *
   * @param vip {@code true} para marcar al cliente como VIP
   */
  public void setVip(boolean vip) {
    this.vip = vip;
  }

  /**
   * Devuelve el array completo de teléfonos del cliente.
   *
   * @return el array de teléfonos, o {@code null} si no se ha asignado
   */
  public String[] getTelefonos() {
    return telefonos;
  }

  /**
   * Establece el array completo de teléfonos del cliente.
   *
   * @param telefonos el nuevo array de teléfonos
   */
  public void setTelefonos(String[] telefonos) {
    this.telefonos = telefonos;
  }

  /**
   * Devuelve el teléfono almacenado en la posición indicada.
   *
   * @param i índice del teléfono que se desea obtener
   * @return el teléfono situado en la posición {@code i}
   * @throws NullPointerException           si el array de teléfonos es
   *                                        {@code null}
   * @throws ArrayIndexOutOfBoundsException si {@code i} está fuera del rango
   *                                        válido del array
   */
  public String getTelefonos(int i) {
    return telefonos[i];
  }

  /**
   * Modifica el teléfono almacenado en la posición indicada.
   *
   * @param i     índice del teléfono que se desea modificar
   * @param valor nuevo teléfono
   * @throws NullPointerException           si el array de teléfonos es
   *                                        {@code null}
   * @throws ArrayIndexOutOfBoundsException si {@code i} está fuera del rango
   *                                        válido del array
   */
  public void setTelefonos(int i, String valor) {
    telefonos[i] = valor;
  }

  /**
   * Devuelve una representación textual de todos los datos del cliente.
   *
   * @return una cadena con los valores de las propiedades del cliente
   */
  @Override
  public String toString() {
    return "Cliente [id=" + id + ", nombre=" + nombre + ", email=" + email
        + ", limiteCredito=" + limiteCredito + ", saldoPendiente=" + saldoPendiente
        + ", vip=" + vip + ", telefonos=" + Arrays.toString(telefonos) + "]";
  }
}
