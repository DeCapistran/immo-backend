package com.immo.immo.repository.annonce;

import com.immo.immo.modele.annonce.CalendrierTarif;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface CalendrierTarifRepository extends JpaRepository<CalendrierTarif, UUID> {
    List<CalendrierTarif> findByAnnonceIdAndJourBetween(UUID annonceId, LocalDate start, LocalDate end);
    List<CalendrierTarif> findByAnnonceId(UUID annonceId);
}
