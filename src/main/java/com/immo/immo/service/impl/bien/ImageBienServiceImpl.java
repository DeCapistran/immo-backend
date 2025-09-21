package com.immo.immo.service.impl.bien;

import com.immo.immo.dto.bien.ImageBienDTO;
import com.immo.immo.mapper.bien.ImageBienMapper;
import com.immo.immo.modele.bien.Bien;
import com.immo.immo.modele.bien.ImageBien;
import com.immo.immo.repository.bien.BienRepository;
import com.immo.immo.repository.bien.ImageBienRepository;
import com.immo.immo.service.bien.IImageBienService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ImageBienServiceImpl implements IImageBienService {

    private final ImageBienRepository repo;
    private final BienRepository bienRepo;
    private final ImageBienMapper mapper;

    @Override
    public ImageBienDTO ajouter(ImageBienDTO dto) {
        ImageBien e = mapper.toEntity(dto);
        Bien b = bienRepo.findById(dto.getBienId()).orElseThrow(NoSuchElementException::new);
        e.setBien(b);
        return mapper.toDto(repo.save(e));
    }

    @Override
    public void supprimer(UUID imageId) {
        repo.deleteById(imageId);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ImageBienDTO> imagesDuBien(UUID bienId) {
        return repo.findByBienIdOrderByOrdreAsc(bienId).stream().map(mapper::toDto).toList();
    }

    @Override
    public void definirPrincipale(UUID bienId, UUID imageId) {
        List<ImageBien> images = repo.findByBienIdOrderByOrdreAsc(bienId);
        for (ImageBien img : images) {
            img.setImagePrincipale(img.getId().equals(imageId));
        }
    }
}

