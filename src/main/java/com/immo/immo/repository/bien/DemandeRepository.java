package com.immo.immo.repository.bien;

import com.immo.immo.modele.bien.Demande;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DemandeRepository extends JpaRepository<Demande, UUID> {
    List<Demande> findByAnnonceId(UUID annonceId);
    List<Demande> findByExpediteurId(UUID expediteurId);
}
