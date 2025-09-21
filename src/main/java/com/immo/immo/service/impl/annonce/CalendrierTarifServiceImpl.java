package com.immo.immo.service.impl.annonce;

import com.immo.immo.dto.annonce.CalendrierTarifDTO;
import com.immo.immo.mapper.annonce.CalendrierTarifMapper;
import com.immo.immo.modele.annonce.CalendrierTarif;
import com.immo.immo.modele.annonce.Annonce;
import com.immo.immo.repository.annonce.AnnonceRepository;
import com.immo.immo.repository.annonce.CalendrierTarifRepository;
import com.immo.immo.service.annonce.ICalendrierTarifService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CalendrierTarifServiceImpl implements ICalendrierTarifService {

    private final CalendrierTarifRepository repo;
    private final AnnonceRepository annonceRepo;
    private final CalendrierTarifMapper mapper;

    @Override
    public CalendrierTarifDTO definirJour(CalendrierTarifDTO dto) {
        Annonce a = annonceRepo.findById(dto.getAnnonceId()).orElseThrow(NoSuchElementException::new);
        CalendrierTarif e = mapper.toEntity(dto);
        e.setAnnonce(a);
        return mapper.toDto(repo.save(e));
    }

    @Transactional(readOnly = true)
    @Override
    public List<CalendrierTarifDTO> plage(UUID annonceId, LocalDate du, LocalDate au) {
        return repo.findByAnnonceIdAndJourBetween(annonceId, du, au).stream().map(mapper::toDto).toList();
    }

    @Override
    public void supprimer(UUID calendrierTarifId) {
        repo.deleteById(calendrierTarifId);
    }
}

