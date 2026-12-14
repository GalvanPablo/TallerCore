package com.tallercore.backend.repository;

import com.tallercore.backend.model.Pieza;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PiezaRepository extends JpaRepository<Pieza, UUID> {
  List<Pieza> findBySubconjuntoId(UUID subconjuntoId);

  List<Pieza> findBySubconjuntoModuloProyectoId(UUID proyectoId);
}
