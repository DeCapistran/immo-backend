package com.immo.immo.modele.messagerie;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
@Data @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class ParticipantConversationId implements Serializable {

    @Column(name = "conversation_id", columnDefinition = "uuid")
    private UUID conversationId;

    @Column(name = "utilisateur_id", columnDefinition = "uuid")
    private UUID utilisateurId;
}
