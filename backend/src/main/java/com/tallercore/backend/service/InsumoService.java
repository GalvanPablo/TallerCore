package com.tallercore.backend.service;

import com.tallercore.backend.dto.insumo.InsumoInputs.*;
import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.UnidadComercial;
import com.tallercore.backend.model.insumo.*;
import com.tallercore.backend.repository.CategoriaRepository;
import com.tallercore.backend.repository.SubcategoriaRepository;
import com.tallercore.backend.repository.UnidadComercialRepository;
import com.tallercore.backend.repository.insumo.InsumoRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class InsumoService {

  private final InsumoRepository insumoRepository;
  private final CategoriaRepository categoriaRepository;
  private final SubcategoriaRepository subcategoriaRepository;
  private final UnidadComercialRepository unidadComercialRepository;

  public InsumoService(
      InsumoRepository insumoRepository,
      CategoriaRepository categoriaRepository,
      SubcategoriaRepository subcategoriaRepository,
      UnidadComercialRepository unidadComercialRepository) {
    this.insumoRepository = insumoRepository;
    this.categoriaRepository = categoriaRepository;
    this.subcategoriaRepository = subcategoriaRepository;
    this.unidadComercialRepository = unidadComercialRepository;
  }

  @Transactional(readOnly = true)
  public List<Insumo> listarInsumos(
      UUID tallerId, UUID categoriaId, UUID subcategoriaId, String query) {
    List<Insumo> lista;

    if (subcategoriaId != null) {
      lista =
          insumoRepository.findByTallerIdAndSubcategoriaIdOrderByNombreAsc(
              tallerId, subcategoriaId);
    } else if (categoriaId != null) {
      lista = insumoRepository.findByTallerIdAndCategoriaIdOrderByNombreAsc(tallerId, categoriaId);
    } else {
      lista = insumoRepository.findByTallerIdOrderByNombreAsc(tallerId);
    }

    if (query != null && !query.isBlank()) {
      String qLower = query.trim().toLowerCase();
      lista =
          lista.stream()
              .filter(i ->
                  i.getNombre().toLowerCase().contains(qLower)
                      || (i.getSku() != null && i.getSku().toLowerCase().contains(qLower)))
              .toList();
    }

    return lista;
  }

  private void aplicarCamposBase(Insumo insumo, Taller taller, BaseInput base) {
    UnidadComercial unidad =
        unidadComercialRepository
            .findById(base.unidadComercialId())
            .orElseThrow(() ->
                new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unidad comercial inválida"));
    Categoria categoria =
        categoriaRepository
            .findById(base.categoriaId())
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoría inválida"));

    Subcategoria subcategoria = null;
    if (base.subcategoriaId() != null) {
      subcategoria =
          subcategoriaRepository
              .findById(base.subcategoriaId())
              .orElseThrow(() ->
                  new ResponseStatusException(HttpStatus.BAD_REQUEST, "Subcategoría inválida"));
      if (!subcategoria.getCategoria().getId().equals(categoria.getId())) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST, "La subcategoría no pertenece a la categoría");
      }
    }

    insumo.setTaller(taller);
    insumo.setUnidadComercial(unidad);
    insumo.setCategoria(categoria);
    insumo.setSubcategoria(subcategoria);
    insumo.setSku(base.sku());
    insumo.setNombre(base.nombre());
  }

  private <T extends Insumo> T buscarInsumoTipado(UUID tallerId, UUID id, Class<T> tipo) {
    Insumo insumo =
        insumoRepository
            .findByIdAndTallerId(id, tallerId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Insumo no encontrado"));
    if (!tipo.isInstance(insumo)) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El tipo de insumo no coincide");
    }
    return tipo.cast(insumo);
  }

  // === 1. TABLERO ===
  @Transactional
  public Tablero crearTablero(Taller taller, TableroInput input) {
    return guardarTablero(new Tablero(), taller, input);
  }

  @Transactional
  public Tablero actualizarTablero(Taller taller, UUID id, TableroInput input) {
    Tablero t = buscarInsumoTipado(taller.getId(), id, Tablero.class);
    return guardarTablero(t, taller, input);
  }

  private Tablero guardarTablero(Tablero t, Taller taller, TableroInput input) {
    aplicarCamposBase(t, taller, input.base());
    t.setLargoMm(input.largoMm());
    t.setAnchoMm(input.anchoMm());
    t.setEspesorMm(input.espesorMm());
    t.setMaterialBase(input.materialBase());
    t.setColorAcabado(input.colorAcabado());
    t.setTieneVeta(Boolean.TRUE.equals(input.tieneVeta()));
    return insumoRepository.save(t);
  }

  // === 2. MADERA MACIZA ===
  @Transactional
  public MaderaMaciza crearMaderaMaciza(Taller taller, MaderaMacizaInput input) {
    return guardarMaderaMaciza(new MaderaMaciza(), taller, input);
  }

  @Transactional
  public MaderaMaciza actualizarMaderaMaciza(Taller taller, UUID id, MaderaMacizaInput input) {
    MaderaMaciza m = buscarInsumoTipado(taller.getId(), id, MaderaMaciza.class);
    return guardarMaderaMaciza(m, taller, input);
  }

  private MaderaMaciza guardarMaderaMaciza(MaderaMaciza m, Taller taller, MaderaMacizaInput input) {
    aplicarCamposBase(m, taller, input.base());
    m.setLargoMm(input.largoMm());
    m.setAnchoMm(input.anchoMm());
    m.setEspesorMm(input.espesorMm());
    m.setEspecie(input.especie());
    m.setCepillada(Boolean.TRUE.equals(input.cepillada()));
    return insumoRepository.save(m);
  }

  // === 3. TAPACANTO ===
  @Transactional
  public Tapacanto crearTapacanto(Taller taller, TapacantoInput input) {
    return guardarTapacanto(new Tapacanto(), taller, input);
  }

  @Transactional
  public Tapacanto actualizarTapacanto(Taller taller, UUID id, TapacantoInput input) {
    Tapacanto tc = buscarInsumoTipado(taller.getId(), id, Tapacanto.class);
    return guardarTapacanto(tc, taller, input);
  }

  private Tapacanto guardarTapacanto(Tapacanto tc, Taller taller, TapacantoInput input) {
    aplicarCamposBase(tc, taller, input.base());
    tc.setAnchoMm(input.anchoMm());
    tc.setEspesorMm(input.espesorMm());
    tc.setMaterial(input.material());
    tc.setColorAcabado(input.colorAcabado());
    tc.setPreencolado(Boolean.TRUE.equals(input.preencolado()));
    return insumoRepository.save(tc);
  }

  // === 4. CAÑO ESTRUCTURAL ===
  @Transactional
  public CanoEstructural crearCanoEstructural(Taller taller, CanoEstructuralInput input) {
    return guardarCanoEstructural(new CanoEstructural(), taller, input);
  }

  @Transactional
  public CanoEstructural actualizarCanoEstructural(
      Taller taller, UUID id, CanoEstructuralInput input) {
    CanoEstructural c = buscarInsumoTipado(taller.getId(), id, CanoEstructural.class);
    return guardarCanoEstructural(c, taller, input);
  }

  private CanoEstructural guardarCanoEstructural(
      CanoEstructural c, Taller taller, CanoEstructuralInput input) {
    aplicarCamposBase(c, taller, input.base());
    c.setLadoAMm(input.ladoAMm());
    c.setLadoBMm(input.ladoBMm());
    c.setEspesorMm(input.espesorMm());
    c.setLargoBarraMm(input.largoBarraMm());
    return insumoRepository.save(c);
  }

  // === 5. PLANCHUELA ===
  @Transactional
  public Planchuela crearPlanchuela(Taller taller, PlanchuelaInput input) {
    return guardarPlanchuela(new Planchuela(), taller, input);
  }

  @Transactional
  public Planchuela actualizarPlanchuela(Taller taller, UUID id, PlanchuelaInput input) {
    Planchuela p = buscarInsumoTipado(taller.getId(), id, Planchuela.class);
    return guardarPlanchuela(p, taller, input);
  }

  private Planchuela guardarPlanchuela(Planchuela p, Taller taller, PlanchuelaInput input) {
    aplicarCamposBase(p, taller, input.base());
    p.setAnchoMm(input.anchoMm());
    p.setEspesorMm(input.espesorMm());
    p.setLargoBarraMm(input.largoBarraMm());
    return insumoRepository.save(p);
  }

  // === 6. PERFIL ÁNGULO ===
  @Transactional
  public PerfilAngulo crearPerfilAngulo(Taller taller, PerfilAnguloInput input) {
    return guardarPerfilAngulo(new PerfilAngulo(), taller, input);
  }

  @Transactional
  public PerfilAngulo actualizarPerfilAngulo(Taller taller, UUID id, PerfilAnguloInput input) {
    PerfilAngulo pa = buscarInsumoTipado(taller.getId(), id, PerfilAngulo.class);
    return guardarPerfilAngulo(pa, taller, input);
  }

  private PerfilAngulo guardarPerfilAngulo(
      PerfilAngulo pa, Taller taller, PerfilAnguloInput input) {
    aplicarCamposBase(pa, taller, input.base());
    pa.setAlaAMm(input.alaAMm());
    pa.setAlaBMm(input.alaBMm());
    pa.setEspesorMm(input.espesorMm());
    pa.setLargoBarraMm(input.largoBarraMm());
    return insumoRepository.save(pa);
  }

  // === 7. PERFIL T ===
  @Transactional
  public PerfilT crearPerfilT(Taller taller, PerfilTInput input) {
    return guardarPerfilT(new PerfilT(), taller, input);
  }

  @Transactional
  public PerfilT actualizarPerfilT(Taller taller, UUID id, PerfilTInput input) {
    PerfilT pt = buscarInsumoTipado(taller.getId(), id, PerfilT.class);
    return guardarPerfilT(pt, taller, input);
  }

  private PerfilT guardarPerfilT(PerfilT pt, Taller taller, PerfilTInput input) {
    aplicarCamposBase(pt, taller, input.base());
    pt.setAlaMm(input.alaMm());
    pt.setAlmaMm(input.almaMm());
    pt.setEspesorMm(input.espesorMm());
    pt.setLargoBarraMm(input.largoBarraMm());
    return insumoRepository.save(pt);
  }

  // === 8. CHAPA ===
  @Transactional
  public Chapa crearChapa(Taller taller, ChapaInput input) {
    return guardarChapa(new Chapa(), taller, input);
  }

  @Transactional
  public Chapa actualizarChapa(Taller taller, UUID id, ChapaInput input) {
    Chapa ch = buscarInsumoTipado(taller.getId(), id, Chapa.class);
    return guardarChapa(ch, taller, input);
  }

  private Chapa guardarChapa(Chapa ch, Taller taller, ChapaInput input) {
    aplicarCamposBase(ch, taller, input.base());
    ch.setLargoMm(input.largoMm());
    ch.setAnchoMm(input.anchoMm());
    ch.setEspesorMm(input.espesorMm());
    ch.setTipoMaterial(input.tipoMaterial());
    return insumoRepository.save(ch);
  }

  // === 9. PERFIL ALUMINIO ===
  @Transactional
  public PerfilAluminio crearPerfilAluminio(Taller taller, PerfilAluminioInput input) {
    return guardarPerfilAluminio(new PerfilAluminio(), taller, input);
  }

  @Transactional
  public PerfilAluminio actualizarPerfilAluminio(
      Taller taller, UUID id, PerfilAluminioInput input) {
    PerfilAluminio al = buscarInsumoTipado(taller.getId(), id, PerfilAluminio.class);
    return guardarPerfilAluminio(al, taller, input);
  }

  private PerfilAluminio guardarPerfilAluminio(
      PerfilAluminio al, Taller taller, PerfilAluminioInput input) {
    aplicarCamposBase(al, taller, input.base());
    al.setCodigoPerfil(input.codigoPerfil());
    al.setLargoBarraMm(input.largoBarraMm());
    al.setTerminacion(input.terminacion());
    return insumoRepository.save(al);
  }

  // === 10. HERRAJE ===
  @Transactional
  public Herraje crearHerraje(Taller taller, HerrajeInput input) {
    return guardarHerraje(new Herraje(), taller, input);
  }

  @Transactional
  public Herraje actualizarHerraje(Taller taller, UUID id, HerrajeInput input) {
    Herraje h = buscarInsumoTipado(taller.getId(), id, Herraje.class);
    return guardarHerraje(h, taller, input);
  }

  private Herraje guardarHerraje(Herraje h, Taller taller, HerrajeInput input) {
    aplicarCamposBase(h, taller, input.base());
    h.setMarca(input.marca());
    h.setModelo(input.modelo());
    h.setTerminacion(input.terminacion());
    return insumoRepository.save(h);
  }

  // === 11. FIJACIÓN ===
  @Transactional
  public Fijacion crearFijacion(Taller taller, FijacionInput input) {
    return guardarFijacion(new Fijacion(), taller, input);
  }

  @Transactional
  public Fijacion actualizarFijacion(Taller taller, UUID id, FijacionInput input) {
    Fijacion f = buscarInsumoTipado(taller.getId(), id, Fijacion.class);
    return guardarFijacion(f, taller, input);
  }

  private Fijacion guardarFijacion(Fijacion f, Taller taller, FijacionInput input) {
    aplicarCamposBase(f, taller, input.base());
    f.setDiametroMm(input.diametroMm());
    f.setLargoMm(input.largoMm());
    f.setMaterial(input.material());
    return insumoRepository.save(f);
  }

  // === 12. QUÍMICO / ACABADO ===
  @Transactional
  public QuimicoAcabado crearQuimicoAcabado(Taller taller, QuimicoAcabadoInput input) {
    return guardarQuimicoAcabado(new QuimicoAcabado(), taller, input);
  }

  @Transactional
  public QuimicoAcabado actualizarQuimicoAcabado(
      Taller taller, UUID id, QuimicoAcabadoInput input) {
    QuimicoAcabado q = buscarInsumoTipado(taller.getId(), id, QuimicoAcabado.class);
    return guardarQuimicoAcabado(q, taller, input);
  }

  private QuimicoAcabado guardarQuimicoAcabado(
      QuimicoAcabado q, Taller taller, QuimicoAcabadoInput input) {
    aplicarCamposBase(q, taller, input.base());
    q.setContenidoNeto(input.contenidoNeto());
    q.setBase(input.baseQuimica());
    q.setColor(input.color());
    return insumoRepository.save(q);
  }

  @Transactional
  public void eliminarInsumo(UUID tallerId, UUID insumoId) {
    Insumo insumo =
        insumoRepository
            .findByIdAndTallerId(insumoId, tallerId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Insumo no encontrado"));
    insumoRepository.delete(insumo);
  }
}
