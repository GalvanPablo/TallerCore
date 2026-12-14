package com.tallercore.backend.model;

import com.tallercore.backend.model.enums.EstadoModulo;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "modulos")
public class Modulo {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "proyecto_id", nullable = false)
  private Proyecto proyecto;

  @Column(nullable = false, length = 150)
  private String nombre;

  @Column(nullable = false)
  private Integer cantidad;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 30)
  private EstadoModulo estado;

  public Modulo() {}

  public Modulo(Proyecto proyecto, String nombre, Integer cantidad, EstadoModulo estado) {
    this.proyecto = proyecto;
    this.nombre = nombre;
    this.cantidad = cantidad;
    this.estado = estado;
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

  public EstadoModulo getEstado() {
    return estado;
  }

  public void setEstado(EstadoModulo estado) {
    this.estado = estado;
  }
}
