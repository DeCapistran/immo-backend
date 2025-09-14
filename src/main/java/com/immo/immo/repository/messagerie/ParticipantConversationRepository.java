package com.immo.immo.repository.messagerie;

import com.immo.immo.modele.messagerie.ParticipantConversation;
import com.immo.immo.modele.messagerie.ParticipantConversationId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ParticipantConversationRepository extends JpaRepository<ParticipantConversation, ParticipantConversationId> {
    List<ParticipantConversation> findByIdConversationId(UUID conversationId);
    List<ParticipantConversation> findByIdUtilisateurId(UUID utilisateurId);
    boolean existsByIdConversationIdAndIdUtilisateurId(UUID conversationId, UUID utilisateurId);
}
