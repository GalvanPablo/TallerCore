package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "chapas")
@PrimaryKeyJoinColumn(name = "id")
public class Chapa extends Insumo {

  @Column(name = "largo_mm", nullable = false, precision = 7, scale = 2)
  private BigDecimal largoMm;

  @Column(name = "ancho_mm", nullable = false, precision = 7, scale = 2)
  private BigDecimal anchoMm;

  @Column(name = "espesor_mm", nullable = false, precision = 5, scale = 2)
  private BigDecimal espesorMm;

  @Column(name = "tipo_material", nullable = false, length = 100)
  private String tipoMaterial;

  public Chapa() {}

  public Chapa(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      BigDecimal largoMm,
      BigDecimal anchoMm,
      BigDecimal espesorMm,
      String tipoMaterial) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.largoMm = largoMm;
    this.anchoMm = anchoMm;
    this.espesorMm = espesorMm;
    this.tipoMaterial = tipoMaterial;
  }

  public BigDecimal getLargoMm() {
    return largoMm;
  }

  public void setLargoMm(BigDecimal largoMm) {
    this.largoMm = largoMm;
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

  public String getTipoMaterial() {
    return tipoMaterial;
  }

  public void setTipoMaterial(String tipoMaterial) {
    this.tipoMaterial = tipoMaterial;
  }
}
