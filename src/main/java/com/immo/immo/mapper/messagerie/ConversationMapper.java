// com/immo/immo/mapper/messagerie/ConversationMapper.java
package com.immo.immo.mapper.messagerie;

import com.immo.immo.dto.messagerie.ConversationDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.messagerie.Conversation;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface ConversationMapper {

    @Mapping(source = "annonce.id", target = "annonceId")
    ConversationDTO toDto(Conversation e);

    @InheritInverseConfiguration
    @Mapping(target = "annonce", ignore = true)
    Conversation toEntity(ConversationDTO d);
}
