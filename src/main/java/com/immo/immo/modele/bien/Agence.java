package com.immo.immo.modele.bien;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "agences")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Agence {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    private String nom;
    private String email;
    private String telephone;

    @Column(name = "numero_enregistrement")
    private String numeroEnregistrement;

    private String adresse;

    @Column(name = "code_pays", columnDefinition = "char(2)")
    @JdbcTypeCode(SqlTypes.CHAR)
    private String codePays;

    @Column(name = "cree_le")
    private OffsetDateTime creeLe;

    @Column(name = "modifie_le")
    private OffsetDateTime modifieLe;
}
