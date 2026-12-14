package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tableros")
@PrimaryKeyJoinColumn(name = "id")
public class Tablero extends Insumo {

  @Column(name = "largo_mm", nullable = false)
  private Integer largoMm;

  @Column(name = "ancho_mm", nullable = false)
  private Integer anchoMm;

  @Column(name = "espesor_mm", nullable = false, precision = 5, scale = 2)
  private BigDecimal espesorMm;

  @Column(name = "material_base", nullable = false, length = 100)
  private String materialBase;

  @Column(name = "color_acabado", nullable = false, length = 100)
  private String colorAcabado;

  @Column(name = "tiene_veta", nullable = false)
  private Boolean tieneVeta;

  public Tablero() {}

  public Tablero(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      Integer largoMm,
      Integer anchoMm,
      BigDecimal espesorMm,
      String materialBase,
      String colorAcabado,
      Boolean tieneVeta) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.largoMm = largoMm;
    this.anchoMm = anchoMm;
    this.espesorMm = espesorMm;
    this.materialBase = materialBase;
    this.colorAcabado = colorAcabado;
    this.tieneVeta = tieneVeta;
  }

  public Integer getLargoMm() {
    return largoMm;
  }

  public void setLargoMm(Integer largoMm) {
    this.largoMm = largoMm;
  }

  public Integer getAnchoMm() {
    return anchoMm;
  }

  public void setAnchoMm(Integer anchoMm) {
    this.anchoMm = anchoMm;
  }

  public BigDecimal getEspesorMm() {
    return espesorMm;
  }

  public void setEspesorMm(BigDecimal espesorMm) {
    this.espesorMm = espesorMm;
  }

  public String getMaterialBase() {
    return materialBase;
  }

  public void setMaterialBase(String materialBase) {
    this.materialBase = materialBase;
  }

  public String getColorAcabado() {
    return colorAcabado;
  }

  public void setColorAcabado(String colorAcabado) {
    this.colorAcabado = colorAcabado;
  }

  public Boolean getTieneVeta() {
    return tieneVeta;
  }

  public void setTieneVeta(Boolean tieneVeta) {
    this.tieneVeta = tieneVeta;
  }
}
