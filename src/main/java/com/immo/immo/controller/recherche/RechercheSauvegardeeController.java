package com.immo.immo.controller.recherche;

import com.immo.immo.dto.recherche.RechercheSauvegardeeDTO;
import com.immo.immo.service.recherche.IRechercheSauvegardeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/recherches") @RequiredArgsConstructor
public class RechercheSauvegardeeController {
    private final IRechercheSauvegardeeService service;

    @PostMapping public RechercheSauvegardeeDTO creer(@RequestBody RechercheSauvegardeeDTO dto) { return service.creer(dto); }
    @PutMapping("/{id}") public RechercheSauvegardeeDTO maj(@PathVariable UUID id, @RequestBody RechercheSauvegardeeDTO dto) { return service.mettreAJour(id, dto); }
    @DeleteMapping("/{id}") public void del(@PathVariable UUID id) { service.supprimer(id); }
    @GetMapping("/utilisateur/{utilisateurId}") public List<RechercheSauvegardeeDTO> list(@PathVariable UUID utilisateurId) { return service.pourUtilisateur(utilisateurId); }
    @PostMapping("/{id}/notification") public void notif(@PathVariable UUID id, @RequestParam boolean active) { service.activerNotification(id, active); }
}

