package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "perfiles_angulo")
@PrimaryKeyJoinColumn(name = "id")
public class PerfilAngulo extends Insumo {

  @Column(name = "ala_a_mm", nullable = false, precision = 6, scale = 2)
  private BigDecimal alaAMm;

  @Column(name = "ala_b_mm", nullable = false, precision = 6, scale = 2)
  private BigDecimal alaBMm;

  @Column(name = "espesor_mm", nullable = false, precision = 5, scale = 2)
  private BigDecimal espesorMm;

  @Column(name = "largo_barra_mm", nullable = false)
  private Integer largoBarraMm;

  public PerfilAngulo() {}

  public PerfilAngulo(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      BigDecimal alaAMm,
      BigDecimal alaBMm,
      BigDecimal espesorMm,
      Integer largoBarraMm) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.alaAMm = alaAMm;
    this.alaBMm = alaBMm;
    this.espesorMm = espesorMm;
    this.largoBarraMm = largoBarraMm;
  }

  public BigDecimal getAlaAMm() {
    return alaAMm;
  }

  public void setAlaAMm(BigDecimal alaAMm) {
    this.alaAMm = alaAMm;
  }

  public BigDecimal getAlaBMm() {
    return alaBMm;
  }

  public void setAlaBMm(BigDecimal alaBMm) {
    this.alaBMm = alaBMm;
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
