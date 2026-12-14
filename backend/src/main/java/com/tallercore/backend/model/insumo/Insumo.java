package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "insumos")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Insumo {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "taller_id", nullable = false)
  private Taller taller;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "unidad_comercial_id", nullable = false)
  private UnidadComercial unidadComercial;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "categoria_id", nullable = false)
  private Categoria categoria;

  // Relación opcional para filtrar subtipos dentro de una categoría
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "subcategoria_id")
  private Subcategoria subcategoria;

  @Column(length = 50)
  private String sku;

  @Column(nullable = false, length = 150)
  private String nombre;

  protected Insumo() {}

  protected Insumo(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre) {
    this.taller = taller;
    this.unidadComercial = unidadComercial;
    this.categoria = categoria;
    this.subcategoria = subcategoria;
    this.sku = sku;
    this.nombre = nombre;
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

  public UnidadComercial getUnidadComercial() {
    return unidadComercial;
  }

  public void setUnidadComercial(UnidadComercial unidadComercial) {
    this.unidadComercial = unidadComercial;
  }

  public Categoria getCategoria() {
    return categoria;
  }

  public void setCategoria(Categoria categoria) {
    this.categoria = categoria;
  }

  public Subcategoria getSubcategoria() {
    return subcategoria;
  }

  public void setSubcategoria(Subcategoria subcategoria) {
    this.subcategoria = subcategoria;
  }

  public String getSku() {
    return sku;
  }

  public void setSku(String sku) {
    this.sku = sku;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }
}
