// com/immo/immo/mapper/annonce/VerificationMapper.java
package com.immo.immo.mapper.annonce;

import com.immo.immo.dto.annonce.VerificationDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.annonce.Verification;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface VerificationMapper {

    @Mapping(source = "utilisateur.id", target = "utilisateurId")
    VerificationDTO toDto(Verification e);

    @InheritInverseConfiguration
    @Mapping(target = "utilisateur", ignore = true)
    Verification toEntity(VerificationDTO d);
}
