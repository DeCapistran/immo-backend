package com.immo.immo.repository.messagerie;

import com.immo.immo.modele.messagerie.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ConversationRepository extends JpaRepository<Conversation, UUID> {
    List<Conversation> findByAnnonceId(UUID annonceId);
}
