package com.immo.immo.controller.bien;

import com.immo.immo.dto.bien.ReservationDTO;
import com.immo.immo.service.bien.IReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/reservations") @RequiredArgsConstructor
public class ReservationController {
    private final IReservationService service;

    @PostMapping public ReservationDTO create(@RequestBody ReservationDTO dto) { return service.create(dto); }
    @PostMapping("/{id}/annuler") public ReservationDTO annuler(@PathVariable UUID id) { return service.annuler(id); }
    @GetMapping("/annonce/{annonceId}") public List<ReservationDTO> annonce(@PathVariable UUID annonceId) { return service.pourAnnonce(annonceId); }
    @GetMapping("/voyageur/{utilisateurId}") public List<ReservationDTO> voyageur(@PathVariable UUID utilisateurId) { return service.pourVoyageur(utilisateurId); }
}

