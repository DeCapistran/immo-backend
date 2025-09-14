package com.immo.immo.repository.annonce;

import com.immo.immo.modele.annonce.Avis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AvisRepository extends JpaRepository<Avis, UUID> {
    List<Avis> findByAgentId(UUID agentId);
    List<Avis> findByAgenceId(UUID agenceId);
    List<Avis> findByAuteurId(UUID auteurId);
}
