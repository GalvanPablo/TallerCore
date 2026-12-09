package com.tallercore.backend.controller;

import com.tallercore.backend.model.Usuario;
import com.tallercore.backend.repository.UsuarioRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final UsuarioRepository usuarioRepository;

  public AuthController(UsuarioRepository usuarioRepository) {
    this.usuarioRepository = usuarioRepository;
  }

  // DTO inmutable para responder solo lo necesario (OWASP: evitar exposiciónF
  // excesiva de datos)
  public record UserInfoResponse(
      String id, String email, String name, String picture, String tallerId, String tallerNombre) {}

  @GetMapping("/me")
  public UserInfoResponse getCurrentUser(@AuthenticationPrincipal OAuth2User principal) {
    String googleSub = principal.getAttribute("sub");

    Usuario usuario =
        usuarioRepository
            .findByGoogleSubWithTaller(googleSub)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    return new UserInfoResponse(
        usuario.getId().toString(),
        usuario.getEmail(),
        usuario.getNombre(),
        principal.getAttribute("picture"),
        usuario.getTaller().getId().toString(),
        usuario.getTaller().getNombre());
  }
}
