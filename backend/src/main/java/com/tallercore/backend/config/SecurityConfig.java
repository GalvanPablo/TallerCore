package com.tallercore.backend.config;

import com.tallercore.backend.security.CustomOidcUserService;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  @Value("${app.frontend.url:http://localhost:3000}")
  private String frontendUrl;

  private final CustomOidcUserService customOidcUserService;

  public SecurityConfig(CustomOidcUserService customOidcUserService) {
    this.customOidcUserService = customOidcUserService;
  }

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    // Handler estándar para que SPAs como Next.js puedan leer el token CSRF de la
    // cookie
    CsrfTokenRequestAttributeHandler requestHandler = new CsrfTokenRequestAttributeHandler();
    requestHandler.setCsrfRequestAttributeName(null);

    http
        // 1. CORS: Permite peticiones solo desde tu frontend en Next.js con cookies
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))

        // 2. CSRF (OWASP): Guarda el token en una cookie legible por JS (XSRF-TOKEN)
        // para que Next.js lo envíe en el header X-XSRF-TOKEN en mutaciones
        // (POST/PUT/DELETE)
        .csrf(csrf ->
            csrf.csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
                .csrfTokenRequestHandler(requestHandler))

        // 3. Autorización de rutas
        .authorizeHttpRequests(auth ->
            auth
                // Rutas públicas necesarias para iniciar el flujo OAuth2
                .requestMatchers("/", "/error", "/oauth2/**", "/login/**")
                .permitAll()
                // Todo lo demás (API REST y /graphql) exige usuario autenticado
                .anyRequest()
                .authenticated())

        // 4. Manejo de errores para APIs (OWASP: devolver 401 JSON en vez de redirigir
        // a HTML)
        .exceptionHandling(ex ->
            ex.authenticationEntryPoint((request, response, authException) -> {
              response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
              response.setContentType("application/json");
              response.getWriter().write("{\"error\": \"No autenticado\"}");
            }))

        // 5. Login con Google OAuth2
        .oauth2Login(oauth2 ->
            oauth2
                .userInfoEndpoint(userInfo -> userInfo.oidcUserService(customOidcUserService))
                .defaultSuccessUrl(frontendUrl + "/dashboard", true))

        // 6. Cierre de sesión seguro
        .logout(logout ->
            logout
                .logoutUrl("/api/auth/logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID", "XSRF-TOKEN")
                .logoutSuccessHandler((request, response, authentication) ->
                    response.setStatus(HttpServletResponse.SC_OK)));

    return http.build();
  }

  @Bean
  public CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration config = new CorsConfiguration();

    // OWASP: Nunca usar "*" cuando allowCredentials es true
    config.setAllowedOrigins(List.of(frontendUrl));
    config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
    config.setAllowedHeaders(List.of("Authorization", "Content-Type", "X-XSRF-TOKEN"));
    config.setAllowCredentials(true); // Imprescindible para que viajen las cookies de sesión

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", config);
    return source;
  }
}
