package com.immo.immo.service.impl.annonce;

import com.immo.immo.dto.annonce.SignalementDTO;
import com.immo.immo.mapper.annonce.SignalementMapper;
import com.immo.immo.modele.annonce.Annonce;
import com.immo.immo.modele.annonce.Signalement;
import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.annonce.AnnonceRepository;
import com.immo.immo.repository.annonce.SignalementRepository;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.annonce.ISignalementService;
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
public class SignalementServiceImpl implements ISignalementService {

    private final SignalementRepository repo;
    private final AnnonceRepository annonceRepo;
    private final UtilisateurRepository userRepo;
    private final SignalementMapper mapper;

    @Override
    public SignalementDTO create(SignalementDTO dto) {
        Signalement e = mapper.toEntity(dto);
        Annonce a = annonceRepo.findById(dto.getAnnonceId()).orElseThrow(NoSuchElementException::new);
        e.setAnnonce(a);
        if (dto.getAuteurId() != null) {
            Utilisateur u = userRepo.findById(dto.getAuteurId()).orElseThrow(NoSuchElementException::new);
            e.setAuteur(u);
        }
        if (e.getCreeLe() == null) e.setCreeLe(OffsetDateTime.now());
        return mapper.toDto(repo.save(e));
    }

    @Transactional(readOnly = true)
    @Override
    public List<SignalementDTO> pourAnnonce(UUID annonceId) {
        return repo.findByAnnonceId(annonceId).stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<SignalementDTO> pourAuteur(UUID utilisateurId) {
        return repo.findByAuteurId(utilisateurId).stream().map(mapper::toDto).toList();
    }
}

