package com.immo.immo.service.bien;

import com.immo.immo.dto.bien.BienDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface IBienService {
    BienDTO creer(BienDTO dto);
    BienDTO mettreAJour(UUID id, BienDTO dto);
    BienDTO get(UUID id);
    Page<BienDTO> lister(Pageable pageable);
    List<BienDTO> listerParAgent(UUID agentId);
    List<BienDTO> listerParLocalisation(UUID localisationId);
    void supprimer(UUID id);
}
