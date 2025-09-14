package com.immo.immo.dto.bien;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class AgenceDTO {
    private UUID id;
    private String nom;
    private String email;
    private String telephone;
    private String numeroEnregistrement;
    private String adresse;
    private String codePays; // char(2)
    private OffsetDateTime creeLe;
    private OffsetDateTime modifieLe;
}
