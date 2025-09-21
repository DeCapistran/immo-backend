package com.immo.immo.service.impl.annonce;

import com.immo.immo.dto.annonce.VerificationDTO;
import com.immo.immo.mapper.annonce.VerificationMapper;
import com.immo.immo.modele.annonce.Verification;
import com.immo.immo.modele.enums.StatutReservation;
import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.annonce.VerificationRepository;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.annonce.IVerificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class VerificationServiceImpl implements IVerificationService {

    private final VerificationRepository repo;
    private final UtilisateurRepository userRepo;
    private final VerificationMapper mapper;

    @Override
    public VerificationDTO creer(VerificationDTO dto) {
        Verification e = mapper.toEntity(dto);
        Utilisateur u = userRepo.findById(dto.getUtilisateurId()).orElseThrow(NoSuchElementException::new);
        e.setUtilisateur(u);
        if (e.getCreeLe() == null) e.setCreeLe(OffsetDateTime.now());
        if (e.getStatut() == null) e.setStatut(StatutReservation.EN_ATTENTE);
        return mapper.toDto(repo.save(e));
    }

    @Transactional(readOnly = true)
    @Override
    public VerificationDTO get(UUID id) {
        return mapper.toDto(repo.findById(id).orElseThrow(NoSuchElementException::new));
    }

    @Override
    public void supprimer(UUID id) {
        repo.deleteById(id);
    }

    @Transactional(readOnly = true)
    @Override
    public List<VerificationDTO> pourUtilisateur(UUID utilisateurId) {
        return repo.findByUtilisateurId(utilisateurId).stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<VerificationDTO> parStatut(String statut) {
        // ajoute une méthode dans repo si besoin : findByStatut(String)
        return repo.findAll().stream().filter(v -> v.getStatut().name().equals(statut)).map(mapper::toDto).toList();
    }

    @Override
    public VerificationDTO changerStatut(UUID id, String nouveauStatut) {
        Verification v = repo.findById(id).orElseThrow(NoSuchElementException::new);
        v.setStatut(v.getStatut().valueOf(nouveauStatut)); // adapte à ton enum
        v.setValideLe("APPROUVEE".equalsIgnoreCase(nouveauStatut) ? OffsetDateTime.now() : null);
        return mapper.toDto(v);
    }

    @Override
    public VerificationDTO mettreAJourMeta(UUID id, Map<String, Object> meta) {
        Verification v = repo.findById(id).orElseThrow(NoSuchElementException::new);
        v.setMeta(meta);
        return mapper.toDto(v);
    }
}

