package com.tallercore.backend.repository.insumo;

import com.tallercore.backend.model.insumo.Insumo;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface InsumoBaseRepository<T extends Insumo> extends JpaRepository<T, UUID> {
  List<T> findByTallerIdOrderByNombreAsc(UUID tallerId);

  List<T> findByTallerIdAndCategoriaIdOrderByNombreAsc(UUID tallerId, UUID categoriaId);

  List<T> findByTallerIdAndSubcategoriaIdOrderByNombreAsc(UUID tallerId, UUID subcategoriaId);

  Optional<T> findByIdAndTallerId(UUID id, UUID tallerId);
}
