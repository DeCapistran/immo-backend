package com.immo.immo.modele.messagerie;

import com.immo.immo.modele.utilisateur.Utilisateur;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "participants_conversation")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ParticipantConversation {

    @EmbeddedId
    private ParticipantConversationId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("conversationId")
    @JoinColumn(name = "conversation_id", columnDefinition = "uuid")
    private Conversation conversation;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("utilisateurId")
    @JoinColumn(name = "utilisateur_id", columnDefinition = "uuid")
    private Utilisateur utilisateur;
}
