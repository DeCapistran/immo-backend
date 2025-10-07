package com.immo.immo.service.annonce;

import com.immo.immo.dto.annonce.DeviseDTO;

import java.util.List;

public interface IDeviseService {
    DeviseDTO create(DeviseDTO dto);
    DeviseDTO get(String code);
    List<DeviseDTO> find();
    void delete(String code);
}
