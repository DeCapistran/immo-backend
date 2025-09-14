package com.immo.immo.dto.bien;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class DemandeDTO {
    private UUID id;
    private UUID annonceId;
    private UUID expediteurId;
    private String nomExpediteur;
    private String telephoneExpediteur;
    private String emailExpediteur;
    private String message;
    private String statut; // enum
    private OffsetDateTime creeLe;
    private OffsetDateTime modifieLe;
}
