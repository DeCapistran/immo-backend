package com.immo.immo.service.utilisateur;

import com.immo.immo.dto.utilisateur.UtilisateurDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface IUtilisateurService {
    UtilisateurDTO creer(UtilisateurDTO dto);
    UtilisateurDTO mettreAJour(UUID id, UtilisateurDTO dto);
    UtilisateurDTO get(UUID id);
    Page<UtilisateurDTO> lister(Pageable pageable);
    UtilisateurDTO trouverParEmail(String email);
    void supprimer(UUID id);
}