package com.immo.immo.modele.annonce;

import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.modele.bien.Agence;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "avis")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Avis {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auteur_id", columnDefinition = "uuid")
    private Utilisateur auteur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agent_id", columnDefinition = "uuid")
    private Utilisateur agent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agence_id", columnDefinition = "uuid")
    private Agence agence;

    @Column(nullable = false)
    private Integer note;

    private String commentaire;

    @Column(name = "cree_le")
    private OffsetDateTime creeLe;
}
