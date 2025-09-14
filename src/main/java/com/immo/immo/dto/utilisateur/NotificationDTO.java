package com.immo.immo.dto.utilisateur;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class NotificationDTO {
    private UUID id;
    private UUID utilisateurId;
    private String titre;
    private String contenu;
    private java.util.Map<String,Object> donnees;
    private Boolean lu;
    private OffsetDateTime creeLe;
}

