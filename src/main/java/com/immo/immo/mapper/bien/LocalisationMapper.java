// com/immo/immo/mapper/bien/LocalisationMapper.java
package com.immo.immo.mapper.bien;

import com.immo.immo.dto.bien.LocalisationDTO;
import com.immo.immo.modele.bien.Localisation;
import org.mapstruct.Mapper;

@Mapper(config = com.immo.immo.mapper.config.GlobalMapperConfig.class)
public interface LocalisationMapper {
    LocalisationDTO toDto(Localisation e);
    Localisation toEntity(LocalisationDTO d);
}
