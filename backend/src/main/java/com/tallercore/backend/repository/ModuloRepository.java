package com.tallercore.backend.repository;

import com.tallercore.backend.model.Modulo;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModuloRepository extends JpaRepository<Modulo, UUID> {
  List<Modulo> findByProyectoId(UUID proyectoId);
}
