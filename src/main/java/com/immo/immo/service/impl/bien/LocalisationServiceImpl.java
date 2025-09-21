package com.immo.immo.service.impl.bien;

import com.immo.immo.dto.bien.LocalisationDTO;
import com.immo.immo.mapper.bien.LocalisationMapper;
import com.immo.immo.modele.bien.Localisation;
import com.immo.immo.repository.bien.LocalisationRepository;
import com.immo.immo.service.bien.ILocalisationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class LocalisationServiceImpl implements ILocalisationService {

    private final LocalisationRepository repo;
    private final LocalisationMapper mapper;

    @Override
    public LocalisationDTO creer(LocalisationDTO dto) {
        Localisation e = mapper.toEntity(dto);
        return mapper.toDto(repo.save(e));
    }

    @Override
    public LocalisationDTO mettreAJour(UUID id, LocalisationDTO dto) {
        Localisation e = repo.findById(id).orElseThrow(NoSuchElementException::new);
        Localisation updated = mapper.toEntity(dto);
        updated.setId(e.getId());
        return mapper.toDto(repo.save(updated));
    }

    @Transactional(readOnly = true)
    @Override
    public LocalisationDTO get(UUID id) {
        return mapper.toDto(repo.findById(id).orElseThrow(NoSuchElementException::new));
    }

    @Transactional(readOnly = true)
    @Override
    public List<LocalisationDTO> trouverParVille(String ville) {
        return repo.findByVilleIgnoreCase(ville).stream().map(mapper::toDto).toList();
    }

    @Override
    public void supprimer(UUID id) {
        repo.deleteById(id);
    }
}

