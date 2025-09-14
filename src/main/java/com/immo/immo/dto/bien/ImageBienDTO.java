package com.immo.immo.dto.bien;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ImageBienDTO {
    private UUID id;
    private UUID bienId;
    private String url;
    private Boolean imagePrincipale;
    private Integer ordre;
    private OffsetDateTime creeLe;
}
