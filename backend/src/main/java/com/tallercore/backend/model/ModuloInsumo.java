package com.tallercore.backend.model;

import com.tallercore.backend.model.insumo.Insumo;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "modulos_insumos")
public class ModuloInsumo {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "modulo_id", nullable = false)
  private Modulo modulo;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "insumo_id", nullable = false)
  private Insumo insumo;

  @Column(nullable = false, precision = 10, scale = 2)
  private BigDecimal cantidad;

  @Column(nullable = false)
  private Boolean disponible;

  public ModuloInsumo() {}

  public ModuloInsumo(Modulo modulo, Insumo insumo, BigDecimal cantidad, Boolean disponible) {
    this.modulo = modulo;
    this.insumo = insumo;
    this.cantidad = cantidad;
    this.disponible = disponible;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public Modulo getModulo() {
    return modulo;
  }

  public void setModulo(Modulo modulo) {
    this.modulo = modulo;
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

  public Boolean getDisponible() {
    return disponible;
  }

  public void setDisponible(Boolean disponible) {
    this.disponible = disponible;
  }
}
