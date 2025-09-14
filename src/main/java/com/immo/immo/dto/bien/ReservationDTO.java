package com.immo.immo.dto.bien;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ReservationDTO {
    private UUID id;
    private UUID annonceId;
    private UUID voyageurId;
    private LocalDate dateArrivee;
    private LocalDate dateDepart;
    private Integer adultes;
    private Integer enfants;
    private Integer bebes;
    private String statut;          // enum -> String
    private String statutPaiement;  // enum -> String
    private BigDecimal montantNuits;
    private BigDecimal montantFraisMenage;
    private BigDecimal montantFraisService;
    private BigDecimal montantTaxes;
    private String codeDevise;
    private BigDecimal montantTotal;
    private String messageHote;
    private OffsetDateTime creeLe;
    private OffsetDateTime modifieLe;
}

