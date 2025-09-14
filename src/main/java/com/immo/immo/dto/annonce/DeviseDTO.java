package com.immo.immo.dto.annonce;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class DeviseDTO {
    private String code; // char(3)
    private String nom;
}
