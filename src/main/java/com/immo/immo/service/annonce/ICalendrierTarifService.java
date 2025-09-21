package com.immo.immo.service.annonce;

import com.immo.immo.dto.annonce.CalendrierTarifDTO;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface ICalendrierTarifService {
    CalendrierTarifDTO definirJour(CalendrierTarifDTO dto);
    List<CalendrierTarifDTO> plage(UUID annonceId, LocalDate du, LocalDate au);
    void supprimer(UUID calendrierTarifId);
}
