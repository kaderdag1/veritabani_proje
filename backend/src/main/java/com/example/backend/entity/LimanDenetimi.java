package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.backend.entity.enums.DenetimSonucu;

import java.time.LocalDateTime;

/** Liman denetçisinin tekne denetimleri. Tablo: liman_denetimleri */
@Entity
@Table(name = "liman_denetimleri", indexes = @Index(name = "idx_denetimler_tekne", columnList = "tekne_id"))
@Getter @Setter @NoArgsConstructor
public class LimanDenetimi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tekne_id", nullable = false)
    private Tekne tekne;

    /** Denetimi yapan kullanıcı (DENETCI rolü) */
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "denetci_id", nullable = false)
    private Kullanici denetci;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "liman_id", nullable = false)
    private Liman liman;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime denetimZamani;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ruhsat_id")
    private Ruhsat ruhsat;

    private Boolean ruhsatGecerliMi;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private DenetimSonucu sonuc;

    @Column(columnDefinition = "TEXT")
    private String notlar;
}
