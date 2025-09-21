package com.immo.immo.service.messagerie;

import java.util.List;
import java.util.UUID;

public interface IParticipantConversationService {
    void ajouter(UUID conversationId, UUID utilisateurId);
    void retirer(UUID conversationId, UUID utilisateurId);
    boolean estParticipant(UUID conversationId, UUID utilisateurId);
    List<UUID> participants(UUID conversationId);
}
