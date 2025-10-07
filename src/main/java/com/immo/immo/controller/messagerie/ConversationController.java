package com.immo.immo.controller.messagerie;
import com.immo.immo.dto.messagerie.ConversationDTO;
import com.immo.immo.service.messagerie.IConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController @RequestMapping("/api/conversations") @RequiredArgsConstructor
public class ConversationController {
    private final IConversationService service;

    @PostMapping("/annonce/{annonceId}")
    public ConversationDTO createPourAnnonce(@PathVariable UUID annonceId) { return service.createPourAnnonce(annonceId); }

    @GetMapping("/{id}") public ConversationDTO get(@PathVariable UUID id) { return service.get(id); }

    @GetMapping("/annonce/{annonceId}")
    public List<ConversationDTO> pourAnnonce(@PathVariable UUID annonceId) { return service.pourAnnonce(annonceId); }
}

