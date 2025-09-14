package com.immo.immo.dto.annonce;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class CalendrierTarifDTO {
    private UUID id;
    private UUID annonceId;
    private LocalDate jour;
    private Boolean disponible;
    private BigDecimal prixParJour;
    private Integer minimumNuits;
    private Integer maximumNuits;
}
