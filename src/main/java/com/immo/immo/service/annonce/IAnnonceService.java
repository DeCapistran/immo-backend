package com.immo.immo.service.annonce;

import com.immo.immo.dto.annonce.AnnonceDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface IAnnonceService {
    AnnonceDTO create(AnnonceDTO dto);
    AnnonceDTO update(UUID id, AnnonceDTO dto);
    AnnonceDTO get(UUID id);
    void delete(UUID id);

    AnnonceDTO publier(UUID id);
    AnnonceDTO archiver(UUID id);
    Page<AnnonceDTO> chercher(String statut, String typeAnnonce, Pageable pageable);
}
