package com.tallercore.backend.security;

import com.tallercore.backend.model.Taller;
import com.tallercore.backend.model.Usuario;
import com.tallercore.backend.repository.TallerRepository;
import com.tallercore.backend.repository.UsuarioRepository;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomOidcUserService extends OidcUserService {

  private final UsuarioRepository usuarioRepository;
  private final TallerRepository tallerRepository;

  public CustomOidcUserService(
      UsuarioRepository usuarioRepository, TallerRepository tallerRepository) {
    this.usuarioRepository = usuarioRepository;
    this.tallerRepository = tallerRepository;
  }

  @Override
  @Transactional
  public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
    OidcUser oidcUser = super.loadUser(userRequest);

    String googleSub = oidcUser.getSubject();
    String email = oidcUser.getEmail();
    String nombre = oidcUser.getFullName();

    // Si el usuario no existe en PostgreSQL, creamos su Taller por defecto y lo
    // registramos
    usuarioRepository
        .findByGoogleSubWithTaller(googleSub)
        .orElseGet(() -> {
          Taller nuevoTaller = tallerRepository.save(new Taller("Taller de " + nombre));
          Usuario nuevoUsuario = new Usuario(email, nombre, googleSub, nuevoTaller);
          return usuarioRepository.save(nuevoUsuario);
        });

    return oidcUser;
  }
}
