package com.immo.immo.service.impl.bien;

import com.immo.immo.dto.bien.DemandeDTO;
import com.immo.immo.mapper.bien.DemandeMapper;
import com.immo.immo.modele.annonce.Annonce;
import com.immo.immo.modele.bien.Demande;
import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.annonce.AnnonceRepository;
import com.immo.immo.repository.bien.DemandeRepository;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.bien.IDemandeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class DemandeServiceImpl implements IDemandeService {

    private final DemandeRepository repo;
    private final AnnonceRepository annonceRepo;
    private final UtilisateurRepository userRepo;
    private final DemandeMapper mapper;

    @Override
    public DemandeDTO create(DemandeDTO dto) {
        Demande e = mapper.toEntity(dto);
        Annonce a = annonceRepo.findById(dto.getAnnonceId()).orElseThrow(NoSuchElementException::new);
        e.setAnnonce(a);
        if (dto.getExpediteurId() != null) {
            Utilisateur u = userRepo.findById(dto.getExpediteurId()).orElseThrow(NoSuchElementException::new);
            e.setExpediteur(u);
        }
        if (e.getCreeLe() == null) e.setCreeLe(OffsetDateTime.now());
        return mapper.toDto(repo.save(e));
    }

    @Override
    public DemandeDTO changerStatut(UUID demandeId, String statut) {
        Demande e = repo.findById(demandeId).orElseThrow(NoSuchElementException::new);
        e.setStatut(statut != null ? e.getStatut().valueOf(statut) : e.getStatut()); // si enum, à adapter
        e.setModifieLe(OffsetDateTime.now());
        return mapper.toDto(e);
    }

    @Transactional(readOnly = true)
    @Override
    public List<DemandeDTO> pourAnnonce(UUID annonceId) {
        return repo.findByAnnonceId(annonceId).stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<DemandeDTO> pourExpediteur(UUID utilisateurId) {
        return repo.findByExpediteurId(utilisateurId).stream().map(mapper::toDto).toList();
    }
}

