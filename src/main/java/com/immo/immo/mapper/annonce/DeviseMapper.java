// com/immo/immo/mapper/annonce/DeviseMapper.java
package com.immo.immo.mapper.annonce;

import com.immo.immo.dto.annonce.DeviseDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.annonce.Devise;
import org.mapstruct.Mapper;

@Mapper(config = GlobalMapperConfig.class)
public interface DeviseMapper {
    DeviseDTO toDto(Devise e);
    Devise toEntity(DeviseDTO d);
}
