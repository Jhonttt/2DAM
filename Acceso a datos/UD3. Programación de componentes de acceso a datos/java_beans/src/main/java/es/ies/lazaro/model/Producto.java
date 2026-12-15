package es.ies.lazaro.model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;
import java.util.Arrays;

public class Producto implements Serializable { // Regla 2
  public static final long serialVersionUID = 1L;

  // Regla 3
  private int id;
  private String descripcion;
  private int stockMinimo;
  private String[] categorias = new String[0]; // propiedad indexada

  private int stock;
  private double pvp;
  private transient boolean modificado; // no se guarda

  private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
  private final VetoableChangeSupport vcs = new VetoableChangeSupport(this);

  public Producto() {
  } // Regla 1

  public Producto(int id, String descripcion) {
    this.id = id;
    this.descripcion = descripcion;
  }

  // Propiedades simples: Source -> Generate Getteros and Setters
  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  public int getStockMinimo() {
    return stockMinimo;
  }

  public void setStockMinimo(int stockMinimo) {
    this.stockMinimo = stockMinimo;
  }

  // Propiedad indexada: cuatro métodos con el MISMO nombreH
  public String[] getCategorias() {
    return categorias;
  } // array completo

  public void setCategorias(String[] categorias) {
    this.categorias = categorias;
  }

  public String getCategorias(int i) {
    return categorias[i];
  } // un elemento

  public void setCategorias(int i, String valor) {
    categorias[i] = valor;
  }

  // Ligada
  public int getStock() {
    return stock;
  }

  public void setStock(int nuevoStock) {
    int anterior = this.stock; // 1.- guardo el antiguo
    this.stock = nuevoStock; // 2.- cambio
    pcs.firePropertyChange("stock", anterior, nuevoStock); // 3.- aviso
    this.modificado = true;
  }

  public void addPropertyChangeListener(PropertyChangeListener listener) {
    pcs.addPropertyChangeListener(listener);
  }

  public void removePropertyChangeListener(PropertyChangeListener listener) {
    pcs.removePropertyChangeListener(listener);
  }

  public double getPvp() {
    return pvp;
  }

  public void setPvp(double nuevoPvp) throws PropertyVetoException {
    double anterior = this.pvp;
    vcs.fireVetoableChange("pvp", anterior, nuevoPvp); // 1.- Pregunto (puede lanzar excepción)
    this.pvp = nuevoPvp; // 2.- Solo si nadie lo ha vetado
    this.modificado = true;
  }

  public void addVetoableChangeListener(VetoableChangeListener listener) {
    vcs.addVetoableChangeListener(listener);
  }
  public void removeVetoableChangeListener(VetoableChangeListener listener) {
    vcs.removeVetoableChangeListener(listener);
  }

  public boolean isModificado() {
    return modificado;
  }

  @Override
  public String toString() {
    return "Producto [id=" + id + ", descripcion=" + descripcion + ", categorias=" + Arrays.toString(categorias)
        + ", stock=" + stock + ", pvp=" + pvp + "]";
  }
}
