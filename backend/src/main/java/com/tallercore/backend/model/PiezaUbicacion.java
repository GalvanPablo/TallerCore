package com.tallercore.backend.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "piezas_ubicaciones")
public class PiezaUbicacion {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "hoja_corte_id", nullable = false)
  private HojaCorte hojaCorte;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "pieza_id", nullable = false)
  private Pieza pieza;

  @Column(name = "posicion_x_mm", nullable = false)
  private Integer posicionXMm;

  // Null si es corte lineal 1D
  @Column(name = "posicion_y_mm")
  private Integer posicionYMm;

  @Column(name = "largo_corte_mm", nullable = false)
  private Integer largoCorteMm;

  // Null si es corte lineal 1D
  @Column(name = "ancho_corte_mm")
  private Integer anchoCorteMm;

  @Column(nullable = false)
  private Boolean rotada;

  public PiezaUbicacion() {}

  public PiezaUbicacion(
      HojaCorte hojaCorte,
      Pieza pieza,
      Integer posicionXMm,
      Integer posicionYMm,
      Integer largoCorteMm,
      Integer anchoCorteMm,
      Boolean rotada) {
    this.hojaCorte = hojaCorte;
    this.pieza = pieza;
    this.posicionXMm = posicionXMm;
    this.posicionYMm = posicionYMm;
    this.largoCorteMm = largoCorteMm;
    this.anchoCorteMm = anchoCorteMm;
    this.rotada = rotada;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public HojaCorte getHojaCorte() {
    return hojaCorte;
  }

  public void setHojaCorte(HojaCorte hojaCorte) {
    this.hojaCorte = hojaCorte;
  }

  public Pieza getPieza() {
    return pieza;
  }

  public void setPieza(Pieza pieza) {
    this.pieza = pieza;
  }

  public Integer getPosicionXMm() {
    return posicionXMm;
  }

  public void setPosicionXMm(Integer posicionXMm) {
    this.posicionXMm = posicionXMm;
  }

  public Integer getPosicionYMm() {
    return posicionYMm;
  }

  public void setPosicionYMm(Integer posicionYMm) {
    this.posicionYMm = posicionYMm;
  }

  public Integer getLargoCorteMm() {
    return largoCorteMm;
  }

  public void setLargoCorteMm(Integer largoCorteMm) {
    this.largoCorteMm = largoCorteMm;
  }

  public Integer getAnchoCorteMm() {
    return anchoCorteMm;
  }

  public void setAnchoCorteMm(Integer anchoCorteMm) {
    this.anchoCorteMm = anchoCorteMm;
  }

  public Boolean getRotada() {
    return rotada;
  }

  public void setRotada(Boolean rotada) {
    this.rotada = rotada;
  }
}
