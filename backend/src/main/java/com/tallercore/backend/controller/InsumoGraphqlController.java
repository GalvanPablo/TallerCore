package com.tallercore.backend.controller;

import com.tallercore.backend.dto.insumo.InsumoInputs.*;
import com.tallercore.backend.model.*;
import com.tallercore.backend.model.insumo.*;
import com.tallercore.backend.repository.*;
import com.tallercore.backend.service.AuthHelperService;
import com.tallercore.backend.service.InsumoService;
import java.util.List;
import java.util.UUID;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;

@Controller
public class InsumoGraphqlController {

  private final InsumoService insumoService;
  private final AuthHelperService authHelperService;
  private final UnidadComercialRepository unidadComercialRepository;
  private final CategoriaRepository categoriaRepository;
  private final SubcategoriaRepository subcategoriaRepository;

  public InsumoGraphqlController(
      InsumoService insumoService,
      AuthHelperService authHelperService,
      UnidadComercialRepository unidadComercialRepository,
      CategoriaRepository categoriaRepository,
      SubcategoriaRepository subcategoriaRepository) {
    this.insumoService = insumoService;
    this.authHelperService = authHelperService;
    this.unidadComercialRepository = unidadComercialRepository;
    this.categoriaRepository = categoriaRepository;
    this.subcategoriaRepository = subcategoriaRepository;
  }

  @QueryMapping
  public List<UnidadComercial> unidadesComerciales(@AuthenticationPrincipal OAuth2User principal) {
    authHelperService.getUsuarioActual(principal);
    return unidadComercialRepository.findAll();
  }

  @QueryMapping
  public List<Categoria> categorias(@AuthenticationPrincipal OAuth2User principal) {
    authHelperService.getUsuarioActual(principal);
    return categoriaRepository.findAllByOrderByOrdenAsc();
  }

  @SchemaMapping(typeName = "Categoria", field = "subcategorias")
  public List<Subcategoria> subcategorias(Categoria categoria) {
    return subcategoriaRepository.findByCategoriaIdOrderByNombreAsc(categoria.getId());
  }

  @QueryMapping
  public List<Insumo> insumos(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID categoriaId,
      @Argument UUID subcategoriaId,
      @Argument String q) {
    Taller taller = authHelperService.getTallerActual(principal);
    return insumoService.listarInsumos(taller.getId(), categoriaId, subcategoriaId, q);
  }

  // === 1. TABLERO ===
  @MutationMapping
  public Tablero crearTablero(
      @AuthenticationPrincipal OAuth2User principal, @Argument TableroInput input) {
    return insumoService.crearTablero(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public Tablero actualizarTablero(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument TableroInput input) {
    return insumoService.actualizarTablero(authHelperService.getTallerActual(principal), id, input);
  }

  // === 2. MADERA MACIZA ===
  @MutationMapping
  public MaderaMaciza crearMaderaMaciza(
      @AuthenticationPrincipal OAuth2User principal, @Argument MaderaMacizaInput input) {
    return insumoService.crearMaderaMaciza(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public MaderaMaciza actualizarMaderaMaciza(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument MaderaMacizaInput input) {
    return insumoService.actualizarMaderaMaciza(
        authHelperService.getTallerActual(principal), id, input);
  }

  // === 3. TAPACANTO ===
  @MutationMapping
  public Tapacanto crearTapacanto(
      @AuthenticationPrincipal OAuth2User principal, @Argument TapacantoInput input) {
    return insumoService.crearTapacanto(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public Tapacanto actualizarTapacanto(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument TapacantoInput input) {
    return insumoService.actualizarTapacanto(
        authHelperService.getTallerActual(principal), id, input);
  }

  // === 4. CAÑO ESTRUCTURAL ===
  @MutationMapping
  public CanoEstructural crearCanoEstructural(
      @AuthenticationPrincipal OAuth2User principal, @Argument CanoEstructuralInput input) {
    return insumoService.crearCanoEstructural(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public CanoEstructural actualizarCanoEstructural(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument CanoEstructuralInput input) {
    return insumoService.actualizarCanoEstructural(
        authHelperService.getTallerActual(principal), id, input);
  }

  // === 5. PLANCHUELA ===
  @MutationMapping
  public Planchuela crearPlanchuela(
      @AuthenticationPrincipal OAuth2User principal, @Argument PlanchuelaInput input) {
    return insumoService.crearPlanchuela(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public Planchuela actualizarPlanchuela(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument PlanchuelaInput input) {
    return insumoService.actualizarPlanchuela(
        authHelperService.getTallerActual(principal), id, input);
  }

  // === 6. PERFIL ÁNGULO ===
  @MutationMapping
  public PerfilAngulo crearPerfilAngulo(
      @AuthenticationPrincipal OAuth2User principal, @Argument PerfilAnguloInput input) {
    return insumoService.crearPerfilAngulo(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public PerfilAngulo actualizarPerfilAngulo(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument PerfilAnguloInput input) {
    return insumoService.actualizarPerfilAngulo(
        authHelperService.getTallerActual(principal), id, input);
  }

  // === 7. PERFIL T ===
  @MutationMapping
  public PerfilT crearPerfilT(
      @AuthenticationPrincipal OAuth2User principal, @Argument PerfilTInput input) {
    return insumoService.crearPerfilT(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public PerfilT actualizarPerfilT(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument PerfilTInput input) {
    return insumoService.actualizarPerfilT(authHelperService.getTallerActual(principal), id, input);
  }

  // === 8. CHAPA ===
  @MutationMapping
  public Chapa crearChapa(
      @AuthenticationPrincipal OAuth2User principal, @Argument ChapaInput input) {
    return insumoService.crearChapa(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public Chapa actualizarChapa(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument ChapaInput input) {
    return insumoService.actualizarChapa(authHelperService.getTallerActual(principal), id, input);
  }

  // === 9. PERFIL ALUMINIO ===
  @MutationMapping
  public PerfilAluminio crearPerfilAluminio(
      @AuthenticationPrincipal OAuth2User principal, @Argument PerfilAluminioInput input) {
    return insumoService.crearPerfilAluminio(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public PerfilAluminio actualizarPerfilAluminio(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument PerfilAluminioInput input) {
    return insumoService.actualizarPerfilAluminio(
        authHelperService.getTallerActual(principal), id, input);
  }

  // === 10. HERRAJE ===
  @MutationMapping
  public Herraje crearHerraje(
      @AuthenticationPrincipal OAuth2User principal, @Argument HerrajeInput input) {
    return insumoService.crearHerraje(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public Herraje actualizarHerraje(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument HerrajeInput input) {
    return insumoService.actualizarHerraje(authHelperService.getTallerActual(principal), id, input);
  }

  // === 11. FIJACIÓN ===
  @MutationMapping
  public Fijacion crearFijacion(
      @AuthenticationPrincipal OAuth2User principal, @Argument FijacionInput input) {
    return insumoService.crearFijacion(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public Fijacion actualizarFijacion(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument FijacionInput input) {
    return insumoService.actualizarFijacion(
        authHelperService.getTallerActual(principal), id, input);
  }

  // === 12. QUÍMICO / ACABADO ===
  @MutationMapping
  public QuimicoAcabado crearQuimicoAcabado(
      @AuthenticationPrincipal OAuth2User principal, @Argument QuimicoAcabadoInput input) {
    return insumoService.crearQuimicoAcabado(authHelperService.getTallerActual(principal), input);
  }

  @MutationMapping
  public QuimicoAcabado actualizarQuimicoAcabado(
      @AuthenticationPrincipal OAuth2User principal,
      @Argument UUID id,
      @Argument QuimicoAcabadoInput input) {
    return insumoService.actualizarQuimicoAcabado(
        authHelperService.getTallerActual(principal), id, input);
  }

  @MutationMapping
  public Boolean eliminarInsumo(@AuthenticationPrincipal OAuth2User principal, @Argument UUID id) {
    insumoService.eliminarInsumo(authHelperService.getTallerActual(principal).getId(), id);
    return true;
  }
}
