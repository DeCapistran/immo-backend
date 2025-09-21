package com.immo.immo.service.impl.utilisateur;

import com.immo.immo.dto.utilisateur.FavoriDTO;
import com.immo.immo.mapper.utilisateur.FavoriMapper;
import com.immo.immo.modele.bien.Bien;
import com.immo.immo.modele.utilisateur.Favori;
import com.immo.immo.modele.utilisateur.FavoriId;
import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.bien.BienRepository;
import com.immo.immo.repository.utilisateur.FavoriRepository;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.utilisateur.IFavoriService;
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
public class FavoriServiceImpl implements IFavoriService {

    private final FavoriRepository repo;
    private final UtilisateurRepository userRepo;
    private final BienRepository bienRepo;
    private final FavoriMapper mapper;

    @Override
    public FavoriDTO ajouter(UUID utilisateurId, UUID bienId) {
        FavoriId id = new FavoriId(utilisateurId, bienId);
        if (repo.existsById(id)) return mapper.toDto(repo.findById(id).orElseThrow(NoSuchElementException::new));
        Utilisateur u = userRepo.findById(utilisateurId).orElseThrow(NoSuchElementException::new);
        Bien b = bienRepo.findById(bienId).orElseThrow(NoSuchElementException::new);
        Favori f = new Favori();
        f.setId(id);
        f.setUtilisateur(u);
        f.setBien(b);
        f.setCreeLe(OffsetDateTime.now());
        return mapper.toDto(repo.save(f));
    }

    @Override
    public void retirer(UUID utilisateurId, UUID bienId) {
        repo.deleteById(new FavoriId(utilisateurId, bienId));
    }

    @Transactional(readOnly = true)
    @Override
    public boolean existe(UUID utilisateurId, UUID bienId) {
        return repo.existsById(new FavoriId(utilisateurId, bienId));
    }

    @Transactional(readOnly = true)
    @Override
    public List<FavoriDTO> listePourUtilisateur(UUID utilisateurId) {
        return repo.findByIdUtilisateurId(utilisateurId).stream().map(mapper::toDto).toList();
    }
}

