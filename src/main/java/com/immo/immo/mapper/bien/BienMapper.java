// com/immo/immo/mapper/bien/BienMapper.java
package com.immo.immo.mapper.bien;

import com.immo.immo.dto.bien.BienDTO;
import com.immo.immo.modele.bien.Bien;
import org.mapstruct.*;

@Mapper(config = com.immo.immo.mapper.config.GlobalMapperConfig.class)
public interface BienMapper {

    @Mappings({
            @Mapping(source = "agent.id",       target = "agentId"),
            @Mapping(source = "localisation.id",target = "localisationId"),
            @Mapping(source = "typeBien",       target = "typeBien"),
            // JSON String -> DTO String (on garde tel quel)
            @Mapping(source = "equipements",    target = "equipementsJson"),
            @Mapping(source = "services",       target = "servicesJson"),
            @Mapping(target = "imagePrincipaleUrl",
                    expression = "java(entity.getImages()==null? null : entity.getImages().stream()" +
                            ".filter(i -> Boolean.TRUE.equals(i.getImagePrincipale()))" +
                            ".findFirst().map(img -> img.getUrl()).orElse(null))")
    })
    BienDTO toDto(Bien entity);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "agent", ignore = true),
            @Mapping(target = "localisation", ignore = true),
            @Mapping(target = "images", ignore = true),
            @Mapping(target = "annonce", ignore = true)
    })
    Bien toEntity(BienDTO d);
}
