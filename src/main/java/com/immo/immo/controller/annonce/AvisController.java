package com.immo.immo.controller.annonce;

import com.immo.immo.dto.annonce.AvisDTO;
import com.immo.immo.service.annonce.IAvisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/avis") @RequiredArgsConstructor
public class AvisController {
    private final IAvisService service;

    @PostMapping public AvisDTO create(@RequestBody AvisDTO dto) { return service.create(dto); }
    @GetMapping("/agent/{agentId}") public List<AvisDTO> agent(@PathVariable UUID agentId) { return service.pourAgent(agentId); }
    @GetMapping("/agence/{agenceId}") public List<AvisDTO> agence(@PathVariable UUID agenceId) { return service.pourAgence(agenceId); }
    @GetMapping("/agent/{agentId}/moyenne") public Double moyenneAgent(@PathVariable UUID agentId) { return service.moyennePourAgent(agentId); }
    @GetMapping("/agence/{agenceId}/moyenne") public Double moyenneAgence(@PathVariable UUID agenceId) { return service.moyennePourAgence(agenceId); }
}

