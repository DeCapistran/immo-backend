package com.immo.immo.service.bien;

import com.immo.immo.dto.bien.AgenceDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

public interface IAgenceService {
    AgenceDTO create(AgenceDTO dto);
    AgenceDTO update(UUID id, AgenceDTO dto);
    AgenceDTO get(UUID id);
    Page<AgenceDTO> find(Pageable pageable);
    void delete(UUID id);
}
