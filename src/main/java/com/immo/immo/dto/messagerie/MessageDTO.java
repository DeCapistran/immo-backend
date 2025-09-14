package com.immo.immo.dto.messagerie;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class MessageDTO {
    private UUID id;
    private UUID conversationId;
    private UUID expediteurId;
    private String contenu;
    private OffsetDateTime envoyeLe;
}
