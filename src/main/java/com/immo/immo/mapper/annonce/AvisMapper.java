// com/immo/immo/mapper/annonce/AvisMapper.java
package com.immo.immo.mapper.annonce;

import com.immo.immo.dto.annonce.AvisDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.annonce.Avis;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface AvisMapper {

    @Mappings({
            @Mapping(source = "auteur.id", target = "auteurId"),
            @Mapping(source = "agent.id",  target = "agentId"),
            @Mapping(source = "agence.id", target = "agenceId")
    })
    AvisDTO toDto(Avis e);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "auteur", ignore = true),
            @Mapping(target = "agent",  ignore = true),
            @Mapping(target = "agence", ignore = true)
    })
    Avis toEntity(AvisDTO d);
}
