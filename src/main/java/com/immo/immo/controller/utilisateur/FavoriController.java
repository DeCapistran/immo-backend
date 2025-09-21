package com.immo.immo.controller.utilisateur;
import com.immo.immo.dto.utilisateur.FavoriDTO;
import com.immo.immo.service.utilisateur.IFavoriService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/favoris")
@RequiredArgsConstructor
public class FavoriController {
    private final IFavoriService service;

    @PostMapping
    public FavoriDTO add(@RequestParam UUID utilisateurId, @RequestParam UUID bienId) {
        return service.ajouter(utilisateurId, bienId);
    }

    @DeleteMapping
    public ResponseEntity<Void> remove(@RequestParam UUID utilisateurId, @RequestParam UUID bienId) {
        service.retirer(utilisateurId, bienId); return ResponseEntity.noContent().build();
    }

    @GetMapping("/utilisateur/{utilisateurId}")
    public List<FavoriDTO> list(@PathVariable UUID utilisateurId) {
        return service.listePourUtilisateur(utilisateurId);
    }

    @GetMapping("/existe")
    public boolean existe(@RequestParam UUID utilisateurId, @RequestParam UUID bienId) {
        return service.existe(utilisateurId, bienId);
    }
}

