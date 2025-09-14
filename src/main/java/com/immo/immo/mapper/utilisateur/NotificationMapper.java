// com/immo/immo/mapper/utilisateur/NotificationMapper.java
package com.immo.immo.mapper.utilisateur;

import com.immo.immo.dto.utilisateur.NotificationDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.utilisateur.Notification;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface NotificationMapper {

    @Mapping(source = "utilisateur.id", target = "utilisateurId")
    NotificationDTO toDto(Notification e);

    @InheritInverseConfiguration
    @Mapping(target = "utilisateur", ignore = true)
    Notification toEntity(NotificationDTO d);
}
