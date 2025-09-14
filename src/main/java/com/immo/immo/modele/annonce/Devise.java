package com.immo.immo.modele.annonce;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "devises")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Devise {

    @Id @EqualsAndHashCode.Include
    @Column(length = 3, columnDefinition = "char(3)")
    @JdbcTypeCode(SqlTypes.CHAR)
    private String code; // ISO ex: XOF, NGN

    @Column(nullable = false)
    private String nom;
}
