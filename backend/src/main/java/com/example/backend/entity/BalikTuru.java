package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Balık türleri ve av kuralları. Tablo: balik_turleri */
@Entity
@Table(name = "balik_turleri")
@Getter @Setter @NoArgsConstructor
public class BalikTuru {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(nullable = false, unique = true, length = 50)
    private String ad;

    @Column(length = 100)
    private String latinceAd;

    @Positive
    @Column(precision = 5, scale = 1)
    private BigDecimal minAvBoyuCm;

    private LocalDate avYasagiBaslangic;

    private LocalDate avYasagiBitis;
}
