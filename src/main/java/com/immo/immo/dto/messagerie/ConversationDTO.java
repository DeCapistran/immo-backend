package com.immo.immo.dto.messagerie;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ConversationDTO {
    private UUID id;
    private UUID annonceId;
    private OffsetDateTime creeLe;
}
