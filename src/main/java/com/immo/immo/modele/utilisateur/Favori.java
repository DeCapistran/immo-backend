package com.immo.immo.modele.utilisateur;

import com.immo.immo.modele.bien.Bien;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "favoris")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Favori {

    @EmbeddedId
    private FavoriId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("utilisateurId")
    @JoinColumn(name = "utilisateur_id", columnDefinition = "uuid")
    private Utilisateur utilisateur;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("bienId")
    @JoinColumn(name = "bien_id", columnDefinition = "uuid")
    private Bien bien;

    @Column(name = "cree_le", nullable = false)
    @Builder.Default
    private OffsetDateTime creeLe = OffsetDateTime.now();
}
