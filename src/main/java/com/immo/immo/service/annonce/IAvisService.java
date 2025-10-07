package com.immo.immo.service.annonce;

import com.immo.immo.dto.annonce.AvisDTO;

import java.util.List;
import java.util.UUID;

public interface IAvisService {
    AvisDTO create(AvisDTO dto);
    List<AvisDTO> pourAgent(UUID agentId);
    List<AvisDTO> pourAgence(UUID agenceId);
    Double moyennePourAgent(UUID agentId);   // null si pas d’avis
    Double moyennePourAgence(UUID agenceId); // null si pas d’avis
}
