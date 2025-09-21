package com.immo.immo.controller.annonce;

import com.immo.immo.dto.annonce.CalendrierTarifDTO;
import com.immo.immo.service.annonce.ICalendrierTarifService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/calendrier-tarifs") @RequiredArgsConstructor
public class CalendrierTarifController {
    private final ICalendrierTarifService service;

    @PostMapping public CalendrierTarifDTO definir(@RequestBody CalendrierTarifDTO dto) { return service.definirJour(dto); }

    @GetMapping("/plage")
    public List<CalendrierTarifDTO> plage(@RequestParam UUID annonceId,
                                          @RequestParam LocalDate du,
                                          @RequestParam LocalDate au) {
        return service.plage(annonceId, du, au);
    }

    @DeleteMapping("/{id}") public void del(@PathVariable UUID id) { service.supprimer(id); }
}

