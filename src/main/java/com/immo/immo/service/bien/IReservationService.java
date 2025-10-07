package com.immo.immo.service.bien;

import com.immo.immo.dto.bien.ReservationDTO;

import java.util.List;
import java.util.UUID;

public interface IReservationService {
    ReservationDTO create(ReservationDTO dto); // doit vérifier chevauchement
    ReservationDTO annuler(UUID reservationId);
    List<ReservationDTO> pourAnnonce(UUID annonceId);
    List<ReservationDTO> pourVoyageur(UUID utilisateurId);
}
