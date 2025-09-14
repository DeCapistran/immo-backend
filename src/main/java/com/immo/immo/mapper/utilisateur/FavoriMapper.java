// com/immo/immo/mapper/utilisateur/FavoriMapper.java
package com.immo.immo.mapper.utilisateur;

import com.immo.immo.dto.utilisateur.FavoriDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.utilisateur.Favori;
import com.immo.immo.modele.utilisateur.FavoriId;
import org.mapstruct.*;

import java.util.UUID;

@Mapper(config = GlobalMapperConfig.class)
public interface FavoriMapper {

    @Mappings({
            @Mapping(source = "id.utilisateurId", target = "utilisateurId"),
            @Mapping(source = "id.bienId",         target = "bienId")
    })
    FavoriDTO toDto(Favori e);

    // on ignore les associations, on construit juste l'id composite
    @Mapping(target = "utilisateur", ignore = true)
    @Mapping(target = "bien", ignore = true)
    @Mapping(target = "id", expression = "java(new FavoriId(d.getUtilisateurId(), d.getBienId()))")
    Favori toEntity(FavoriDTO d);

    // helpers si besoin ailleurs
    default Favori fromIds(UUID utilisateurId, UUID bienId) {
        Favori f = new Favori();
        f.setId(new FavoriId(utilisateurId, bienId));
        return f;
    }
}
