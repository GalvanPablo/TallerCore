package com.tallercore.backend.model;

import com.tallercore.backend.model.insumo.Insumo;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "stock_insumos")
public class StockInsumo {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "taller_id", nullable = false)
  private Taller taller;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "insumo_id", nullable = false)
  private Insumo insumo;

  @Column(nullable = false, precision = 10, scale = 2)
  private BigDecimal cantidad;

  @Column(name = "es_recorte", nullable = false)
  private Boolean esRecorte;

  // Obligatorio si esRecorte es true; null si es unidad comercial entera o unitaria
  @Column(name = "largo_mm", precision = 7, scale = 2)
  private BigDecimal largoMm;

  // Obligatorio solo en recortes 2D (tableros, chapas); null en recortes 1D o enteros
  @Column(name = "ancho_mm", precision = 7, scale = 2)
  private BigDecimal anchoMm;

  @Column(length = 100)
  private String ubicacion;

  public StockInsumo() {}

  public StockInsumo(
      Taller taller,
      Insumo insumo,
      BigDecimal cantidad,
      Boolean esRecorte,
      BigDecimal largoMm,
      BigDecimal anchoMm,
      String ubicacion) {
    this.taller = taller;
    this.insumo = insumo;
    this.cantidad = cantidad;
    this.esRecorte = esRecorte;
    this.largoMm = largoMm;
    this.anchoMm = anchoMm;
    this.ubicacion = ubicacion;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public Taller getTaller() {
    return taller;
  }

  public void setTaller(Taller taller) {
    this.taller = taller;
  }

  public Insumo getInsumo() {
    return insumo;
  }

  public void setInsumo(Insumo insumo) {
    this.insumo = insumo;
  }

  public BigDecimal getCantidad() {
    return cantidad;
  }

  public void setCantidad(BigDecimal cantidad) {
    this.cantidad = cantidad;
  }

  public Boolean getEsRecorte() {
    return esRecorte;
  }

  public void setEsRecorte(Boolean esRecorte) {
    this.esRecorte = esRecorte;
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

  public String getUbicacion() {
    return ubicacion;
  }

  public void setUbicacion(String ubicacion) {
    this.ubicacion = ubicacion;
  }
}
