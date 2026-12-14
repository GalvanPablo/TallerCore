package com.tallercore.backend.repository;

import com.tallercore.backend.model.PiezaUbicacion;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PiezaUbicacionRepository extends JpaRepository<PiezaUbicacion, UUID> {
  List<PiezaUbicacion> findByHojaCorteId(UUID hojaCorteId);
}
