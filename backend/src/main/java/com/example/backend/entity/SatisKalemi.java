package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

/** Satıştaki her kalem: hangi avdan, kaç kg, kaç TL. Tablo: satis_kalemleri */
@Entity
@Table(name = "satis_kalemleri", indexes = @Index(name = "idx_satis_kalemleri_satis", columnList = "satis_id"))
@Getter @Setter @NoArgsConstructor
public class SatisKalemi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "satis_id", nullable = false)
    private HalSatisi satis;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "av_kaydi_id", nullable = false)
    private AvKaydi avKaydi;

    @NotNull @Positive
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal miktarKg;

    @NotNull @Positive
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal birimFiyat;
}
