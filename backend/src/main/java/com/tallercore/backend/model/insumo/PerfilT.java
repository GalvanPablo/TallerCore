package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "perfiles_t")
@PrimaryKeyJoinColumn(name = "id")
public class PerfilT extends Insumo {

  @Column(name = "ala_mm", nullable = false, precision = 6, scale = 2)
  private BigDecimal alaMm;

  @Column(name = "alma_mm", nullable = false, precision = 6, scale = 2)
  private BigDecimal almaMm;

  @Column(name = "espesor_mm", nullable = false, precision = 5, scale = 2)
  private BigDecimal espesorMm;

  @Column(name = "largo_barra_mm", nullable = false)
  private Integer largoBarraMm;

  public PerfilT() {}

  public PerfilT(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      BigDecimal alaMm,
      BigDecimal almaMm,
      BigDecimal espesorMm,
      Integer largoBarraMm) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.alaMm = alaMm;
    this.almaMm = almaMm;
    this.espesorMm = espesorMm;
    this.largoBarraMm = largoBarraMm;
  }

  public BigDecimal getAlaMm() {
    return alaMm;
  }

  public void setAlaMm(BigDecimal alaMm) {
    this.alaMm = alaMm;
  }

  public BigDecimal getAlmaMm() {
    return almaMm;
  }

  public void setAlmaMm(BigDecimal almaMm) {
    this.almaMm = almaMm;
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
