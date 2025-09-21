package com.immo.immo.service.recherche;

import com.immo.immo.dto.recherche.RechercheSauvegardeeDTO;

import java.util.List;
import java.util.UUID;

public interface IRechercheSauvegardeeService {
    RechercheSauvegardeeDTO creer(RechercheSauvegardeeDTO dto);
    RechercheSauvegardeeDTO mettreAJour(UUID id, RechercheSauvegardeeDTO dto);
    void supprimer(UUID id);
    List<RechercheSauvegardeeDTO> pourUtilisateur(UUID utilisateurId);
    void activerNotification(UUID id, boolean active);
}
