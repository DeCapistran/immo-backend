package com.immo.immo.dto.annonce;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class AvisDTO {
    private UUID id;
    private UUID auteurId;
    private UUID agentId;
    private UUID agenceId;
    private Integer note; // 1..5
    private String commentaire;
    private OffsetDateTime creeLe;
}
