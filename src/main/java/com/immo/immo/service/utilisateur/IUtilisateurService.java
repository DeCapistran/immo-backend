package com.immo.immo.service.utilisateur;

import com.immo.immo.dto.utilisateur.UtilisateurDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface IUtilisateurService {
    UtilisateurDTO create(UtilisateurDTO dto);
    UtilisateurDTO update(UUID id, UtilisateurDTO dto);
    UtilisateurDTO get(UUID id);
    Page<UtilisateurDTO> find(Pageable pageable);
    UtilisateurDTO findByEmail(String email);
    void delete(UUID id);
}