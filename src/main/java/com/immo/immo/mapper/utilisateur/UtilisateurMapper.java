// com/immo/immo/mapper/utilisateur/UtilisateurMapper.java
package com.immo.immo.mapper.utilisateur;

import com.immo.immo.dto.utilisateur.UtilisateurDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.utilisateur.Utilisateur;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface UtilisateurMapper {

    @Mappings({
            @Mapping(source = "agence.id", target = "agenceId"),
            @Mapping(source = "role", target = "role")
    })
    UtilisateurDTO toDto(Utilisateur e);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "agence", ignore = true), // set in service
            @Mapping(target = "notifications", ignore = true),
            @Mapping(target = "motDePasseHash", ignore = true) // jamais depuis DTO
    })
    Utilisateur toEntity(UtilisateurDTO d);
}
