package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;

@Entity
@Table(name = "maderas_macizas")
@PrimaryKeyJoinColumn(name = "id")
public class MaderaMaciza extends Insumo {

  @Column(name = "largo_mm", nullable = false)
  private Integer largoMm;

  @Column(name = "ancho_mm", nullable = false)
  private Integer anchoMm;

  @Column(name = "espesor_mm", nullable = false)
  private Integer espesorMm;

  @Column(nullable = false, length = 100)
  private String especie;

  @Column(nullable = false)
  private Boolean cepillada;

  public MaderaMaciza() {}

  public MaderaMaciza(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      Integer largoMm,
      Integer anchoMm,
      Integer espesorMm,
      String especie,
      Boolean cepillada) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.largoMm = largoMm;
    this.anchoMm = anchoMm;
    this.espesorMm = espesorMm;
    this.especie = especie;
    this.cepillada = cepillada;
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

  public Integer getEspesorMm() {
    return espesorMm;
  }

  public void setEspesorMm(Integer espesorMm) {
    this.espesorMm = espesorMm;
  }

  public String getEspecie() {
    return especie;
  }

  public void setEspecie(String especie) {
    this.especie = especie;
  }

  public Boolean getCepillada() {
    return cepillada;
  }

  public void setCepillada(Boolean cepillada) {
    this.cepillada = cepillada;
  }
}
