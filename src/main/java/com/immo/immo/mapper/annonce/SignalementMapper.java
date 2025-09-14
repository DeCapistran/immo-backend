// com/immo/immo/mapper/annonce/SignalementMapper.java
package com.immo.immo.mapper.annonce;

import com.immo.immo.dto.annonce.SignalementDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.annonce.Signalement;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface SignalementMapper {

    @Mappings({
            @Mapping(source = "auteur.id",  target = "auteurId"),
            @Mapping(source = "annonce.id", target = "annonceId")
    })
    SignalementDTO toDto(Signalement e);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "auteur", ignore = true),
            @Mapping(target = "annonce", ignore = true)
    })
    Signalement toEntity(SignalementDTO d);
}
