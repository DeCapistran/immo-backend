package com.immo.immo.service.messagerie;

import com.immo.immo.dto.messagerie.MessageDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface IMessageService {
    MessageDTO envoyer(UUID conversationId, UUID expediteurId, String contenu);
    Page<MessageDTO> messages(UUID conversationId, Pageable pageable);
}
