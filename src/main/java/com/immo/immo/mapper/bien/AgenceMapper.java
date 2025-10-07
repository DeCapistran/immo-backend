package com.immo.immo.mapper.bien;

import com.immo.immo.dto.bien.AgenceDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.bien.Agence;
import org.mapstruct.Mapper;

@Mapper(config = GlobalMapperConfig.class)
public interface AgenceMapper {
    AgenceDTO toDto(Agence e);
    Agence toEntity(AgenceDTO d);
}
