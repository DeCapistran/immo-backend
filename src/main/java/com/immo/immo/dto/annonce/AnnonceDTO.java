package com.immo.immo.dto.annonce;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class AnnonceDTO {
    private UUID id;
    private UUID bienId;
    private String typeAnnonce;        // enum -> String
    private String statut;             // enum -> String
    private String codeDevise;         // char(3)
    private BigDecimal prix;
    private String periode;            // enum -> String
    private Boolean negociable;
    private BigDecimal charges;
    private BigDecimal commission;
    private LocalDate disponibleLe;
    private OffsetDateTime publieLe;
    private OffsetDateTime expireLe;
    private BigDecimal fraisMenage;
    private BigDecimal caution;
    private Map<String, Object> reglesMaison;
    private String politiqueAnnulation;
    private LocalTime heureCheckin;
    private LocalTime heureCheckout;
    private Integer voyageursMax;
    private OffsetDateTime creeLe;
    private OffsetDateTime modifieLe;
}

