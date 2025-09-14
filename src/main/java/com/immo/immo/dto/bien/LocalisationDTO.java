package com.immo.immo.dto.bien;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class LocalisationDTO {
    private UUID id;
    private String codePays; // char(2)
    private String region;
    private String ville;
    private String quartier;
    private String adresse;
    private String codePostal;
    private Double latitude;
    private Double longitude;
    private OffsetDateTime creeLe;
}
