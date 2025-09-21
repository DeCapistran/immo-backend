package com.immo.immo.service.impl.utilisateur;

import com.immo.immo.dto.utilisateur.UtilisateurDTO;
import com.immo.immo.mapper.utilisateur.UtilisateurMapper;
import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.utilisateur.IUtilisateurService;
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
public class UtilisateurServiceImpl implements IUtilisateurService {

    private final UtilisateurRepository repo;
    private final UtilisateurMapper mapper;

    @Override
    public UtilisateurDTO creer(UtilisateurDTO dto) {
        Utilisateur e = mapper.toEntity(dto);
        return mapper.toDto(repo.save(e));
    }

    @Override
    public UtilisateurDTO mettreAJour(UUID id, UtilisateurDTO dto) {
        Utilisateur e = repo.findById(id).orElseThrow(NoSuchElementException::new);
        // MapStruct update: on remappe DTO -> entity puis on remet l’id
        Utilisateur updated = mapper.toEntity(dto);
        updated.setId(e.getId());
        return mapper.toDto(repo.save(updated));
    }

    @Transactional(readOnly = true)
    @Override
    public UtilisateurDTO get(UUID id) {
        return mapper.toDto(repo.findById(id).orElseThrow(NoSuchElementException::new));
    }

    @Transactional(readOnly = true)
    @Override
    public Page<UtilisateurDTO> lister(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Transactional(readOnly = true)
    @Override
    public UtilisateurDTO trouverParEmail(String email) {
        return repo.findByEmail(email).map(mapper::toDto).orElse(null);
    }

    @Override
    public void supprimer(UUID id) {
        repo.deleteById(id);
    }
}

