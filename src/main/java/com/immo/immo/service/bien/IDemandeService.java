package com.immo.immo.service.bien;

import com.immo.immo.dto.bien.DemandeDTO;

import java.util.List;
import java.util.UUID;

public interface IDemandeService {
    DemandeDTO create(DemandeDTO dto);
    DemandeDTO changerStatut(UUID demandeId, String statut);
    List<DemandeDTO> pourAnnonce(UUID annonceId);
    List<DemandeDTO> pourExpediteur(UUID utilisateurId);
}
