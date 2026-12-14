package com.tallercore.backend.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "clientes")
public class Cliente {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "taller_id", nullable = false)
  private Taller taller;

  @Column(nullable = false, length = 150)
  private String nombre;

  @Column(length = 50)
  private String telefono;

  @Column(length = 150)
  private String email;

  public Cliente() {}

  public Cliente(Taller taller, String nombre, String telefono, String email) {
    this.taller = taller;
    this.nombre = nombre;
    this.telefono = telefono;
    this.email = email;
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

  public String getTelefono() {
    return telefono;
  }

  public void setTelefono(String telefono) {
    this.telefono = telefono;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }
}
