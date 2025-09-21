package com.immo.immo.modele.annonce;

import com.immo.immo.modele.enums.StatutReservation;
import com.immo.immo.modele.utilisateur.Utilisateur;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "verifications")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Verification {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "utilisateur_id", nullable = false, columnDefinition = "uuid")
    private Utilisateur utilisateur;

    @Column(name = "type_verification", nullable = false)
    private String typeVerification;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", length = 32, nullable = false)
    private StatutReservation statut;


    @Column(columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String,Object> meta;

    @Column(name = "cree_le")
    private OffsetDateTime creeLe;

    @Column(name = "valide_le")
    private OffsetDateTime valideLe;
}
