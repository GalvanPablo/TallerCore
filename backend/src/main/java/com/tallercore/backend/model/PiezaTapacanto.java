package com.tallercore.backend.model;

import com.tallercore.backend.model.enums.BordePieza;
import com.tallercore.backend.model.insumo.Tapacanto;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "piezas_tapacantos")
public class PiezaTapacanto {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "pieza_id", nullable = false)
  private Pieza pieza;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tapacanto_insumo_id", nullable = false)
  private Tapacanto tapacanto;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 15)
  private BordePieza borde;

  public PiezaTapacanto() {}

  public PiezaTapacanto(Pieza pieza, Tapacanto tapacanto, BordePieza borde) {
    this.pieza = pieza;
    this.tapacanto = tapacanto;
    this.borde = borde;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public Pieza getPieza() {
    return pieza;
  }

  public void setPieza(Pieza pieza) {
    this.pieza = pieza;
  }

  public Tapacanto getTapacanto() {
    return tapacanto;
  }

  public void setTapacanto(Tapacanto tapacanto) {
    this.tapacanto = tapacanto;
  }

  public BordePieza getBorde() {
    return borde;
  }

  public void setBorde(BordePieza borde) {
    this.borde = borde;
  }
}
