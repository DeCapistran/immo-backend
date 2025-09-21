package com.immo.immo.controller.annonce;

import com.immo.immo.dto.annonce.VerificationDTO;
import com.immo.immo.service.annonce.IVerificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController @RequestMapping("/api/verifications") @RequiredArgsConstructor
public class VerificationController {
    private final IVerificationService service;

    @PostMapping public VerificationDTO creer(@RequestBody VerificationDTO dto) { return service.creer(dto); }
    @GetMapping("/{id}") public VerificationDTO get(@PathVariable UUID id) { return service.get(id); }
    @DeleteMapping("/{id}") public void del(@PathVariable UUID id) { service.supprimer(id); }
    @GetMapping("/utilisateur/{utilisateurId}") public List<VerificationDTO> byUser(@PathVariable UUID utilisateurId) { return service.pourUtilisateur(utilisateurId); }
    @GetMapping public List<VerificationDTO> parStatut(@RequestParam String statut) { return service.parStatut(statut); }
    @PostMapping("/{id}/statut") public VerificationDTO changerStatut(@PathVariable UUID id, @RequestParam String statut) { return service.changerStatut(id, statut); }
    @PutMapping("/{id}/meta") public VerificationDTO majMeta(@PathVariable UUID id, @RequestBody Map<String, Object> meta) { return service.mettreAJourMeta(id, meta); }
}

