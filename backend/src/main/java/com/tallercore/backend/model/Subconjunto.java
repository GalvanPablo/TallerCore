package com.tallercore.backend.model;

import com.tallercore.backend.model.enums.EstadoSubconjunto;
import com.tallercore.backend.model.enums.TipoSubconjunto;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "subconjuntos")
public class Subconjunto {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "modulo_id", nullable = false)
  private Modulo modulo;

  @Column(nullable = false, length = 150)
  private String nombre;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 30)
  private TipoSubconjunto tipo;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 30)
  private EstadoSubconjunto estado;

  public Subconjunto() {}

  public Subconjunto(Modulo modulo, String nombre, TipoSubconjunto tipo, EstadoSubconjunto estado) {
    this.modulo = modulo;
    this.nombre = nombre;
    this.tipo = tipo;
    this.estado = estado;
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

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public TipoSubconjunto getTipo() {
    return tipo;
  }

  public void setTipo(TipoSubconjunto tipo) {
    this.tipo = tipo;
  }

  public EstadoSubconjunto getEstado() {
    return estado;
  }

  public void setEstado(EstadoSubconjunto estado) {
    this.estado = estado;
  }
}
