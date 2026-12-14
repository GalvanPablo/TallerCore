package com.tallercore.backend.repository;

import com.tallercore.backend.model.PlanCorte;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanCorteRepository extends JpaRepository<PlanCorte, UUID> {
  List<PlanCorte> findByProyectoIdOrderByFechaGeneracionDesc(UUID proyectoId);
}
