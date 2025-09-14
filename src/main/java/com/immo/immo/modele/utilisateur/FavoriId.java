package com.immo.immo.modele.utilisateur;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
@Data @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class FavoriId implements Serializable {

    @Column(name = "utilisateur_id", columnDefinition = "uuid")
    private UUID utilisateurId;

    @Column(name = "bien_id", columnDefinition = "uuid")
    private UUID bienId;
}
