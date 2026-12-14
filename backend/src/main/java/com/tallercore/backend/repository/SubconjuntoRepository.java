package com.tallercore.backend.repository;

import com.tallercore.backend.model.Subconjunto;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubconjuntoRepository extends JpaRepository<Subconjunto, UUID> {
  List<Subconjunto> findByModuloId(UUID moduloId);
}
