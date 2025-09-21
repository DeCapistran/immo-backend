package com.immo.immo.service.impl.annonce;

import com.immo.immo.dto.annonce.DeviseDTO;
import com.immo.immo.mapper.annonce.DeviseMapper;
import com.immo.immo.modele.annonce.Devise;
import com.immo.immo.repository.annonce.DeviseRepository;
import com.immo.immo.service.annonce.IDeviseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional
public class DeviseServiceImpl implements IDeviseService {

    private final DeviseRepository repo;
    private final DeviseMapper mapper;

    @Override
    public DeviseDTO creer(DeviseDTO dto) {
        Devise e = mapper.toEntity(dto);
        return mapper.toDto(repo.save(e));
    }

    @Transactional(readOnly = true)
    @Override
    public DeviseDTO get(String code) {
        return mapper.toDto(repo.findById(code).orElseThrow(NoSuchElementException::new));
    }

    @Transactional(readOnly = true)
    @Override
    public List<DeviseDTO> lister() {
        return repo.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public void supprimer(String code) {
        repo.deleteById(code);
    }
}

