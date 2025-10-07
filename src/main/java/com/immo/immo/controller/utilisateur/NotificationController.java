package com.immo.immo.controller.utilisateur;

import com.immo.immo.dto.utilisateur.NotificationDTO;
import com.immo.immo.service.utilisateur.INotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final INotificationService service;

    @PostMapping
    public NotificationDTO create(@RequestBody NotificationDTO dto) { return service.create(dto); }

    @GetMapping("/utilisateur/{utilisateurId}")
    public List<NotificationDTO> list(@PathVariable UUID utilisateurId) { return service.listePourUtilisateur(utilisateurId); }

    @GetMapping("/utilisateur/{utilisateurId}/non-lues")
    public long nonLues(@PathVariable UUID utilisateurId) { return service.compterNonLues(utilisateurId); }

    @PostMapping("/utilisateur/{utilisateurId}/marquer-tout-lu")
    public ResponseEntity<Void> toutLu(@PathVariable UUID utilisateurId) { service.marquerToutLu(utilisateurId); return ResponseEntity.noContent().build(); }

    @PostMapping("/{id}/lu")
    public ResponseEntity<Void> lu(@PathVariable UUID id) { service.marquerLu(id); return ResponseEntity.noContent().build(); }
}

