package com.immo.immo.modele.bien;

import com.immo.immo.modele.annonce.Annonce;
import com.immo.immo.modele.enums.StatutDemande;
import com.immo.immo.modele.utilisateur.Utilisateur;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "demandes")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Demande {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "annonce_id", columnDefinition = "uuid")
    private Annonce annonce;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "expediteur_id", columnDefinition = "uuid")
    private Utilisateur expediteur;

    @Column(name = "nom_expediteur")
    private String nomExpediteur;

    @Column(name = "telephone_expediteur")
    private String telephoneExpediteur;

    @Column(name = "email_expediteur")
    private String emailExpediteur;

    private String message;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", length = 32)
    @Builder.Default
    private StatutDemande statut = StatutDemande.NOUVELLE;

    @Column(name = "cree_le")
    private OffsetDateTime creeLe;

    @Column(name = "modifie_le")
    private OffsetDateTime modifieLe;
}
