package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.backend.entity.enums.SevkiyatDurumu;

import java.time.LocalDateTime;

/** Limandan hale yapılan taşıma. Tablo: sevkiyatlar */
@Entity
@Table(name = "sevkiyatlar",
        indexes = @Index(name = "idx_sevkiyatlar_hal", columnList = "varis_hal_id"),
        check = @CheckConstraint(name = "chk_sevkiyat_zaman",
                constraint = "varis_zamani IS NULL OR cikis_zamani IS NULL OR varis_zamani >= cikis_zamani"))
@Getter @Setter @NoArgsConstructor
public class Sevkiyat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cikis_liman_id", nullable = false)
    private Liman cikisLiman;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "varis_hal_id", nullable = false)
    private Hal varisHal;

    @NotBlank
    @Column(nullable = false, length = 15)
    private String aracPlaka;

    @Column(length = 100)
    private String soforAdi;

    private LocalDateTime cikisZamani;

    private LocalDateTime tahminiVaris;

    private LocalDateTime varisZamani;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private SevkiyatDurumu durum = SevkiyatDurumu.HAZIRLANIYOR;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kaydeden_kullanici_id")
    private Kullanici kaydedenKullanici;
}
