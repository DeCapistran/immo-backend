package com.immo.immo.repository.utilisateur;

import com.immo.immo.modele.utilisateur.Favori;
import com.immo.immo.modele.utilisateur.FavoriId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FavoriRepository extends JpaRepository<Favori, FavoriId> {
    List<Favori> findByIdUtilisateurId(UUID utilisateurId);
    List<Favori> findByIdBienId(UUID bienId);
    boolean existsByIdUtilisateurIdAndIdBienId(UUID utilisateurId, UUID bienId);
    long deleteByIdUtilisateurIdAndIdBienId(UUID utilisateurId, UUID bienId);
}
