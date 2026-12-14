package com.tallercore.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "proyectos_clientes")
public class ProyectoCliente {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "proyecto_id", nullable = false)
  private Proyecto proyecto;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "cliente_id", nullable = false)
  private Cliente cliente;

  @Column(length = 150)
  private String titulo;

  @Column(columnDefinition = "TEXT")
  private String nota;

  // Copia histórica del destino de entrega al momento de crear el vínculo
  @Column(name = "direccion_entrega", length = 255)
  private String direccionEntrega;

  @Column(name = "fecha_entrega_estimada")
  private LocalDate fechaEntregaEstimada;

  @Column(name = "fecha_entrega")
  private LocalDate fechaEntrega;

  public ProyectoCliente() {}

  public ProyectoCliente(
      Proyecto proyecto,
      Cliente cliente,
      String titulo,
      String nota,
      String direccionEntrega,
      LocalDate fechaEntrega) {
    this.proyecto = proyecto;
    this.cliente = cliente;
    this.titulo = titulo;
    this.nota = nota;
    this.direccionEntrega = direccionEntrega;
    this.fechaEntrega = fechaEntrega;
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

  public Cliente getCliente() {
    return cliente;
  }

  public void setCliente(Cliente cliente) {
    this.cliente = cliente;
  }

  public String getTitulo() {
    return titulo;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public String getNota() {
    return nota;
  }

  public void setNota(String nota) {
    this.nota = nota;
  }

  public String getDireccionEntrega() {
    return direccionEntrega;
  }

  public void setDireccionEntrega(String direccionEntrega) {
    this.direccionEntrega = direccionEntrega;
  }

  public LocalDate getFechaEntrega() {
    return fechaEntrega;
  }

  public void setFechaEntrega(LocalDate fechaEntrega) {
    this.fechaEntrega = fechaEntrega;
  }
}
