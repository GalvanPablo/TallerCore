package com.tallercore.backend.model;

import com.tallercore.backend.model.insumo.Insumo;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "piezas")
public class Pieza {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "subconjunto_id", nullable = false)
  private Subconjunto subconjunto;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "insumo_id", nullable = false)
  private Insumo insumo;

  @Column(nullable = false, length = 150)
  private String nombre;

  @Column(nullable = false)
  private Integer cantidad;

  @Column(name = "largo_mm", nullable = false)
  private Integer largoMm;

  // Obligatorio para cortes 2D; null si es corte lineal 1D (caños/perfiles)
  @Column(name = "ancho_mm")
  private Integer anchoMm;

  @Column(name = "rotacion_permitida", nullable = false)
  private Boolean rotacionPermitida;

  @Column(nullable = false)
  private Boolean cortada;

  public Pieza() {}

  public Pieza(
      Subconjunto subconjunto,
      Insumo insumo,
      String nombre,
      Integer cantidad,
      Integer largoMm,
      Integer anchoMm,
      Boolean rotacionPermitida,
      Boolean cortada) {
    this.subconjunto = subconjunto;
    this.insumo = insumo;
    this.nombre = nombre;
    this.cantidad = cantidad;
    this.largoMm = largoMm;
    this.anchoMm = anchoMm;
    this.rotacionPermitida = rotacionPermitida;
    this.cortada = cortada;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public Subconjunto getSubconjunto() {
    return subconjunto;
  }

  public void setSubconjunto(Subconjunto subconjunto) {
    this.subconjunto = subconjunto;
  }

  public Insumo getInsumo() {
    return insumo;
  }

  public void setInsumo(Insumo insumo) {
    this.insumo = insumo;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public Integer getCantidad() {
    return cantidad;
  }

  public void setCantidad(Integer cantidad) {
    this.cantidad = cantidad;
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

  public Boolean getRotacionPermitida() {
    return rotacionPermitida;
  }

  public void setRotacionPermitida(Boolean rotacionPermitida) {
    this.rotacionPermitida = rotacionPermitida;
  }

  public Boolean getCortada() {
    return cortada;
  }

  public void setCortada(Boolean cortada) {
    this.cortada = cortada;
  }
}
