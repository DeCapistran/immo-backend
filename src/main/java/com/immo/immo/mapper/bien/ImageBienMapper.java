// com/immo/immo/mapper/bien/ImageBienMapper.java
package com.immo.immo.mapper.bien;

import com.immo.immo.dto.bien.ImageBienDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.bien.ImageBien;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface ImageBienMapper {

    @Mapping(source = "bien.id", target = "bienId")
    ImageBienDTO toDto(ImageBien e);

    @InheritInverseConfiguration
    @Mapping(target = "bien", ignore = true)
    ImageBien toEntity(ImageBienDTO d);
}
