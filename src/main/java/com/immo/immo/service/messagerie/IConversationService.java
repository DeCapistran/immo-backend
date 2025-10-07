package com.immo.immo.service.messagerie;

import com.immo.immo.dto.messagerie.ConversationDTO;

import java.util.List;
import java.util.UUID;

public interface IConversationService {
    ConversationDTO createPourAnnonce(UUID annonceId);
    ConversationDTO get(UUID id);
    List<ConversationDTO> pourAnnonce(UUID annonceId);
}
