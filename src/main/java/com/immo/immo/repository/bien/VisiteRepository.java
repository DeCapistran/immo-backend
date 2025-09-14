package com.immo.immo.repository.bien;

import com.immo.immo.modele.bien.Visite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface VisiteRepository extends JpaRepository<Visite, UUID> {
    List<Visite> findByAnnonceIdOrderByDateVisiteAsc(UUID annonceId);
    List<Visite> findByDemandeurId(UUID demandeurId);
}
