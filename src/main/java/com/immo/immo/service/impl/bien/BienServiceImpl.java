package com.immo.immo.service.impl.bien;

import com.immo.immo.dto.bien.BienDTO;
import com.immo.immo.mapper.bien.BienMapper;
import com.immo.immo.modele.bien.Bien;
import com.immo.immo.modele.bien.Localisation;
import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.bien.BienRepository;
import com.immo.immo.repository.bien.LocalisationRepository;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.bien.IBienService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class BienServiceImpl implements IBienService {

    private final BienRepository repo;
    private final UtilisateurRepository userRepo;
    private final LocalisationRepository locRepo;
    private final BienMapper mapper;

    @Override
    public BienDTO creer(BienDTO dto) {
        Bien e = mapper.toEntity(dto);
        Utilisateur agent = userRepo.findById(dto.getAgentId()).orElseThrow(NoSuchElementException::new);
        e.setAgent(agent);
        if (dto.getLocalisationId() != null) {
            Localisation l = locRepo.findById(dto.getLocalisationId()).orElseThrow(NoSuchElementException::new);
            e.setLocalisation(l);
        }
        return mapper.toDto(repo.save(e));
    }

    @Override
    public BienDTO mettreAJour(UUID id, BienDTO dto) {
        Bien e = repo.findById(id).orElseThrow(NoSuchElementException::new);
        Bien updated = mapper.toEntity(dto);
        updated.setId(e.getId());
        if (dto.getAgentId() != null) {
            updated.setAgent(userRepo.findById(dto.getAgentId()).orElseThrow(NoSuchElementException::new));
        }
        if (dto.getLocalisationId() != null) {
            updated.setLocalisation(locRepo.findById(dto.getLocalisationId()).orElseThrow(NoSuchElementException::new));
        }
        updated.setImages(e.getImages()); // ne pas perdre les images
        return mapper.toDto(repo.save(updated));
    }

    @Transactional(readOnly = true)
    @Override
    public BienDTO get(UUID id) {
        return mapper.toDto(repo.findById(id).orElseThrow(NoSuchElementException::new));
    }

    @Transactional(readOnly = true)
    @Override
    public Page<BienDTO> lister(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Transactional(readOnly = true)
    @Override
    public List<BienDTO> listerParAgent(UUID agentId) {
        return repo.findByAgentId(agentId).stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<BienDTO> listerParLocalisation(UUID localisationId) {
        return repo.findByLocalisationId(localisationId).stream().map(mapper::toDto).toList();
    }

    @Override
    public void supprimer(UUID id) {
        repo.deleteById(id);
    }
}

