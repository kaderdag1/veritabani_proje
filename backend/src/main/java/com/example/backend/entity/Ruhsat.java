package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.backend.entity.enums.RuhsatDurumu;

import java.time.LocalDate;

/** Tekne av ruhsatları. Tablo: ruhsatlar */
@Entity
@Table(name = "ruhsatlar",
        check = @CheckConstraint(name = "chk_ruhsat_tarih", constraint = "bitis_tarihi >= verilis_tarihi"))
@Getter @Setter @NoArgsConstructor
public class Ruhsat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tekne_id", nullable = false)
    private Tekne tekne;

    @NotBlank
    @Column(nullable = false, unique = true, length = 50)
    private String ruhsatNo;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String ruhsatTuru;

    @NotNull
    @Column(nullable = false)
    private LocalDate verilisTarihi;

    @NotNull
    @Column(nullable = false)
    private LocalDate bitisTarihi;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private RuhsatDurumu durum = RuhsatDurumu.AKTIF;
}
