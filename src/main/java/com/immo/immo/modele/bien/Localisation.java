package com.immo.immo.modele.bien;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "localisations")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Localisation {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(name = "code_pays", columnDefinition = "char(2)")
    @JdbcTypeCode(SqlTypes.CHAR)
    private String codePays;

    private String region;
    private String ville;
    private String quartier;
    private String adresse;

    @Column(name = "code_postal")
    private String codePostal;

    private Double latitude;
    private Double longitude;

    @Column(name = "cree_le")
    private OffsetDateTime creeLe;
}
