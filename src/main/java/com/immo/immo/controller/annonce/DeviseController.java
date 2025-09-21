package com.immo.immo.controller.annonce;

import com.immo.immo.dto.annonce.DeviseDTO;
import com.immo.immo.service.annonce.IDeviseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/api/devises") @RequiredArgsConstructor
public class DeviseController {
    private final IDeviseService service;

    @PostMapping public DeviseDTO creer(@RequestBody DeviseDTO dto) { return service.creer(dto); }
    @GetMapping("/{code}") public DeviseDTO get(@PathVariable String code) { return service.get(code); }
    @GetMapping public List<DeviseDTO> list() { return service.lister(); }
    @DeleteMapping("/{code}") public void del(@PathVariable String code) { service.supprimer(code); }
}

