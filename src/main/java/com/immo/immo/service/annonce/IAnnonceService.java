package com.immo.immo.service.annonce;

import com.immo.immo.dto.annonce.AnnonceDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface IAnnonceService {
    AnnonceDTO creer(AnnonceDTO dto);
    AnnonceDTO mettreAJour(UUID id, AnnonceDTO dto);
    AnnonceDTO get(UUID id);
    void supprimer(UUID id);

    AnnonceDTO publier(UUID id);
    AnnonceDTO archiver(UUID id);
    Page<AnnonceDTO> chercher(String statut, String typeAnnonce, Pageable pageable);
}
