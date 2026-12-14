package com.tallercore.backend.model.insumo;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import jakarta.persistence.*;

@Entity
@Table(name = "perfiles_aluminio")
@PrimaryKeyJoinColumn(name = "id")
public class PerfilAluminio extends Insumo {

  @Column(name = "codigo_perfil", nullable = false, length = 50)
  private String codigoPerfil;

  @Column(name = "largo_barra_mm", nullable = false)
  private Integer largoBarraMm;

  @Column(nullable = false, length = 100)
  private String terminacion;

  public PerfilAluminio() {}

  public PerfilAluminio(
      Taller taller,
      UnidadComercial unidadComercial,
      Categoria categoria,
      Subcategoria subcategoria,
      String sku,
      String nombre,
      String codigoPerfil,
      Integer largoBarraMm,
      String terminacion) {
    super(taller, unidadComercial, categoria, subcategoria, sku, nombre);
    this.codigoPerfil = codigoPerfil;
    this.largoBarraMm = largoBarraMm;
    this.terminacion = terminacion;
  }

  public String getCodigoPerfil() {
    return codigoPerfil;
  }

  public void setCodigoPerfil(String codigoPerfil) {
    this.codigoPerfil = codigoPerfil;
  }

  public Integer getLargoBarraMm() {
    return largoBarraMm;
  }

  public void setLargoBarraMm(Integer largoBarraMm) {
    this.largoBarraMm = largoBarraMm;
  }

  public String getTerminacion() {
    return terminacion;
  }

  public void setTerminacion(String terminacion) {
    this.terminacion = terminacion;
  }
}
