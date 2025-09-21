package com.immo.immo.controller.annonce;

import com.immo.immo.dto.annonce.AnnonceDTO;
import com.immo.immo.service.annonce.IAnnonceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController @RequestMapping("/api/annonces") @RequiredArgsConstructor
public class AnnonceController {
    private final IAnnonceService service;

    @PostMapping public AnnonceDTO creer(@RequestBody AnnonceDTO dto) { return service.creer(dto); }
    @PutMapping("/{id}") public AnnonceDTO maj(@PathVariable UUID id, @RequestBody AnnonceDTO dto) { return service.mettreAJour(id, dto); }
    @GetMapping("/{id}") public AnnonceDTO get(@PathVariable UUID id) { return service.get(id); }
    @DeleteMapping("/{id}") public void del(@PathVariable UUID id) { service.supprimer(id); }

    @PostMapping("/{id}/publier") public AnnonceDTO publier(@PathVariable UUID id) { return service.publier(id); }
    @PostMapping("/{id}/archiver") public AnnonceDTO archiver(@PathVariable UUID id) { return service.archiver(id); }

    @GetMapping
    public Page<AnnonceDTO> chercher(@RequestParam(required = false) String statut,
                                     @RequestParam(name = "type", required = false) String typeAnnonce,
                                     Pageable pageable) {
        return service.chercher(statut, typeAnnonce, pageable);
    }
}

