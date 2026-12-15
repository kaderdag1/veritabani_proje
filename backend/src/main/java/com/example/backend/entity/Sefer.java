package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.backend.entity.enums.SeferDurumu;

import java.time.LocalDateTime;

/** Teknelerin denize çıkışları. Tablo: seferler */
@Entity
@Table(name = "seferler",
        indexes = @Index(name = "idx_seferler_tekne", columnList = "tekne_id"),
        check = @CheckConstraint(name = "chk_sefer_zaman",
                constraint = "donus_zamani IS NULL OR donus_zamani > cikis_zamani"))
@Getter @Setter @NoArgsConstructor
public class Sefer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tekne_id", nullable = false)
    private Tekne tekne;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "kaptan_id", nullable = false)
    private Calisan kaptan;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cikis_liman_id", nullable = false)
    private Liman cikisLiman;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donus_liman_id")
    private Liman donusLiman;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime cikisZamani;

    private LocalDateTime donusZamani;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private SeferDurumu durum = SeferDurumu.PLANLANDI;
}
