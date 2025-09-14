// com/immo/immo/mapper/bien/VisiteMapper.java
package com.immo.immo.mapper.bien;

import com.immo.immo.dto.bien.VisiteDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.bien.Visite;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface VisiteMapper {

    @Mappings({
            @Mapping(source = "annonce.id",   target = "annonceId"),
            @Mapping(source = "demandeur.id", target = "demandeurId")
    })
    VisiteDTO toDto(Visite e);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "annonce", ignore = true),
            @Mapping(target = "demandeur", ignore = true)
    })
    Visite toEntity(VisiteDTO d);
}
