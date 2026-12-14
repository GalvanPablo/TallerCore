package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "quimicos_acabados")
@PrimaryKeyJoinColumn(name = "id")
public class QuimicoAcabado extends Insumo {

  @Column(name = "contenido_neto", precision = 7, scale = 2)
  private BigDecimal contenidoNeto;

  @Column(length = 100)
  private String base;

  @Column(length = 100)
  private String color;

  public QuimicoAcabado() {}

  public QuimicoAcabado(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      BigDecimal contenidoNeto,
      String base,
      String color) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.contenidoNeto = contenidoNeto;
    this.base = base;
    this.color = color;
  }

  public BigDecimal getContenidoNeto() {
    return contenidoNeto;
  }

  public void setContenidoNeto(BigDecimal contenidoNeto) {
    this.contenidoNeto = contenidoNeto;
  }

  public String getBase() {
    return base;
  }

  public void setBase(String base) {
    this.base = base;
  }

  public String getColor() {
    return color;
  }

  public void setColor(String color) {
    this.color = color;
  }
}
