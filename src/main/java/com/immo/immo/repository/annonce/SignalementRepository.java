package com.immo.immo.repository.annonce;

import com.immo.immo.modele.annonce.Signalement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SignalementRepository extends JpaRepository<Signalement, UUID> {
    List<Signalement> findByAnnonceId(UUID annonceId);
    List<Signalement> findByAuteurId(UUID auteurId);
}
