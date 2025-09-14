package com.immo.immo.dto.annonce;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class VerificationDTO {
    private UUID id;
    private UUID utilisateurId;
    private String typeVerification;
    private String statut;
    private Map<String,Object> meta;
    private OffsetDateTime creeLe;
    private OffsetDateTime valideLe;
}
