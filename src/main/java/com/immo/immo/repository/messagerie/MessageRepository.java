package com.immo.immo.repository.messagerie;

import com.immo.immo.modele.messagerie.Message;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MessageRepository extends JpaRepository<Message, UUID> {
    Page<Message> findByConversationIdOrderByEnvoyeLeAsc(UUID conversationId, Pageable pageable);
}
