// com/immo/immo/mapper/messagerie/ParticipantConversationMapper.java
package com.immo.immo.mapper.messagerie;

import com.immo.immo.dto.messagerie.ParticipantConversationDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.messagerie.ParticipantConversation;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface ParticipantConversationMapper {

    @Mappings({
            @Mapping(source = "id.conversationId", target = "conversationId"),
            @Mapping(source = "id.utilisateurId",  target = "utilisateurId")
    })
    ParticipantConversationDTO toDto(ParticipantConversation e);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "conversation", ignore = true),
            @Mapping(target = "utilisateur",  ignore = true),
            @Mapping(target = "id", expression = "java(new ParticipantConversationId(d.getConversationId(), d.getUtilisateurId()))")
    })
    ParticipantConversation toEntity(ParticipantConversationDTO d);
}
