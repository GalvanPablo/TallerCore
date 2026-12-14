package com.tallercore.backend.config;

import com.tallercore.backend.model.Categoria;
import com.tallercore.backend.model.Subcategoria;
import com.tallercore.backend.model.UnidadComercial;
import com.tallercore.backend.repository.CategoriaRepository;
import com.tallercore.backend.repository.SubcategoriaRepository;
import com.tallercore.backend.repository.UnidadComercialRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements CommandLineRunner {

  private final UnidadComercialRepository unidadComercialRepository;
  private final CategoriaRepository categoriaRepository;
  private final SubcategoriaRepository subcategoriaRepository;

  public DataInitializer(
      UnidadComercialRepository unidadComercialRepository,
      CategoriaRepository categoriaRepository,
      SubcategoriaRepository subcategoriaRepository) {
    this.unidadComercialRepository = unidadComercialRepository;
    this.categoriaRepository = categoriaRepository;
    this.subcategoriaRepository = subcategoriaRepository;
  }

  @Override
  @Transactional
  public void run(String... args) {
    cargarUnidadesComerciales();
    cargarCategoriasYSubcategorias();
  }

  private void cargarUnidadesComerciales() {
    crearUnidadSiNoExiste("Placa", "pl");
    crearUnidadSiNoExiste("Barra", "br");
    crearUnidadSiNoExiste("Rollo", "rl");
    crearUnidadSiNoExiste("Metro", "m");
    crearUnidadSiNoExiste("Unidad", "un");
    crearUnidadSiNoExiste("Caja", "cj");
    crearUnidadSiNoExiste("Litro", "L");
    crearUnidadSiNoExiste("Kilogramo", "kg");
  }

  private void crearUnidadSiNoExiste(String nombre, String simbolo) {
    if (!unidadComercialRepository.existsByNombreIgnoreCase(nombre)) {
      unidadComercialRepository.save(new UnidadComercial(nombre, simbolo));
    }
  }

  private void cargarCategoriasYSubcategorias() {
    // 1. Maderas y Derivados
    Categoria maderas = crearCategoriaSiNoExiste("MADERAS_Y_DERIVADOS", "Maderas y Derivados", 1);
    crearSubcategoriaSiNoExiste(maderas, "MELAMINA", "Melamina");
    crearSubcategoriaSiNoExiste(maderas, "TABLERO_CRUDO", "Tablero Crudo (MDF / Fenólico)");
    crearSubcategoriaSiNoExiste(maderas, "MADERA_MACIZA", "Madera Maciza");
    crearSubcategoriaSiNoExiste(maderas, "TAPACANTO", "Tapacanto");

    // 2. Metales y Perfiles
    Categoria metales = crearCategoriaSiNoExiste("METALES_Y_PERFILES", "Metales y Perfiles", 2);
    crearSubcategoriaSiNoExiste(metales, "CANO_ESTRUCTURAL", "Caño Estructural");
    crearSubcategoriaSiNoExiste(metales, "PLANCHUELA", "Planchuela");
    crearSubcategoriaSiNoExiste(metales, "PERFIL_ANGULO", "Perfil Ángulo");
    crearSubcategoriaSiNoExiste(metales, "PERFIL_T", "Perfil T");
    crearSubcategoriaSiNoExiste(metales, "CHAPA", "Chapa");
    crearSubcategoriaSiNoExiste(metales, "PERFIL_ALUMINIO", "Perfil de Aluminio");

    // 3. Herrajes y Accesorios
    Categoria herrajes =
        crearCategoriaSiNoExiste("HERRAJES_Y_ACCESORIOS", "Herrajes y Accesorios", 3);
    crearSubcategoriaSiNoExiste(herrajes, "MOVIMIENTO", "Apertura y Movimiento");
    crearSubcategoriaSiNoExiste(herrajes, "APOYO", "Apoyo y Soporte");
    crearSubcategoriaSiNoExiste(herrajes, "TERMINACION", "Terminación y Tiradores");

    // 4. Fijaciones y Ensamble
    Categoria fijaciones =
        crearCategoriaSiNoExiste("FIJACIONES_Y_ENSAMBLE", "Fijaciones y Ensamble", 4);
    crearSubcategoriaSiNoExiste(fijaciones, "TORNILLERIA", "Tornillería y Clavos");
    crearSubcategoriaSiNoExiste(fijaciones, "UNION_MECANICA", "Unión Mecánica (Minifix / Tarugos)");

    // 5. Adhesivos y Recubrimientos
    Categoria quimicos =
        crearCategoriaSiNoExiste("ADHESIVOS_Y_RECUBRIMIENTOS", "Adhesivos y Recubrimientos", 5);
    crearSubcategoriaSiNoExiste(quimicos, "ADHESIVO", "Adhesivos y Colas");
    crearSubcategoriaSiNoExiste(quimicos, "RECUBRIMIENTO", "Pinturas, Lacas y Acabados");
  }

  private Categoria crearCategoriaSiNoExiste(String codigo, String nombre, int orden) {
    return categoriaRepository
        .findByCodigo(codigo)
        .orElseGet(() -> categoriaRepository.save(new Categoria(codigo, nombre, orden)));
  }

  private void crearSubcategoriaSiNoExiste(Categoria categoria, String codigo, String nombre) {
    if (!subcategoriaRepository.existsByCodigo(codigo)) {
      subcategoriaRepository.save(new Subcategoria(categoria, codigo, nombre));
    }
  }
}
