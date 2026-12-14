package com.tallercore.backend.repository;

import com.tallercore.backend.model.ModuloInsumo;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModuloInsumoRepository extends JpaRepository<ModuloInsumo, UUID> {
  List<ModuloInsumo> findByModuloId(UUID moduloId);
}
