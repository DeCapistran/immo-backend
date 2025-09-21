package com.immo.immo.service.utilisateur;

import com.immo.immo.dto.utilisateur.FavoriDTO;

import java.util.List;
import java.util.UUID;

public interface IFavoriService {
    FavoriDTO ajouter(UUID utilisateurId, UUID bienId);
    void retirer(UUID utilisateurId, UUID bienId);
    boolean existe(UUID utilisateurId, UUID bienId);
    List<FavoriDTO> listePourUtilisateur(UUID utilisateurId);
}
