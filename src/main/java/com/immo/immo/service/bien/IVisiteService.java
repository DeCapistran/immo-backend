package com.immo.immo.service.bien;

import com.immo.immo.dto.bien.VisiteDTO;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public interface IVisiteService {
    VisiteDTO planifier(VisiteDTO dto);
    void annuler(UUID visiteId);
    List<VisiteDTO> pourAnnonce(UUID annonceId);
    List<VisiteDTO> pourDemandeur(UUID utilisateurId);
    boolean existeA(DateRange range, UUID annonceId, UUID demandeurId);

    record DateRange(OffsetDateTime debut, OffsetDateTime fin) {}
}
