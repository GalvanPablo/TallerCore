package com.tallercore.backend.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "usuarios")
public class Usuario {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(nullable = false, unique = true, length = 180)
  private String email;

  @Column(nullable = false, length = 120)
  private String nombre;

  @Column(name = "google_sub", nullable = false, unique = true, length = 100)
  private String googleSub;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "taller_id", nullable = false)
  private Taller taller;

  public Usuario() {}

  public Usuario(String email, String nombre, String googleSub, Taller taller) {
    this.email = email;
    this.nombre = nombre;
    this.googleSub = googleSub;
    this.taller = taller;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getGoogleSub() {
    return googleSub;
  }

  public void setGoogleSub(String googleSub) {
    this.googleSub = googleSub;
  }

  public Taller getTaller() {
    return taller;
  }

  public void setTaller(Taller taller) {
    this.taller = taller;
  }
}
