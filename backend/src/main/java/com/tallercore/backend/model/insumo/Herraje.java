package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;

@Entity
@Table(name = "herrajes")
@PrimaryKeyJoinColumn(name = "id")
public class Herraje extends Insumo {

  @Column(length = 100)
  private String marca;

  @Column(length = 100)
  private String modelo;

  @Column(length = 100)
  private String terminacion;

  public Herraje() {}

  public Herraje(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      String marca,
      String modelo,
      String terminacion) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.marca = marca;
    this.modelo = modelo;
    this.terminacion = terminacion;
  }

  public String getMarca() {
    return marca;
  }

  public void setMarca(String marca) {
    this.marca = marca;
  }

  public String getModelo() {
    return modelo;
  }

  public void setModelo(String modelo) {
    this.modelo = modelo;
  }

  public String getTerminacion() {
    return terminacion;
  }

  public void setTerminacion(String terminacion) {
    this.terminacion = terminacion;
  }
}
