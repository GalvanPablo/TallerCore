package com.tallercore.backend.repository;

import com.tallercore.backend.model.UnidadComercial;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UnidadComercialRepository extends JpaRepository<UnidadComercial, UUID> {
  Optional<UnidadComercial> findByNombreIgnoreCase(String nombre);

  boolean existsByNombreIgnoreCase(String nombre);
}
