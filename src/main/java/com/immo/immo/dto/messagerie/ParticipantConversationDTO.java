package com.immo.immo.dto.messagerie;

import lombok.*;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ParticipantConversationDTO {
    private UUID conversationId;
    private UUID utilisateurId;
}
