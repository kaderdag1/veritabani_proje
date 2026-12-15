package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Seferde avlanan balıklar. Tablo: av_kayitlari */
@Entity
@Table(name = "av_kayitlari", indexes = @Index(name = "idx_av_kayitlari_sefer", columnList = "sefer_id"))
@Getter @Setter @NoArgsConstructor
public class AvKaydi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sefer_id", nullable = false)
    private Sefer sefer;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "balik_turu_id", nullable = false)
    private BalikTuru balikTuru;

    @NotNull @Positive
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal miktarKg;

    @Column(length = 100)
    private String avBolgesi;

    private LocalDateTime avZamani;
}
