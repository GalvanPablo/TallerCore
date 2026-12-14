package com.tallercore.backend.repository;

import com.tallercore.backend.model.Proyecto;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProyectoRepository extends JpaRepository<Proyecto, UUID> {
  List<Proyecto> findByTallerIdOrderByFechaInicioDesc(UUID tallerId);

  Optional<Proyecto> findByIdAndTallerId(UUID id, UUID tallerId);
}
