package es.ies.lazaro.model;

import java.io.Serializable;

public class Producto implements Serializable { // Regla 2
  public static final long serialVersionUID = 1L;

  // Regla 3
  private int id;
  private String descripcion;
  private String[] categorias = new String[0]; // propiedad indexada

  public Producto() {
  } // Regla 1

  public Producto(int id, String descripcion, int stockMinimo, String[] categorias) {
    this.id = id;
    this.descripcion = descripcion;
  }

  // Propiedades simples: Source -> Generate Getteros and Setters
  public int getId() { return id; }
  public void setId(int id) { this.id = id; }
  public String getDescripcion() { return descripcion; }
  public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

  // Propiedad indexada: cuatro métodos con el MISMO nombreH
  public String[] getCategorias() { return categorias; } // array completo
  public void setCategorias(String[] categorias) { this.categorias = categorias; }
  public String getCategorias(int i) { return categorias[i]; } // un elemento
  public void setCategorias(int i, String valor) { categorias[i] = valor; }

  @Override
  public String toString() {
    return id + " - " + descripcion + " " + java.util.Arrays.toString(categorias);
  }
  
}