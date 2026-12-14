package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tapacantos")
@PrimaryKeyJoinColumn(name = "id")
public class Tapacanto extends Insumo {

  @Column(name = "ancho_mm", nullable = false, precision = 5, scale = 2)
  private BigDecimal anchoMm;

  @Column(name = "espesor_mm", nullable = false, precision = 4, scale = 2)
  private BigDecimal espesorMm;

  @Column(nullable = false, length = 50)
  private String material;

  @Column(name = "color_acabado", nullable = false, length = 100)
  private String colorAcabado;

  @Column(nullable = false)
  private Boolean preencolado;

  public Tapacanto() {}

  public Tapacanto(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      BigDecimal anchoMm,
      BigDecimal espesorMm,
      String material,
      String colorAcabado,
      Boolean preencolado) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.anchoMm = anchoMm;
    this.espesorMm = espesorMm;
    this.material = material;
    this.colorAcabado = colorAcabado;
    this.preencolado = preencolado;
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

  public String getMaterial() {
    return material;
  }

  public void setMaterial(String material) {
    this.material = material;
  }

  public String getColorAcabado() {
    return colorAcabado;
  }

  public void setColorAcabado(String colorAcabado) {
    this.colorAcabado = colorAcabado;
  }

  public Boolean getPreencolado() {
    return preencolado;
  }

  public void setPreencolado(Boolean preencolado) {
    this.preencolado = preencolado;
  }
}
