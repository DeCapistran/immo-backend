package com.immo.immo.controller.messagerie;

import com.immo.immo.service.messagerie.IParticipantConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/participants-conversation") @RequiredArgsConstructor
public class ParticipantConversationController {
    private final IParticipantConversationService service;

    @PostMapping public ResponseEntity<Void> add(@RequestParam UUID conversationId, @RequestParam UUID utilisateurId) {
        service.ajouter(conversationId, utilisateurId); return ResponseEntity.noContent().build();
    }

    @DeleteMapping public ResponseEntity<Void> remove(@RequestParam UUID conversationId, @RequestParam UUID utilisateurId) {
        service.retirer(conversationId, utilisateurId); return ResponseEntity.noContent().build();
    }

    @GetMapping("/est-participant")
    public boolean estParticipant(@RequestParam UUID conversationId, @RequestParam UUID utilisateurId) {
        return service.estParticipant(conversationId, utilisateurId);
    }

    @GetMapping("/{conversationId}/participants")
    public List<UUID> participants(@PathVariable UUID conversationId) { return service.participants(conversationId); }
}

