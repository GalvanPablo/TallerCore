package com.tallercore.backend.repository;

import com.tallercore.backend.model.Categoria;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, UUID> {
  List<Categoria> findAllByOrderByOrdenAsc();

  Optional<Categoria> findByCodigo(String codigo);

  boolean existsByCodigo(String codigo);
}
