package com.tallercore.backend.repository.insumo;

import com.tallercore.backend.model.insumo.Insumo;
import java.util.List;
import java.util.UUID;

public interface InsumoRepository extends InsumoBaseRepository<Insumo> {
  List<Insumo> findByTallerIdAndNombreContainingIgnoreCaseOrderByNombreAsc(
      UUID tallerId, String nombre);
}
