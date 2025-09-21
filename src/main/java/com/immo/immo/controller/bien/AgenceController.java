package com.immo.immo.controller.bien;

import com.immo.immo.dto.bien.AgenceDTO;
import com.immo.immo.service.bien.IAgenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController @RequestMapping("/api/agences") @RequiredArgsConstructor
public class AgenceController {
    private final IAgenceService service;

    @PostMapping
    public ResponseEntity<AgenceDTO> creer(@RequestBody AgenceDTO dto) {
        var c = service.creer(dto);
        return ResponseEntity.created(URI.create("/api/agences/" + c.getId())).body(c);
    }

    @PutMapping("/{id}") public AgenceDTO maj(@PathVariable UUID id, @RequestBody AgenceDTO dto) { return service.mettreAJour(id, dto); }
    @GetMapping("/{id}") public AgenceDTO get(@PathVariable UUID id) { return service.get(id); }
    @GetMapping public Page<AgenceDTO> list(Pageable p) { return service.lister(p); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> del(@PathVariable UUID id) { service.supprimer(id); return ResponseEntity.noContent().build(); }
}

