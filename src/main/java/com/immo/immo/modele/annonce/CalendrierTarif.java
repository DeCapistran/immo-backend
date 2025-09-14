package com.immo.immo.modele.annonce;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "calendrier_tarifs")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class CalendrierTarif {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "annonce_id", nullable = false, columnDefinition = "uuid")
    private Annonce annonce;

    @Column(nullable = false)
    private LocalDate jour;

    @Column(nullable = false)
    @Builder.Default
    private Boolean disponible = Boolean.TRUE;

    @Column(name = "prix_par_jour", precision = 14, scale = 2)
    private BigDecimal prixParJour;

    private Integer minimumNuits;
    private Integer maximumNuits;
}
