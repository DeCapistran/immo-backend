// com/immo/immo/mapper/bien/DemandeMapper.java
package com.immo.immo.mapper.bien;

import com.immo.immo.dto.bien.DemandeDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.bien.Demande;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface DemandeMapper {

    @Mappings({
            @Mapping(source = "annonce.id",    target = "annonceId"),
            @Mapping(source = "expediteur.id", target = "expediteurId"),
            @Mapping(source = "statut",        target = "statut")
    })
    DemandeDTO toDto(Demande e);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "annonce", ignore = true),
            @Mapping(target = "expediteur", ignore = true)
    })
    Demande toEntity(DemandeDTO d);
}
