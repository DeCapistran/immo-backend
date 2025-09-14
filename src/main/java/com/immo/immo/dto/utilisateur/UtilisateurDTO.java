package com.immo.immo.dto.utilisateur;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class UtilisateurDTO {
    private UUID id;
    private String role;       // enum -> String
    private String prenom;
    private String nom;
    private String email;
    private String telephone;
    private String urlAvatar;
    private String langue;
    private UUID agenceId;
    private OffsetDateTime creeLe;
    private OffsetDateTime modifieLe;
}
