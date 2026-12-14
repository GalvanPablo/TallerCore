package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "canos_estructurales")
@PrimaryKeyJoinColumn(name = "id")
public class CanoEstructural extends Insumo {

  @Column(name = "lado_a_mm", nullable = false, precision = 6, scale = 2)
  private BigDecimal ladoAMm;

  // Si es null, el caño es redondo y ladoAMm representa el diámetro
  @Column(name = "lado_b_mm", precision = 6, scale = 2)
  private BigDecimal ladoBMm;

  @Column(name = "espesor_mm", nullable = false, precision = 5, scale = 2)
  private BigDecimal espesorMm;

  @Column(name = "largo_barra_mm", nullable = false)
  private Integer largoBarraMm;

  public CanoEstructural() {}

  public CanoEstructural(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      BigDecimal ladoAMm,
      BigDecimal ladoBMm,
      BigDecimal espesorMm,
      Integer largoBarraMm) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.ladoAMm = ladoAMm;
    this.ladoBMm = ladoBMm;
    this.espesorMm = espesorMm;
    this.largoBarraMm = largoBarraMm;
  }

  public BigDecimal getLadoAMm() {
    return ladoAMm;
  }

  public void setLadoAMm(BigDecimal ladoAMm) {
    this.ladoAMm = ladoAMm;
  }

  public BigDecimal getLadoBMm() {
    return ladoBMm;
  }

  public void setLadoBMm(BigDecimal ladoBMm) {
    this.ladoBMm = ladoBMm;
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
