package com.tallercore.backend.repository;

import com.tallercore.backend.model.Cliente;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, UUID> {
  List<Cliente> findByTallerIdOrderByNombreAsc(UUID tallerId);

  Optional<Cliente> findByIdAndTallerId(UUID id, UUID tallerId);
}
