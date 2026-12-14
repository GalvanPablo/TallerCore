package com.tallercore.backend.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "planes_corte")
public class PlanCorte {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "proyecto_id", nullable = false)
  private Proyecto proyecto;

  @Column(name = "fecha_generacion", nullable = false)
  private LocalDateTime fechaGeneracion;

  @Column(name = "grosor_sierra_mm", nullable = false, precision = 4, scale = 2)
  private BigDecimal grosorSierraMm;

  @Column(name = "porcentaje_aprovechamiento", nullable = false, precision = 5, scale = 2)
  private BigDecimal porcentajeAprovechamiento;

  // true indica que el plan ya impactó en el inventario y generó recortes sobrantes
  @Column(nullable = false)
  private Boolean confirmado;

  public PlanCorte() {}

  public PlanCorte(
      Proyecto proyecto,
      LocalDateTime fechaGeneracion,
      BigDecimal grosorSierraMm,
      BigDecimal porcentajeAprovechamiento,
      Boolean confirmado) {
    this.proyecto = proyecto;
    this.fechaGeneracion = fechaGeneracion;
    this.grosorSierraMm = grosorSierraMm;
    this.porcentajeAprovechamiento = porcentajeAprovechamiento;
    this.confirmado = confirmado;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public Proyecto getProyecto() {
    return proyecto;
  }

  public void setProyecto(Proyecto proyecto) {
    this.proyecto = proyecto;
  }

  public LocalDateTime getFechaGeneracion() {
    return fechaGeneracion;
  }

  public void setFechaGeneracion(LocalDateTime fechaGeneracion) {
    this.fechaGeneracion = fechaGeneracion;
  }

  public BigDecimal getGrosorSierraMm() {
    return grosorSierraMm;
  }

  public void setGrosorSierraMm(BigDecimal grosorSierraMm) {
    this.grosorSierraMm = grosorSierraMm;
  }

  public BigDecimal getPorcentajeAprovechamiento() {
    return porcentajeAprovechamiento;
  }

  public void setPorcentajeAprovechamiento(BigDecimal porcentajeAprovechamiento) {
    this.porcentajeAprovechamiento = porcentajeAprovechamiento;
  }

  public Boolean getConfirmado() {
    return confirmado;
  }

  public void setConfirmado(Boolean confirmado) {
    this.confirmado = confirmado;
  }
}
