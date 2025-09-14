// com/immo/immo/mapper/bien/ReservationMapper.java
package com.immo.immo.mapper.bien;

import com.immo.immo.dto.bien.ReservationDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.bien.Reservation;
import org.mapstruct.*;

@Mapper(config = GlobalMapperConfig.class)
public interface ReservationMapper {

    @Mappings({
            @Mapping(source = "annonce.id",   target = "annonceId"),
            @Mapping(source = "voyageur.id",  target = "voyageurId"),
            @Mapping(source = "statut",       target = "statut"),
            @Mapping(source = "statutPaiement", target = "statutPaiement")
    })
    ReservationDTO toDto(Reservation e);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "annonce", ignore = true),
            @Mapping(target = "voyageur", ignore = true)
    })
    Reservation toEntity(ReservationDTO d);
}
