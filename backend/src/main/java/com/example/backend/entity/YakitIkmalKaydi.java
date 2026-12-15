package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.backend.entity.enums.YakitTuru;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Yakıt alımları. Tablo: yakit_ikmal_kayitlari */
@Entity
@Table(name = "yakit_ikmal_kayitlari", indexes = @Index(name = "idx_yakit_tekne", columnList = "tekne_id"))
@Getter @Setter @NoArgsConstructor
public class YakitIkmalKaydi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tekne_id", nullable = false)
    private Tekne tekne;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sefer_id")
    private Sefer sefer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "liman_id")
    private Liman liman;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime ikmalTarihi;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private YakitTuru yakitTuru;

    @NotNull @Positive
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal miktarLitre;

    @PositiveOrZero
    @Column(precision = 10, scale = 2)
    private BigDecimal birimFiyat;
}
