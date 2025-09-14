package com.immo.immo.modele.bien;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "images_bien")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ImageBien {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bien_id", nullable = false, columnDefinition = "uuid")
    private Bien bien;

    private String url;

    @Column(name = "image_principale")
    private Boolean imagePrincipale;

    private Integer ordre;

    @Column(name = "cree_le")
    private OffsetDateTime creeLe;
}
