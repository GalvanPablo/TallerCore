package com.tallercore.backend.model;

import com.tallercore.backend.model.insumo.Insumo;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "hojas_corte")
public class HojaCorte {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "plan_corte_id", nullable = false)
  private PlanCorte planCorte;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "insumo_id", nullable = false)
  private Insumo insumo;

  // Opcional: apunta al stock físico usado; es null si el material debe comprarse
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "stock_insumo_id")
  private StockInsumo stockInsumo;

  @Column(name = "numero_hoja", nullable = false)
  private Integer numeroHoja;

  @Column(name = "largo_total_mm", nullable = false)
  private Integer largoTotalMm;

  // Null si es un corte lineal 1D (caños o perfiles)
  @Column(name = "ancho_total_mm")
  private Integer anchoTotalMm;

  @Column(name = "aprovechamiento_pct", nullable = false, precision = 5, scale = 2)
  private BigDecimal aprovechamientoPct;

  public HojaCorte() {}

  public HojaCorte(
      PlanCorte planCorte,
      Insumo insumo,
      StockInsumo stockInsumo,
      Integer numeroHoja,
      Integer largoTotalMm,
      Integer anchoTotalMm,
      BigDecimal aprovechamientoPct) {
    this.planCorte = planCorte;
    this.insumo = insumo;
    this.stockInsumo = stockInsumo;
    this.numeroHoja = numeroHoja;
    this.largoTotalMm = largoTotalMm;
    this.anchoTotalMm = anchoTotalMm;
    this.aprovechamientoPct = aprovechamientoPct;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public PlanCorte getPlanCorte() {
    return planCorte;
  }

  public void setPlanCorte(PlanCorte planCorte) {
    this.planCorte = planCorte;
  }

  public Insumo getInsumo() {
    return insumo;
  }

  public void setInsumo(Insumo insumo) {
    this.insumo = insumo;
  }

  public StockInsumo getStockInsumo() {
    return stockInsumo;
  }

  public void setStockInsumo(StockInsumo stockInsumo) {
    this.stockInsumo = stockInsumo;
  }

  public Integer getNumeroHoja() {
    return numeroHoja;
  }

  public void setNumeroHoja(Integer numeroHoja) {
    this.numeroHoja = numeroHoja;
  }

  public Integer getLargoTotalMm() {
    return largoTotalMm;
  }

  public void setLargoTotalMm(Integer largoTotalMm) {
    this.largoTotalMm = largoTotalMm;
  }

  public Integer getAnchoTotalMm() {
    return anchoTotalMm;
  }

  public void setAnchoTotalMm(Integer anchoTotalMm) {
    this.anchoTotalMm = anchoTotalMm;
  }

  public BigDecimal getAprovechamientoPct() {
    return aprovechamientoPct;
  }

  public void setAprovechamientoPct(BigDecimal aprovechamientoPct) {
    this.aprovechamientoPct = aprovechamientoPct;
  }
}
