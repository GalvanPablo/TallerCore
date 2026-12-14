package com.tallercore.backend.repository;

import com.tallercore.backend.model.PiezaTapacanto;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PiezaTapacantoRepository extends JpaRepository<PiezaTapacanto, UUID> {
  List<PiezaTapacanto> findByPiezaId(UUID piezaId);
}
