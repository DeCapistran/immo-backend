package com.immo.immo.dto.bien;

import lombok.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class BienDTO {
    private UUID id;
    private UUID agentId;
    private String typeBien; // enum -> String
    private String titre;
    private String description;
    private LocalisationDTO localisation;
    private Integer anneeConstruction;
    private Integer chambres;
    private Integer sallesDeBain;
    private Integer toilettes;
    private Integer placesParking;
    private BigDecimal surfaceHabitable;
    private BigDecimal surfaceTerrain;
    private Boolean meuble;
    private Boolean neuf;
    private String equipementsJson;
    private String servicesJson;
    private String imagePrincipaleUrl;
    private List<String> images;
    private String prix;
    private String devise;
    private OffsetDateTime creeLe;
    private OffsetDateTime modifieLe;
}

