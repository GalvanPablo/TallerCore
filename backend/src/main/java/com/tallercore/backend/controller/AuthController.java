package com.tallercore.backend.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    // DTO inmutable para responder solo lo necesario (OWASP: evitar exposición excesiva de datos)
    public record UserInfoResponse(
            String googleSub,
            String email,
            String name,
            String picture
    ) {}

    @GetMapping("/me")
    public UserInfoResponse getCurrentUser(@AuthenticationPrincipal OAuth2User principal) {
        return new UserInfoResponse(
                principal.getAttribute("sub"),
                principal.getAttribute("email"),
                principal.getAttribute("name"),
                principal.getAttribute("picture")
        );
    }
}
