package com.immo.immo.dto.recherche;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class RechercheSauvegardeeDTO {
    private UUID id;
    private UUID utilisateurId;
    private String nom;
    private Map<String,Object> filtres;
    private Boolean notification;
    private OffsetDateTime creeLe;
}

