package com.immo.immo.service.annonce;

import com.immo.immo.dto.annonce.VerificationDTO;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface IVerificationService {

    VerificationDTO creer(VerificationDTO dto);
    VerificationDTO get(UUID id);
    void supprimer(UUID id);
    List<VerificationDTO> pourUtilisateur(UUID utilisateurId);
    List<VerificationDTO> parStatut(String statut);
    VerificationDTO changerStatut(UUID id, String nouveauStatut);
    VerificationDTO mettreAJourMeta(UUID id, Map<String, Object> meta);
}
