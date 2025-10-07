package com.immo.immo.service.bien;

import com.immo.immo.dto.bien.BienDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface IBienService {
    BienDTO create(BienDTO dto);
    BienDTO update(UUID id, BienDTO dto);
    BienDTO get(UUID id);
    Page<BienDTO> find(Pageable pageable);
    List<BienDTO> findParAgent(UUID agentId);
    List<BienDTO> findParLocalisation(UUID localisationId);
    void delete(UUID id);
}
