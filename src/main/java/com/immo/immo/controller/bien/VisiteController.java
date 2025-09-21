package com.immo.immo.controller.bien;

import com.immo.immo.dto.bien.VisiteDTO;
import com.immo.immo.service.bien.IVisiteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/visites") @RequiredArgsConstructor
public class VisiteController {
    private final IVisiteService service;

    @PostMapping public VisiteDTO planifier(@RequestBody VisiteDTO dto) { return service.planifier(dto); }
    @DeleteMapping("/{id}") public void annuler(@PathVariable UUID id) { service.annuler(id); }
    @GetMapping("/annonce/{annonceId}") public List<VisiteDTO> pourAnnonce(@PathVariable UUID annonceId) { return service.pourAnnonce(annonceId); }
    @GetMapping("/demandeur/{utilisateurId}") public List<VisiteDTO> pourUser(@PathVariable UUID utilisateurId) { return service.pourDemandeur(utilisateurId); }

    @GetMapping("/existe")
    public boolean existe(@RequestParam UUID annonceId,
                          @RequestParam UUID demandeurId,
                          @RequestParam OffsetDateTime debut,
                          @RequestParam OffsetDateTime fin) {
        return service.existeA(new IVisiteService.DateRange(debut, fin), annonceId, demandeurId);
    }
}

