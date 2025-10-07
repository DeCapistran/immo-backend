package com.immo.immo.service.impl.bien;

import com.immo.immo.dto.bien.ReservationDTO;
import com.immo.immo.mapper.bien.ReservationMapper;
import com.immo.immo.modele.annonce.Annonce;
import com.immo.immo.modele.bien.Reservation;
import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.annonce.AnnonceRepository;
import com.immo.immo.repository.bien.ReservationRepository;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.bien.IReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository repo;
    private final AnnonceRepository annonceRepo;
    private final UtilisateurRepository userRepo;
    private final ReservationMapper mapper;

    @Override
    public ReservationDTO create(ReservationDTO dto) {
        Reservation e = mapper.toEntity(dto);
        Annonce a = annonceRepo.findById(dto.getAnnonceId()).orElseThrow(NoSuchElementException::new);
        Utilisateur v = userRepo.findById(dto.getVoyageurId()).orElseThrow(NoSuchElementException::new);
        // Vérification chevauchement (applicative)
        var chev = repo.findByAnnonceIdAndDateArriveeLessThanAndDateDepartGreaterThan(
                dto.getAnnonceId(), dto.getDateDepart(), dto.getDateArrivee());
        if (!chev.isEmpty()) throw new IllegalStateException("Chevauchement de réservation");

        e.setAnnonce(a);
        e.setVoyageur(v);
        if (e.getCreeLe() == null) e.setCreeLe(OffsetDateTime.now());
        return mapper.toDto(repo.save(e));
    }

    @Override
    public ReservationDTO annuler(UUID reservationId) {
        Reservation r = repo.findById(reservationId).orElseThrow(NoSuchElementException::new);
        // à adapter selon ton enum/statut
        r.setStatut(com.immo.immo.modele.enums.StatutReservation.ANNULEE);
        r.setModifieLe(OffsetDateTime.now());
        return mapper.toDto(r);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ReservationDTO> pourAnnonce(UUID annonceId) {
        return repo.findByAnnonceId(annonceId).stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<ReservationDTO> pourVoyageur(UUID utilisateurId) {
        return repo.findByVoyageurId(utilisateurId).stream().map(mapper::toDto).toList();
    }
}

