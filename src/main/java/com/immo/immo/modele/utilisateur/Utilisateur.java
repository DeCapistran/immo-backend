package com.immo.immo.modele.utilisateur;

import com.immo.immo.modele.bien.Agence;
import com.immo.immo.modele.enums.RoleUtilisateur;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "utilisateurs")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Utilisateur {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", length = 32, nullable = false)
    @Builder.Default
    private RoleUtilisateur role = RoleUtilisateur.PARTICULIER;

    private String prenom;
    private String nom;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String telephone;

    @Column(name = "mot_de_passe_hash", nullable = false)
    private String motDePasseHash;

    @Transient
    private String motDePasse;

    @Column(name = "email_verifie", nullable = false)
    @Builder.Default
    private Boolean emailVerifie = Boolean.FALSE;

    @Builder.Default
    @Column(name = "telephone_verifie", nullable = false)
    private Boolean telephoneVerifie = Boolean.FALSE;

    @Column(name = "url_avatar")
    private String urlAvatar;

    @Builder.Default
    private String langue = "fr";

    @Column(name = "cree_le")
    private OffsetDateTime creeLe;

    @Column(name = "modifie_le")
    private OffsetDateTime modifieLe;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agence_id", columnDefinition = "uuid")
    private Agence agence;

    @OneToMany(mappedBy = "utilisateur", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @ToString.Exclude
    private Set<Notification> notifications;
}
