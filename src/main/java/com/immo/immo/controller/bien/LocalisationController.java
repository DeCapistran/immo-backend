package com.immo.immo.controller.bien;

import com.immo.immo.dto.bien.LocalisationDTO;
import com.immo.immo.service.bien.ILocalisationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/localisations") @RequiredArgsConstructor
public class LocalisationController {
    private final ILocalisationService service;

    @PostMapping public LocalisationDTO create(@RequestBody LocalisationDTO dto) { return service.create(dto); }
    @PutMapping("/{id}") public LocalisationDTO maj(@PathVariable UUID id, @RequestBody LocalisationDTO dto) { return service.update(id, dto); }
    @GetMapping("/{id}") public LocalisationDTO get(@PathVariable UUID id) { return service.get(id); }
    @GetMapping("/ville/{ville}") public List<LocalisationDTO> byVille(@PathVariable String ville) { return service.trouverParVille(ville); }
    @DeleteMapping("/{id}") public void del(@PathVariable UUID id) { service.delete(id); }
}

