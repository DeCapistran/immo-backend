package com.immo.immo.service.annonce;

import com.immo.immo.dto.annonce.SignalementDTO;

import java.util.List;
import java.util.UUID;

public interface ISignalementService {
    SignalementDTO create(SignalementDTO dto);
    List<SignalementDTO> pourAnnonce(UUID annonceId);
    List<SignalementDTO> pourAuteur(UUID utilisateurId);
}
