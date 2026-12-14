package com.tallercore.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "proyectos")
public class Proyecto {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "taller_id", nullable = false)
  private Taller taller;

  @Column(nullable = false, length = 150)
  private String nombre;

  @Column(columnDefinition = "TEXT")
  private String descripcion;

  @Column(name = "fecha_inicio")
  private LocalDate fechaInicio;

  @Column(name = "fecha_finalizacion")
  private LocalDate fechaFinalizacion;

  public Proyecto() {}

  public Proyecto(
      Taller taller,
      String nombre,
      String descripcion,
      LocalDate fechaInicio,
      LocalDate fechaFinalizacion) {
    this.taller = taller;
    this.nombre = nombre;
    this.descripcion = descripcion;
    this.fechaInicio = fechaInicio;
    this.fechaFinalizacion = fechaFinalizacion;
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

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  public LocalDate getFechaInicio() {
    return fechaInicio;
  }

  public void setFechaInicio(LocalDate fechaInicio) {
    this.fechaInicio = fechaInicio;
  }

  public LocalDate getFechaFinalizacion() {
    return fechaFinalizacion;
  }

  public void setFechaFinalizacion(LocalDate fechaFinalizacion) {
    this.fechaFinalizacion = fechaFinalizacion;
  }
}
