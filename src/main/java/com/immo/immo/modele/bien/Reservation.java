package com.immo.immo.modele.bien;

import com.immo.immo.modele.annonce.Annonce;
import com.immo.immo.modele.enums.StatutPaiement;
import com.immo.immo.modele.enums.StatutReservation;
import com.immo.immo.modele.utilisateur.Utilisateur;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "reservations")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Reservation {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "annonce_id", columnDefinition = "uuid")
    private Annonce annonce;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "voyageur_id", columnDefinition = "uuid")
    private Utilisateur voyageur;

    @Column(name = "date_arrivee")
    private LocalDate dateArrivee;

    @Column(name = "date_depart")
    private LocalDate dateDepart;

    @Builder.Default
    private Integer adultes = 1;
    @Builder.Default
    private Integer enfants = 0;
    @Builder.Default
    private Integer bebes = 0;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "statut", length = 32)
    private StatutReservation statut = StatutReservation.EN_ATTENTE;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "statut_paiement", length = 32)
    private StatutPaiement statutPaiement = StatutPaiement.EN_ATTENTE;

    @Builder.Default
    @Column(name = "montant_nuits", precision = 14, scale = 2)
    private BigDecimal montantNuits = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "montant_frais_menage", precision = 14, scale = 2)
    private BigDecimal montantFraisMenage = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "montant_frais_service", precision = 14, scale = 2)
    private BigDecimal montantFraisService = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "montant_taxes", precision = 14, scale = 2)
    private BigDecimal montantTaxes = BigDecimal.ZERO;

    @Column(name = "code_devise", columnDefinition = "char(3)")
    @JdbcTypeCode(SqlTypes.CHAR)
    private String codeDevise;

    @Column(name = "montant_total", precision = 14, scale = 2)
    private BigDecimal montantTotal;

    @Column(name = "message_hote")
    private String messageHote;

    @Column(name = "cree_le")
    private OffsetDateTime creeLe;

    @Column(name = "modifie_le")
    private OffsetDateTime modifieLe;
}
