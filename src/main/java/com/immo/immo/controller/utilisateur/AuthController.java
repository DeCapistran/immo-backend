package com.immo.immo.controller.utilisateur;

import com.immo.immo.dto.utilisateur.UtilisateurDTO;
import com.immo.immo.service.utilisateur.AuthService;
import com.immo.immo.service.utilisateur.IUtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final IUtilisateurService utilisateurService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> payload) {
        return authService.login(payload.get("email"), payload.get("motDePasse"));
    }

    @GetMapping("/me")
    public ResponseEntity<UtilisateurDTO> getAuthenticatedUser(@AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(utilisateurService.findByEmail(user.getUsername()));
    }

}

