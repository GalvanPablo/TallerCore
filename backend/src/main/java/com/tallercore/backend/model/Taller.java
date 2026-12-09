package com.tallercore.backend.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "talleres")
public class Taller {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(nullable = false, length = 120)
  private String nombre;

  public Taller() {}

  public Taller(String nombre) {
    this.nombre = nombre;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }
}
