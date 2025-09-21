package com.immo.immo.controller.utilisateur;

import com.immo.immo.dto.utilisateur.UtilisateurDTO;
import com.immo.immo.service.utilisateur.IUtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
@Validated
public class UtilisateurController {
    private final IUtilisateurService service;

    @PostMapping
    public ResponseEntity<UtilisateurDTO> creer(@RequestBody UtilisateurDTO dto) {
        var created = service.creer(dto);
        return ResponseEntity.created(URI.create("/api/utilisateurs/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public UtilisateurDTO maj(@PathVariable UUID id, @RequestBody UtilisateurDTO dto) {
        return service.mettreAJour(id, dto);
    }

    @GetMapping("/{id}")
    public UtilisateurDTO get(@PathVariable UUID id) { return service.get(id); }

    @GetMapping
    public Page<UtilisateurDTO> list(Pageable pageable) { return service.lister(pageable); }

    @GetMapping("/by-email")
    public UtilisateurDTO byEmail(@RequestParam String email) { return service.trouverParEmail(email); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> del(@PathVariable UUID id) { service.supprimer(id); return ResponseEntity.noContent().build(); }
}

