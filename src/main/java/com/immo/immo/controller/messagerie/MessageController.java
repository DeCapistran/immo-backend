package com.immo.immo.controller.messagerie;

import com.immo.immo.dto.messagerie.MessageDTO;
import com.immo.immo.service.messagerie.IMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController @RequestMapping("/api/messages") @RequiredArgsConstructor
public class MessageController {
    private final IMessageService service;

    @PostMapping
    public MessageDTO envoyer(@RequestParam UUID conversationId, @RequestParam UUID expediteurId, @RequestParam String contenu) {
        return service.envoyer(conversationId, expediteurId, contenu);
    }

    @GetMapping("/conversation/{conversationId}")
    public Page<MessageDTO> messages(@PathVariable UUID conversationId, Pageable pageable) {
        return service.messages(conversationId, pageable);
    }
}

