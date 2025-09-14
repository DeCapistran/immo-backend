package com.immo.immo.dto.annonce;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class SignalementDTO {
    private UUID id;
    private UUID auteurId;
    private UUID annonceId;
    private String raison;
    private String details;
    private OffsetDateTime creeLe;
}
