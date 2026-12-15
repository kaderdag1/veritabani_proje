package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.backend.entity.enums.HavaUygunluk;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Sefer için alınan hava durumu raporları. Tablo: hava_durumu_raporlari */
@Entity
@Table(name = "hava_durumu_raporlari")
@Getter @Setter @NoArgsConstructor
public class HavaDurumuRaporu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sefer_id", nullable = false)
    private Sefer sefer;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime raporZamani;

    @PositiveOrZero
    @Column(precision = 5, scale = 1)
    private BigDecimal ruzgarHiziKnot;

    @PositiveOrZero
    @Column(precision = 4, scale = 1)
    private BigDecimal dalgaYuksekligiM;

    @Column(precision = 4, scale = 1)
    private BigDecimal sicaklikC;

    @PositiveOrZero
    @Column(precision = 5, scale = 1)
    private BigDecimal gorusMesafesiKm;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private HavaUygunluk uygunluk;

    @Column(length = 50)
    private String kaynak;
}
