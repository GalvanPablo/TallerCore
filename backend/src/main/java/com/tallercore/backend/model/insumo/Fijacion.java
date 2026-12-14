package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "fijaciones")
@PrimaryKeyJoinColumn(name = "id")
public class Fijacion extends Insumo {

  @Column(name = "diametro_mm", precision = 5, scale = 2)
  private BigDecimal diametroMm;

  @Column(name = "largo_mm", precision = 6, scale = 2)
  private BigDecimal largoMm;

  @Column(length = 100)
  private String material;

  public Fijacion() {}

  public Fijacion(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      BigDecimal diametroMm,
      BigDecimal largoMm,
      String material) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.diametroMm = diametroMm;
    this.largoMm = largoMm;
    this.material = material;
  }

  public BigDecimal getDiametroMm() {
    return diametroMm;
  }

  public void setDiametroMm(BigDecimal diametroMm) {
    this.diametroMm = diametroMm;
  }

  public BigDecimal getLargoMm() {
    return largoMm;
  }

  public void setLargoMm(BigDecimal largoMm) {
    this.largoMm = largoMm;
  }

  public String getMaterial() {
    return material;
  }

  public void setMaterial(String material) {
    this.material = material;
  }
}
