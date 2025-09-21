package com.immo.immo.service.bien;

import com.immo.immo.dto.bien.ImageBienDTO;

import java.util.List;
import java.util.UUID;

public interface IImageBienService {
    ImageBienDTO ajouter(ImageBienDTO dto);
    void supprimer(UUID imageId);
    List<ImageBienDTO> imagesDuBien(UUID bienId);
    void definirPrincipale(UUID bienId, UUID imageId);
}
