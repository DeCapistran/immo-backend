package com.immo.immo.controller.bien;

import com.immo.immo.dto.bien.DemandeDTO;
import com.immo.immo.service.bien.IDemandeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/demandes") @RequiredArgsConstructor
public class DemandeController {
    private final IDemandeService service;

    @PostMapping public DemandeDTO create(@RequestBody DemandeDTO dto) { return service.create(dto); }
    @PostMapping("/{id}/statut") public DemandeDTO statut(@PathVariable UUID id, @RequestParam String statut) { return service.changerStatut(id, statut); }
    @GetMapping("/annonce/{annonceId}") public List<DemandeDTO> pourAnnonce(@PathVariable UUID annonceId) { return service.pourAnnonce(annonceId); }
    @GetMapping("/expediteur/{utilisateurId}") public List<DemandeDTO> pourUser(@PathVariable UUID utilisateurId) { return service.pourExpediteur(utilisateurId); }
}

