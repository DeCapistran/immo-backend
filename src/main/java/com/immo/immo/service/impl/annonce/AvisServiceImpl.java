package com.immo.immo.service.impl.annonce;

import com.immo.immo.dto.annonce.AvisDTO;
import com.immo.immo.mapper.annonce.AvisMapper;
import com.immo.immo.modele.annonce.Avis;
import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.annonce.AvisRepository;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.annonce.IAvisService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AvisServiceImpl implements IAvisService {

    private final AvisRepository repo;
    private final UtilisateurRepository userRepo;
    private final AvisMapper mapper;

    @Override
    public AvisDTO create(AvisDTO dto) {
        Avis e = mapper.toEntity(dto);
        if (dto.getAuteurId() != null) {
            Utilisateur auteur = userRepo.findById(dto.getAuteurId()).orElseThrow(NoSuchElementException::new);
            e.setAuteur(auteur);
        }
        if (dto.getAgentId() != null) {
            e.setAgent(userRepo.findById(dto.getAgentId()).orElseThrow(NoSuchElementException::new));
        }
        // agence si nécessaire via agenceRepo
        return mapper.toDto(repo.save(e));
    }

    @Transactional(readOnly = true)
    @Override
    public List<AvisDTO> pourAgent(UUID agentId) {
        return repo.findByAgentId(agentId).stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<AvisDTO> pourAgence(UUID agenceId) {
        return repo.findByAgenceId(agenceId).stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public Double moyennePourAgent(UUID agentId) {
        var list = repo.findByAgentId(agentId);
        return list.isEmpty() ? null : list.stream().mapToInt(Avis::getNote).average().orElse(0.0);
    }

    @Transactional(readOnly = true)
    @Override
    public Double moyennePourAgence(UUID agenceId) {
        var list = repo.findByAgenceId(agenceId);
        return list.isEmpty() ? null : list.stream().mapToInt(Avis::getNote).average().orElse(0.0);
    }
}

