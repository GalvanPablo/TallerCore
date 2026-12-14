package com.tallercore.backend.repository;

import com.tallercore.backend.model.ProyectoCliente;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProyectoClienteRepository extends JpaRepository<ProyectoCliente, UUID> {
  List<ProyectoCliente> findByProyectoId(UUID proyectoId);

  List<ProyectoCliente> findByClienteId(UUID clienteId);
}
