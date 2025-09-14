package com.immo.immo.dto.utilisateur;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class FavoriDTO {
    private UUID utilisateurId;
    private UUID bienId;
    private OffsetDateTime creeLe;
}

