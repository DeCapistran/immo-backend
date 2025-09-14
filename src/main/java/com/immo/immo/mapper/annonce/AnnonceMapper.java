// com/immo/immo/mapper/annonce/AnnonceMapper.java
package com.immo.immo.mapper.annonce;

import com.immo.immo.dto.annonce.AnnonceDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.annonce.Annonce;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface AnnonceMapper {

    @Mappings({
            @Mapping(source = "bien.id",          target = "bienId"),
            @Mapping(source = "typeAnnonce",      target = "typeAnnonce"),
            @Mapping(source = "statut",           target = "statut"),
            @Mapping(source = "periode",          target = "periode"),
            @Mapping(source = "politiqueAnnulation", target = "politiqueAnnulation"),
            @Mapping(source = "reglesMaison",     target = "reglesMaison")
    })
    AnnonceDTO toDto(Annonce e);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "bien", ignore = true)
    })
    Annonce toEntity(AnnonceDTO d);
}
