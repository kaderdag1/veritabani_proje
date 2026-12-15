package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

/** Ceza türleri ve varsayılan tutarları. Tablo: ceza_turleri */
@Entity
@Table(name = "ceza_turleri")
@Getter @Setter @NoArgsConstructor
public class CezaTuru {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(nullable = false, unique = true, length = 100)
    private String ad;

    @Column(columnDefinition = "TEXT")
    private String aciklama;

    @NotNull @PositiveOrZero
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal varsayilanTutar;
}
