package com.tallercore.backend.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "unidades_comerciales")
public class UnidadComercial {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(nullable = false, unique = true, length = 50)
  private String nombre;

  @Column(nullable = false, unique = true, length = 15)
  private String simbolo;

  public UnidadComercial() {}

  public UnidadComercial(String nombre, String simbolo) {
    this.nombre = nombre;
    this.simbolo = simbolo;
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

  public String getSimbolo() {
    return simbolo;
  }

  public void setSimbolo(String simbolo) {
    this.simbolo = simbolo;
  }
}
