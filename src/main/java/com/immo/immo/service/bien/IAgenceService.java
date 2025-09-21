package com.immo.immo.service.bien;

import com.immo.immo.dto.bien.AgenceDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

public interface IAgenceService {
    AgenceDTO creer(AgenceDTO dto);
    AgenceDTO mettreAJour(UUID id, AgenceDTO dto);
    AgenceDTO get(UUID id);
    Page<AgenceDTO> lister(Pageable pageable);
    void supprimer(UUID id);
}
