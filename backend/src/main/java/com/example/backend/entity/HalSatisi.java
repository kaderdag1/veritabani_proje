package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

/** Haldeki satış işlemi (fiş başlığı). Tablo: hal_satislari */
@Entity
@Table(name = "hal_satislari")
@Getter @Setter @NoArgsConstructor
public class HalSatisi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hal_id", nullable = false)
    private Hal hal;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "musteri_id", nullable = false)
    private Musteri musteri;

    /** Satışı yapan hal görevlisi */
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hal_gorevlisi_id", nullable = false)
    private Kullanici halGorevlisi;

    @Column(nullable = false)
    private LocalDateTime satisZamani = LocalDateTime.now();
}
