package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "planchuelas")
@PrimaryKeyJoinColumn(name = "id")
public class Planchuela extends Insumo {

  @Column(name = "ancho_mm", nullable = false, precision = 6, scale = 2)
  private BigDecimal anchoMm;

  @Column(name = "espesor_mm", nullable = false, precision = 5, scale = 2)
  private BigDecimal espesorMm;

  @Column(name = "largo_barra_mm", nullable = false)
  private Integer largoBarraMm;

  public Planchuela() {}

  public Planchuela(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      BigDecimal anchoMm,
      BigDecimal espesorMm,
      Integer largoBarraMm) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.anchoMm = anchoMm;
    this.espesorMm = espesorMm;
    this.largoBarraMm = largoBarraMm;
  }

  public BigDecimal getAnchoMm() {
    return anchoMm;
  }

  public void setAnchoMm(BigDecimal anchoMm) {
    this.anchoMm = anchoMm;
  }

  public BigDecimal getEspesorMm() {
    return espesorMm;
  }

  public void setEspesorMm(BigDecimal espesorMm) {
    this.espesorMm = espesorMm;
  }

  public Integer getLargoBarraMm() {
    return largoBarraMm;
  }

  public void setLargoBarraMm(Integer largoBarraMm) {
    this.largoBarraMm = largoBarraMm;
  }
}
