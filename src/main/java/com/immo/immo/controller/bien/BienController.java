package com.immo.immo.controller.bien;

import com.immo.immo.dto.bien.BienDTO;
import com.immo.immo.service.bien.IBienService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/biens") @RequiredArgsConstructor
public class BienController {
    private final IBienService service;

    @PostMapping public BienDTO creer(@RequestBody BienDTO dto) { return service.creer(dto); }
    @PutMapping("/{id}") public BienDTO maj(@PathVariable UUID id, @RequestBody BienDTO dto) { return service.mettreAJour(id, dto); }
    @GetMapping("/{id}") public BienDTO get(@PathVariable UUID id) { return service.get(id); }
    @GetMapping public Page<BienDTO> list(Pageable p) { return service.lister(p); }
    @GetMapping("/agent/{agentId}") public List<BienDTO> parAgent(@PathVariable UUID agentId) { return service.listerParAgent(agentId); }
    @GetMapping("/localisation/{locId}") public List<BienDTO> parLoc(@PathVariable("locId") UUID localisationId) { return service.listerParLocalisation(localisationId); }
    @DeleteMapping("/{id}") public void del(@PathVariable UUID id) { service.supprimer(id); }
}

