// com/immo/immo/mapper/messagerie/MessageMapper.java
package com.immo.immo.mapper.messagerie;

import com.immo.immo.dto.messagerie.MessageDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.messagerie.Message;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface MessageMapper {

    @Mappings({
            @Mapping(source = "conversation.id", target = "conversationId"),
            @Mapping(source = "expediteur.id",   target = "expediteurId")
    })
    MessageDTO toDto(Message e);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "conversation", ignore = true),
            @Mapping(target = "expediteur",   ignore = true)
    })
    Message toEntity(MessageDTO d);
}
