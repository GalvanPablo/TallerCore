package com.tallercore.backend.dto.insumo;

import java.math.BigDecimal;
import java.util.UUID;

public final class InsumoInputs {

  private InsumoInputs() {}

  public record BaseInput(
      UUID unidadComercialId, UUID categoriaId, UUID subcategoriaId, String sku, String nombre) {}

  // --- Rama 1: Maderas y Derivados ---
  public record TableroInput(
      BaseInput base,
      Integer largoMm,
      Integer anchoMm,
      BigDecimal espesorMm,
      String materialBase,
      String colorAcabado,
      Boolean tieneVeta) {}

  public record MaderaMacizaInput(
      BaseInput base,
      Integer largoMm,
      Integer anchoMm,
      Integer espesorMm,
      String especie,
      Boolean cepillada) {}

  public record TapacantoInput(
      BaseInput base,
      BigDecimal anchoMm,
      BigDecimal espesorMm,
      String material,
      String colorAcabado,
      Boolean preencolado) {}

  // --- Rama 2: Metales y Perfiles ---
  public record CanoEstructuralInput(
      BaseInput base,
      BigDecimal ladoAMm,
      BigDecimal ladoBMm,
      BigDecimal espesorMm,
      Integer largoBarraMm) {}

  public record PlanchuelaInput(
      BaseInput base, BigDecimal anchoMm, BigDecimal espesorMm, Integer largoBarraMm) {}

  public record PerfilAnguloInput(
      BaseInput base,
      BigDecimal alaAMm,
      BigDecimal alaBMm,
      BigDecimal espesorMm,
      Integer largoBarraMm) {}

  public record PerfilTInput(
      BaseInput base,
      BigDecimal alaMm,
      BigDecimal almaMm,
      BigDecimal espesorMm,
      Integer largoBarraMm) {}

  public record ChapaInput(
      BaseInput base,
      BigDecimal largoMm,
      BigDecimal anchoMm,
      BigDecimal espesorMm,
      String tipoMaterial) {}

  public record PerfilAluminioInput(
      BaseInput base, String codigoPerfil, Integer largoBarraMm, String terminacion) {}

  // --- Ramas 3, 4 y 5: Herrajes, Fijaciones y Químicos ---
  public record HerrajeInput(BaseInput base, String marca, String modelo, String terminacion) {}

  public record FijacionInput(
      BaseInput base, BigDecimal diametroMm, BigDecimal largoMm, String material) {}

  public record QuimicoAcabadoInput(
      BaseInput base, BigDecimal contenidoNeto, String baseQuimica, String color) {}
}
