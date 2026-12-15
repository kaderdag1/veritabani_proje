package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

/** Tekneler. Tablo: tekneler */
@Entity
@Table(name = "tekneler")
@Getter @Setter @NoArgsConstructor
public class Tekne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String ad;

    @NotBlank
    @Column(nullable = false, unique = true, length = 30)
    private String baglamaKutukNo;

    @Column(length = 30)
    private String tekneTipi;

    @Positive
    @Column(precision = 5, scale = 2)
    private BigDecimal boyM;

    @Positive
    private Integer motorGucuHp;

    @Min(1900) @Max(2100)
    private Short yapimYili;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sahip_id", nullable = false)
    private TekneSahibi sahip;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bagli_liman_id", nullable = false)
    private Liman bagliLiman;
}
