package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Tekne bakım kayıtları. Tablo: bakim_kayitlari */
@Entity
@Table(name = "bakim_kayitlari", indexes = @Index(name = "idx_bakim_tekne", columnList = "tekne_id"))
@Getter @Setter @NoArgsConstructor
public class BakimKaydi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tekne_id", nullable = false)
    private Tekne tekne;

    @NotNull
    @Column(nullable = false)
    private LocalDate bakimTarihi;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String bakimTuru;

    @Column(columnDefinition = "TEXT")
    private String aciklama;

    @PositiveOrZero
    @Column(precision = 12, scale = 2)
    private BigDecimal maliyet;

    @Column(length = 100)
    private String yapanFirma;

    /** Kaydı sisteme giren kullanıcı */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "giren_kullanici_id")
    private Kullanici girenKullanici;
}
