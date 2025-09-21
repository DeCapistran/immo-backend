package com.immo.immo.controller.bien;

import com.immo.immo.dto.bien.ImageBienDTO;
import com.immo.immo.service.bien.IImageBienService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/images-bien") @RequiredArgsConstructor
public class ImageBienController {
    private final IImageBienService service;

    @PostMapping public ImageBienDTO add(@RequestBody ImageBienDTO dto) { return service.ajouter(dto); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> del(@PathVariable UUID id) { service.supprimer(id); return ResponseEntity.noContent().build(); }
    @GetMapping("/bien/{bienId}") public List<ImageBienDTO> list(@PathVariable UUID bienId) { return service.imagesDuBien(bienId); }
    @PostMapping("/bien/{bienId}/principale/{imageId}") public ResponseEntity<Void> principale(@PathVariable UUID bienId, @PathVariable UUID imageId) { service.definirPrincipale(bienId, imageId); return ResponseEntity.noContent().build(); }
}

