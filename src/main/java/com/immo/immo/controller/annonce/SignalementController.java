package com.immo.immo.controller.annonce;

import com.immo.immo.dto.annonce.SignalementDTO;
import com.immo.immo.service.annonce.ISignalementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/signalements") @RequiredArgsConstructor
public class SignalementController {
    private final ISignalementService service;

    @PostMapping public SignalementDTO create(@RequestBody SignalementDTO dto) { return service.create(dto); }
    @GetMapping("/annonce/{annonceId}") public List<SignalementDTO> annonce(@PathVariable UUID annonceId) { return service.pourAnnonce(annonceId); }
    @GetMapping("/auteur/{utilisateurId}") public List<SignalementDTO> auteur(@PathVariable UUID utilisateurId) { return service.pourAuteur(utilisateurId); }
}

