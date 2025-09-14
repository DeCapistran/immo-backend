// com/immo/immo/mapper/recherche/RechercheSauvegardeeMapper.java
package com.immo.immo.mapper.recherche;

import com.immo.immo.dto.recherche.RechercheSauvegardeeDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.recherche.RechercheSauvegardee;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface RechercheSauvegardeeMapper {

    @Mapping(source = "utilisateur.id", target = "utilisateurId")
    RechercheSauvegardeeDTO toDto(RechercheSauvegardee e);

    @InheritInverseConfiguration
    @Mapping(target = "utilisateur", ignore = true)
    RechercheSauvegardee toEntity(RechercheSauvegardeeDTO d);
}
