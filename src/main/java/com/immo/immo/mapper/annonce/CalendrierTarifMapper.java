// com/immo/immo/mapper/annonce/CalendrierTarifMapper.java
package com.immo.immo.mapper.annonce;

import com.immo.immo.dto.annonce.CalendrierTarifDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.annonce.CalendrierTarif;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface CalendrierTarifMapper {

    @Mapping(source = "annonce.id", target = "annonceId")
    CalendrierTarifDTO toDto(CalendrierTarif e);

    @InheritInverseConfiguration
    @Mapping(target = "annonce", ignore = true)
    CalendrierTarif toEntity(CalendrierTarifDTO d);
}
