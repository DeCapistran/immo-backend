package com.immo.immo.service.utilisateur;

import com.immo.immo.dto.utilisateur.NotificationDTO;

import java.util.List;
import java.util.UUID;

public interface INotificationService {
    NotificationDTO create(NotificationDTO dto);
    List<NotificationDTO> listePourUtilisateur(UUID utilisateurId);
    long compterNonLues(UUID utilisateurId);
    void marquerToutLu(UUID utilisateurId);
    void marquerLu(UUID notificationId);
}