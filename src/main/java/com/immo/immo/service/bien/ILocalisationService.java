package com.immo.immo.service.bien;

import com.immo.immo.dto.bien.LocalisationDTO;

import java.util.List;
import java.util.UUID;

public interface ILocalisationService {
    LocalisationDTO creer(LocalisationDTO dto);
    LocalisationDTO mettreAJour(UUID id, LocalisationDTO dto);
    LocalisationDTO get(UUID id);
    List<LocalisationDTO> trouverParVille(String ville);
    void supprimer(UUID id);
}
