package es.dam.ud3.clientes.modelo;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class Cliente implements Serializable {

  private static final long serialVersionUID = 1L;
  private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

  private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
  private final VetoableChangeSupport vcs = new VetoableChangeSupport(this);

  public void addPropertyChangeListener(PropertyChangeListener l) {
    pcs.addPropertyChangeListener(l);
  }

  public void removePropertyChangeListener(PropertyChangeListener l) {
    pcs.removePropertyChangeListener(l);
  }

  public void addVetoableChangeListener(VetoableChangeListener l) {
    vcs.addVetoableChangeListener(l);
  }

  public void removeVetoableChangeListener(VetoableChangeListener l) {
    vcs.removeVetoableChangeListener(l);
  }

  private int id;

  private String nombre;

  private String email;

  private double limiteCredito;

  private double saldoPendiente;

  private boolean vip;

  private String[] telefonos;

  private transient LocalDateTime ultimaConsulta;

  public Cliente() {
  }

  public Cliente(int id, String nombre, String email, double limiteCredito) {
    this.id = id;
    this.nombre = nombre;
    this.email = email;
    this.limiteCredito = limiteCredito;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String nuevoEmail) throws PropertyVetoException {
    String anterior = this.email;
    vcs.fireVetoableChange("email", anterior, nuevoEmail);
    this.email = nuevoEmail;
    pcs.firePropertyChange("email", anterior, nuevoEmail);
  }

  public double getLimiteCredito() {
    return limiteCredito;
  }

  public void setLimiteCredito(double limiteCredito) {
    this.limiteCredito = limiteCredito;
  }

  public double getSaldoPendiente() {
    ultimaConsulta = LocalDateTime.now();
    return saldoPendiente;
  }

  public String getUltimaConsultaFormateada() {
    return ultimaConsulta == null ? "null" : ultimaConsulta.format(FORMATO_FECHA);
  }

  public void setSaldoPendiente(double nuevoSaldo) {
    double anterior = this.saldoPendiente;
    this.saldoPendiente = nuevoSaldo;
    pcs.firePropertyChange("saldoPendiente", anterior, nuevoSaldo);
  }

  public boolean isVip() {
    return vip;
  }

  public void setVip(boolean vip) {
    this.vip = vip;
  }

  public String[] getTelefonos() {
    return telefonos;
  }

  public void setTelefonos(String[] telefonos) {
    this.telefonos = telefonos;
  }

  public String getTelefonos(int i) {
    return telefonos[i];
  }

  public void setTelefonos(int i, String valor) {
    telefonos[i] = valor;
  }

  @Override
  public String toString() {
    return "Cliente [id=" + id + ", nombre=" + nombre + ", email=" + email + ", limiteCredito=" + limiteCredito
        + ", saldoPendiente=" + saldoPendiente + ", vip=" + vip + ", telefonos=" + Arrays.toString(telefonos)
        + ", ultimaConsulta=" + getUltimaConsultaFormateada() + "]";
  }

}
