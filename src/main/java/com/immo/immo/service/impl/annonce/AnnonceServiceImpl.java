package com.immo.immo.service.impl.annonce;

import com.immo.immo.dto.annonce.AnnonceDTO;
import com.immo.immo.mapper.annonce.AnnonceMapper;
import com.immo.immo.modele.annonce.Annonce;
import com.immo.immo.modele.bien.Bien;
import com.immo.immo.modele.enums.StatutAnnonce;
import com.immo.immo.repository.annonce.AnnonceRepository;
import com.immo.immo.repository.bien.BienRepository;
import com.immo.immo.service.annonce.IAnnonceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AnnonceServiceImpl implements IAnnonceService {

    private final AnnonceRepository repo;
    private final BienRepository bienRepo;
    private final AnnonceMapper mapper;

    @Override
    public AnnonceDTO creer(AnnonceDTO dto) {
        Annonce e = mapper.toEntity(dto);
        Bien b = bienRepo.findById(dto.getBienId()).orElseThrow(NoSuchElementException::new);
        e.setBien(b);
        return mapper.toDto(repo.save(e));
    }

    @Override
    public AnnonceDTO mettreAJour(UUID id, AnnonceDTO dto) {
        Annonce e = repo.findById(id).orElseThrow(NoSuchElementException::new);
        Annonce updated = mapper.toEntity(dto);
        updated.setId(e.getId());
        if (dto.getBienId() != null) {
            updated.setBien(bienRepo.findById(dto.getBienId()).orElseThrow(NoSuchElementException::new));
        } else {
            updated.setBien(e.getBien());
        }
        return mapper.toDto(repo.save(updated));
    }

    @Transactional(readOnly = true)
    @Override
    public AnnonceDTO get(UUID id) {
        return mapper.toDto(repo.findById(id).orElseThrow(NoSuchElementException::new));
    }

    @Override
    public void supprimer(UUID id) {
        repo.deleteById(id);
    }

    @Override
    public AnnonceDTO publier(UUID id) {
        Annonce a = repo.findById(id).orElseThrow(NoSuchElementException::new);
        a.setStatut(StatutAnnonce.ACTIVE);
        a.setPublieLe(OffsetDateTime.now());
        return mapper.toDto(a);
    }

    @Override
    public AnnonceDTO archiver(UUID id) {
        Annonce a = repo.findById(id).orElseThrow(NoSuchElementException::new);
        a.setStatut(StatutAnnonce.ARCHIVEE);
        return mapper.toDto(a);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<AnnonceDTO> chercher(String statut, String typeAnnonce, Pageable pageable) {
        if (statut != null && typeAnnonce != null) {
            return repo.findByStatutAndTypeAnnonce(statut, typeAnnonce, pageable).map(mapper::toDto);
        } else if (statut != null) {
            return repo.findByStatut(statut, pageable).map(mapper::toDto);
        } else if (typeAnnonce != null) {
            return repo.findByTypeAnnonce(typeAnnonce, pageable).map(mapper::toDto);
        }
        return repo.findAll(pageable).map(mapper::toDto);
    }
}

