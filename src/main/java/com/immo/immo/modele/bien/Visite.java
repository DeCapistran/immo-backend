package com.immo.immo.modele.bien;

import com.immo.immo.modele.annonce.Annonce;
import com.immo.immo.modele.utilisateur.Utilisateur;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "visites")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Visite {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "annonce_id", columnDefinition = "uuid")
    private Annonce annonce;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "demandeur_id", columnDefinition = "uuid")
    private Utilisateur demandeur;

    @Column(name = "date_visite")
    private OffsetDateTime dateVisite;

    private String notes;

    @Column(name = "cree_le")
    private OffsetDateTime creeLe;
}
