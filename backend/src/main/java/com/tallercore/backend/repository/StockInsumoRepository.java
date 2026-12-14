package com.tallercore.backend.repository;

import com.tallercore.backend.model.StockInsumo;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockInsumoRepository extends JpaRepository<StockInsumo, UUID> {
  List<StockInsumo> findByTallerId(UUID tallerId);

  // Ordena priorizando los recortes sobrantes (esRecorte = true) para el optimizador de corte
  List<StockInsumo> findByTallerIdAndInsumoIdOrderByEsRecorteDesc(UUID tallerId, UUID insumoId);

  Optional<StockInsumo> findByIdAndTallerId(UUID id, UUID tallerId);
}
