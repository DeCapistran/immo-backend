package com.immo.immo.service.impl.bien;

import com.immo.immo.dto.bien.AgenceDTO;
import com.immo.immo.mapper.bien.AgenceMapper;
import com.immo.immo.modele.bien.Agence;
import com.immo.immo.repository.bien.AgenceRepository;
import com.immo.immo.service.bien.IAgenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AgenceServiceImpl implements IAgenceService {

    private final AgenceRepository repo;
    private final AgenceMapper mapper;

    @Override
    public AgenceDTO creer(AgenceDTO dto) {
        Agence e = mapper.toEntity(dto);
        return mapper.toDto(repo.save(e));
    }

    @Override
    public AgenceDTO mettreAJour(UUID id, AgenceDTO dto) {
        Agence e = repo.findById(id).orElseThrow(NoSuchElementException::new);
        Agence updated = mapper.toEntity(dto);
        updated.setId(e.getId());
        return mapper.toDto(repo.save(updated));
    }

    @Transactional(readOnly = true)
    @Override
    public AgenceDTO get(UUID id) {
        return mapper.toDto(repo.findById(id).orElseThrow(NoSuchElementException::new));
    }

    @Transactional(readOnly = true)
    @Override
    public Page<AgenceDTO> lister(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public void supprimer(UUID id) {
        repo.deleteById(id);
    }
}
