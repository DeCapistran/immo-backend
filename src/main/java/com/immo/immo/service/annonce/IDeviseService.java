package com.immo.immo.service.annonce;

import com.immo.immo.dto.annonce.DeviseDTO;

import java.util.List;

public interface IDeviseService {
    DeviseDTO creer(DeviseDTO dto);
    DeviseDTO get(String code);
    List<DeviseDTO> lister();
    void supprimer(String code);
}
