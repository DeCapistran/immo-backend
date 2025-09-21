package com.immo.immo.service.impl.recherche;

import com.immo.immo.dto.recherche.RechercheSauvegardeeDTO;
import com.immo.immo.mapper.recherche.RechercheSauvegardeeMapper;
import com.immo.immo.modele.recherche.RechercheSauvegardee;
import com.immo.immo.repository.recherche.RechercheSauvegardeeRepository;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.recherche.IRechercheSauvegardeeService;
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
public class RechercheSauvegardeeServiceImpl implements IRechercheSauvegardeeService {

    private final RechercheSauvegardeeRepository repo;
    private final UtilisateurRepository userRepo;
    private final RechercheSauvegardeeMapper mapper;

    @Override
    public RechercheSauvegardeeDTO creer(RechercheSauvegardeeDTO dto) {
        RechercheSauvegardee e = mapper.toEntity(dto);
        e.setUtilisateur(userRepo.findById(dto.getUtilisateurId()).orElseThrow(NoSuchElementException::new));
        if (e.getCreeLe() == null) e.setCreeLe(OffsetDateTime.now());
        return mapper.toDto(repo.save(e));
    }

    @Override
    public RechercheSauvegardeeDTO mettreAJour(UUID id, RechercheSauvegardeeDTO dto) {
        RechercheSauvegardee e = repo.findById(id).orElseThrow(NoSuchElementException::new);
        RechercheSauvegardee u = mapper.toEntity(dto);
        u.setId(e.getId());
        u.setUtilisateur(e.getUtilisateur()); // ne pas perdre l’association
        return mapper.toDto(repo.save(u));
    }

    @Override
    public void supprimer(UUID id) {
        repo.deleteById(id);
    }

    @Transactional(readOnly = true)
    @Override
    public List<RechercheSauvegardeeDTO> pourUtilisateur(UUID utilisateurId) {
        return repo.findByUtilisateurIdOrderByCreeLeDesc(utilisateurId).stream().map(mapper::toDto).toList();
    }

    @Override
    public void activerNotification(UUID id, boolean active) {
        RechercheSauvegardee r = repo.findById(id).orElseThrow(NoSuchElementException::new);
        r.setNotification(active);
    }
}

