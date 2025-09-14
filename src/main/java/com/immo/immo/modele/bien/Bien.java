package com.immo.immo.modele.bien;

import com.immo.immo.modele.annonce.Annonce;
import com.immo.immo.modele.enums.TypeBien;
import com.immo.immo.modele.utilisateur.Utilisateur;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "biens")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Bien {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agent_id", columnDefinition = "uuid")
    private Utilisateur agent;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_bien", length = 32)
    private TypeBien typeBien;

    private String titre;
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "localisation_id", columnDefinition = "uuid")
    private Localisation localisation;

    @Column(name = "annee_construction")
    private Integer anneeConstruction;

    private Integer chambres;

    @Column(name = "salles_de_bain")
    private Integer sallesDeBain;

    private Integer toilettes;

    @Column(name = "places_parking")
    private Integer placesParking;

    @Column(name = "surface_habitable", precision = 14, scale = 2)
    private BigDecimal surfaceHabitable;

    @Column(name = "surface_terrain", precision = 14, scale = 2)
    private BigDecimal surfaceTerrain;

    private Boolean meuble;
    private Boolean neuf;

    @Column(columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String equipements; // JSON sous forme texte

    @Column(columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String services; // JSON sous forme texte

    @Column(name = "cree_le")
    private OffsetDateTime creeLe;

    @Column(name = "modifie_le")
    private OffsetDateTime modifieLe;

    @OneToMany(mappedBy = "bien", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @ToString.Exclude
    private Set<ImageBien> images;

    @OneToOne(mappedBy = "bien", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @ToString.Exclude
    private Annonce annonce;
}
