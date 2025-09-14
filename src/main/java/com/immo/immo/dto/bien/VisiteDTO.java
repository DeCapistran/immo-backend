package com.immo.immo.dto.bien;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class VisiteDTO {
    private UUID id;
    private UUID annonceId;
    private UUID demandeurId;
    private OffsetDateTime dateVisite;
    private String notes;
    private OffsetDateTime creeLe;
}
