package com.immo.immo.modele.annonce;

import com.immo.immo.modele.bien.Bien;
import com.immo.immo.modele.enums.PeriodePrix;
import com.immo.immo.modele.enums.PolitiqueAnnulation;
import com.immo.immo.modele.enums.StatutAnnonce;
import com.immo.immo.modele.enums.TypeAnnonce;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "annonces")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Annonce {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bien_id", nullable = false, unique = true, columnDefinition = "uuid")
    @ToString.Exclude
    private Bien bien;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_annonce", length = 32, nullable = false)
    private TypeAnnonce typeAnnonce;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "statut", length = 32, nullable = false)
    private StatutAnnonce statut = StatutAnnonce.BROUILLON;

    @Column(name = "code_devise", columnDefinition = "char(3)", nullable = false)
    @JdbcTypeCode(SqlTypes.CHAR)
    private String codeDevise;

    @Column(precision = 14, scale = 2)
    private BigDecimal prix;

    @Enumerated(EnumType.STRING)
    @Column(name = "periode", length = 32)
    private PeriodePrix periode;

    @Column(nullable = false)
    @Builder.Default
    private Boolean negociable = Boolean.FALSE;

    @Column(precision = 14, scale = 2)
    private BigDecimal charges;

    @Column(precision = 14, scale = 2)
    private BigDecimal commission;

    @Column(name = "disponible_le")
    private LocalDate disponibleLe;

    @Column(name = "publie_le")
    private OffsetDateTime publieLe;

    @Column(name = "expire_le")
    private OffsetDateTime expireLe;

    // Saisonnière
    @Column(name = "frais_menage", precision = 14, scale = 2)
    private BigDecimal fraisMenage;

    @Column(precision = 14, scale = 2)
    private BigDecimal caution;

    @Column(name = "regles_maison", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String,Object> reglesMaison;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "politique_annulation", length = 32)
    private PolitiqueAnnulation politiqueAnnulation = PolitiqueAnnulation.MODEREE;

    @Column(name = "heure_checkin")
    private LocalTime heureCheckin;

    @Column(name = "heure_checkout")
    private LocalTime heureCheckout;

    @Column(name = "voyageurs_max")
    private Integer voyageursMax;

    @Column(name = "cree_le")
    private OffsetDateTime creeLe;

    @Column(name = "modifie_le")
    private OffsetDateTime modifieLe;
}
