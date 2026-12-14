package com.tallercore.backend.repository;

import com.tallercore.backend.model.Subcategoria;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubcategoriaRepository extends JpaRepository<Subcategoria, UUID> {
  List<Subcategoria> findByCategoriaIdOrderByNombreAsc(UUID categoriaId);

  Optional<Subcategoria> findByCodigo(String codigo);

  boolean existsByCodigo(String codigo);
}
