package com.immo.immo.service.recherche;

import com.immo.immo.dto.recherche.RechercheSauvegardeeDTO;

import java.util.List;
import java.util.UUID;

public interface IRechercheSauvegardeeService {
    RechercheSauvegardeeDTO create(RechercheSauvegardeeDTO dto);
    RechercheSauvegardeeDTO update(UUID id, RechercheSauvegardeeDTO dto);
    void delete(UUID id);
    List<RechercheSauvegardeeDTO> pourUtilisateur(UUID utilisateurId);
    void activerNotification(UUID id, boolean active);
}
