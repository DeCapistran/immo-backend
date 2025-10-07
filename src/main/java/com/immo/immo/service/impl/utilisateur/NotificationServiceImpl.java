package com.immo.immo.service.impl.utilisateur;

import com.immo.immo.dto.utilisateur.NotificationDTO;
import com.immo.immo.mapper.utilisateur.NotificationMapper;
import com.immo.immo.modele.utilisateur.Notification;
import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.utilisateur.NotificationRepository;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import com.immo.immo.service.utilisateur.INotificationService;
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
public class NotificationServiceImpl implements INotificationService {

    private final NotificationRepository repo;
    private final UtilisateurRepository userRepo;
    private final NotificationMapper mapper;

    @Override
    public NotificationDTO create(NotificationDTO dto) {
        Notification e = mapper.toEntity(dto);
        Utilisateur u = userRepo.findById(dto.getUtilisateurId()).orElseThrow(NoSuchElementException::new);
        e.setUtilisateur(u);
        if (e.getCreeLe() == null) e.setCreeLe(OffsetDateTime.now());
        e.setLu(Boolean.FALSE.equals(dto.getLu()) ? false : e.getLu());
        return mapper.toDto(repo.save(e));
    }

    @Transactional(readOnly = true)
    @Override
    public List<NotificationDTO> listePourUtilisateur(UUID utilisateurId) {
        return repo.findByUtilisateurIdOrderByCreeLeDesc(utilisateurId).stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public long compterNonLues(UUID utilisateurId) {
        return repo.countByUtilisateurIdAndLuFalse(utilisateurId);
    }

    @Override
    public void marquerToutLu(UUID utilisateurId) {
        repo.findByUtilisateurIdOrderByCreeLeDesc(utilisateurId).forEach(n -> { n.setLu(true); });
    }

    @Override
    public void marquerLu(UUID notificationId) {
        Notification n = repo.findById(notificationId).orElseThrow(NoSuchElementException::new);
        n.setLu(true);
    }
}

