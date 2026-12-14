package com.tallercore.backend.repository;

import com.tallercore.backend.model.Direccion;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DireccionRepository extends JpaRepository<Direccion, UUID> {
  List<Direccion> findByClienteIdOrderByEsPrincipalDesc(UUID clienteId);
}
