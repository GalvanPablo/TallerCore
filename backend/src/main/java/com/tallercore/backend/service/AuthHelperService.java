package com.tallercore.backend.service;

import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.Usuario;
import com.tallercore.backend.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthHelperService {

  private final UsuarioRepository usuarioRepository;

  public AuthHelperService(UsuarioRepository usuarioRepository) {
    this.usuarioRepository = usuarioRepository;
  }

  public Usuario getUsuarioActual(OAuth2User principal) {
    if (principal == null) {
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Sesión no iniciada");
    }
    String email = principal.getAttribute("email");
    return usuarioRepository
        .findByEmail(email)
        .orElseThrow(
            () -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no registrado"));
  }

  public Taller getTallerActual(OAuth2User principal) {
    return getUsuarioActual(principal).getTaller();
  }
}
