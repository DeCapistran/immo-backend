package com.immo.immo.service.impl.bien;

import com.immo.immo.dto.bien.VisiteDTO;
import com.immo.immo.mapper.bien.VisiteMapper;
import com.immo.immo.modele.annonce.Annonce;
import com.immo.immo.modele.bien.Visite;
import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.annonce.AnnonceRepository;
import com.immo.immo.repository.bien.VisiteRepository;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.bien.IVisiteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class VisiteServiceImpl implements IVisiteService {

    private final VisiteRepository repo;
    private final AnnonceRepository annonceRepo;
    private final UtilisateurRepository userRepo;
    private final VisiteMapper mapper;

    @Override
    public VisiteDTO planifier(VisiteDTO dto) {
        Visite e = mapper.toEntity(dto);
        Annonce a = annonceRepo.findById(dto.getAnnonceId()).orElseThrow(NoSuchElementException::new);
        Utilisateur u = userRepo.findById(dto.getDemandeurId()).orElseThrow(NoSuchElementException::new);
        e.setAnnonce(a);
        e.setDemandeur(u);
        return mapper.toDto(repo.save(e));
    }

    @Override
    public void annuler(UUID visiteId) {
        repo.deleteById(visiteId);
    }

    @Transactional(readOnly = true)
    @Override
    public List<VisiteDTO> pourAnnonce(UUID annonceId) {
        return repo.findByAnnonceIdOrderByDateVisiteAsc(annonceId).stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<VisiteDTO> pourDemandeur(UUID utilisateurId) {
        return repo.findByDemandeurId(utilisateurId).stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public boolean existeA(DateRange range, UUID annonceId, UUID demandeurId) {
        return repo.findByAnnonceIdOrderByDateVisiteAsc(annonceId).stream()
                .anyMatch(v -> !v.getDateVisite().isBefore(range.debut()) && !v.getDateVisite().isAfter(range.fin()));
    }
}

