package com.immo.immo.mapper.bien;
import com.immo.immo.dto.bien.BienDTO;
import com.immo.immo.mapper.config.GlobalMapperConfig;
import com.immo.immo.modele.bien.Bien;
import org.mapstruct.*;


@Mapper(config = GlobalMapperConfig.class)
public interface BienMapper {

    @Mappings({
            @Mapping(source = "agent.id", target = "agentId"),
            @Mapping(source = "localisation", target = "localisation"),
            @Mapping(source = "typeBien", target = "typeBien"),

            // JSON → String (on garde le contenu tel quel)
            @Mapping(source = "equipements", target = "equipementsJson"),
            @Mapping(source = "services", target = "servicesJson"),

            // ✅ Image principale
            @Mapping(
                    target = "imagePrincipaleUrl",
                    expression = "java(entity.getImages() == null ? null : entity.getImages().stream()" +
                            ".filter(i -> Boolean.TRUE.equals(i.getImagePrincipale()))" +
                            ".findFirst().map(img -> img.getUrl()).orElse(null))"
            ),

            // ✅ Toutes les images
            @Mapping(
                    target = "images",
                    expression = "java(entity.getImages() == null ? java.util.Collections.emptyList() :" +
                            " entity.getImages().stream()" +
                            ".sorted(java.util.Comparator.comparingInt(img -> img.getOrdre() == null ? 0 : img.getOrdre()))" +
                            ".map(img -> img.getUrl())" +
                            ".toList())"
            ),

            // ✅ Prix
            @Mapping(
                    target = "prix",
                    expression = "java(entity.getAnnonce() != null && entity.getAnnonce().getPrix() != null ? " +
                            "entity.getAnnonce().getPrix().toPlainString() : null)"
            ),

            // ✅ Devise
            @Mapping(
                    target = "devise",
                    expression = "java(entity.getAnnonce() != null ? entity.getAnnonce().getCodeDevise() : null)"
            )
    })
    BienDTO toDto(Bien entity);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "agent", ignore = true),
            @Mapping(target = "localisation", ignore = true),
            @Mapping(target = "images", ignore = true),
            @Mapping(target = "annonce", ignore = true)
    })
    Bien toEntity(BienDTO dto);
}


