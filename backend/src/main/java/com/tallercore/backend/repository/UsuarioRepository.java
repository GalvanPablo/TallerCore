package com.tallercore.backend.repository;

import com.tallercore.backend.model.Usuario;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {

  @Query("SELECT u FROM Usuario u JOIN FETCH u.taller WHERE u.googleSub = :googleSub")
  Optional<Usuario> findByGoogleSubWithTaller(String googleSub);

  Optional<Usuario> findByEmail(String email);
}
