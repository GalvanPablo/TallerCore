package com.tallercore.backend.repository;

import com.tallercore.backend.model.HojaCorte;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HojaCorteRepository extends JpaRepository<HojaCorte, UUID> {
  List<HojaCorte> findByPlanCorteIdOrderByNumeroHojaAsc(UUID planCorteId);
}
