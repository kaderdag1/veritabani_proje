package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

/** Sevkiyatla hangi avdan ne kadar balık taşındı. Tablo: sevkiyat_kalemleri */
@Entity
@Table(name = "sevkiyat_kalemleri")
@Getter @Setter @NoArgsConstructor
public class SevkiyatKalemi {

    @EmbeddedId
    private SevkiyatKalemiId id = new SevkiyatKalemiId();

    @MapsId("sevkiyatId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sevkiyat_id")
    private Sevkiyat sevkiyat;

    @MapsId("avKaydiId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "av_kaydi_id")
    private AvKaydi avKaydi;

    @NotNull @Positive
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal miktarKg;
}
