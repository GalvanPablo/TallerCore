package com.tallercore.backend.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "direcciones")
public class Direccion {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "cliente_id", nullable = false)
  private Cliente cliente;

  @Column(length = 50)
  private String etiqueta;

  @Column(name = "calle_altura", nullable = false, length = 150)
  private String calleAltura;

  @Column(nullable = false, length = 100)
  private String localidad;

  @Column(length = 100)
  private String provincia;

  @Column(name = "codigo_postal", length = 20)
  private String codigoPostal;

  @Column(length = 255)
  private String referencias;

  @Column(name = "es_principal", nullable = false)
  private Boolean esPrincipal;

  public Direccion() {}

  public Direccion(
      Cliente cliente,
      String etiqueta,
      String calleAltura,
      String localidad,
      String provincia,
      String codigoPostal,
      String referencias,
      Boolean esPrincipal) {
    this.cliente = cliente;
    this.etiqueta = etiqueta;
    this.calleAltura = calleAltura;
    this.localidad = localidad;
    this.provincia = provincia;
    this.codigoPostal = codigoPostal;
    this.referencias = referencias;
    this.esPrincipal = esPrincipal;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public Cliente getCliente() {
    return cliente;
  }

  public void setCliente(Cliente cliente) {
    this.cliente = cliente;
  }

  public String getEtiqueta() {
    return etiqueta;
  }

  public void setEtiqueta(String etiqueta) {
    this.etiqueta = etiqueta;
  }

  public String getCalleAltura() {
    return calleAltura;
  }

  public void setCalleAltura(String calleAltura) {
    this.calleAltura = calleAltura;
  }

  public String getLocalidad() {
    return localidad;
  }

  public void setLocalidad(String localidad) {
    this.localidad = localidad;
  }

  public String getProvincia() {
    return provincia;
  }

  public void setProvincia(String provincia) {
    this.provincia = provincia;
  }

  public String getCodigoPostal() {
    return codigoPostal;
  }

  public void setCodigoPostal(String codigoPostal) {
    this.codigoPostal = codigoPostal;
  }

  public String getReferencias() {
    return referencias;
  }

  public void setReferencias(String referencias) {
    this.referencias = referencias;
  }

  public Boolean getEsPrincipal() {
    return esPrincipal;
  }

  public void setEsPrincipal(Boolean esPrincipal) {
    this.esPrincipal = esPrincipal;
  }
}
