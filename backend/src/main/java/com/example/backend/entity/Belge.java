package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

/** Teknelere ait belgeler. Tablo: belgeler */
@Entity
@Table(name = "belgeler",
        uniqueConstraints = @UniqueConstraint(columnNames = {"belge_turu_id", "belge_no"}),
        indexes = @Index(name = "idx_belgeler_tekne", columnList = "tekne_id"),
        check = @CheckConstraint(name = "chk_belge_tarih",
                constraint = "gecerlilik_bitis_tarihi IS NULL OR gecerlilik_bitis_tarihi >= verilis_tarihi"))
@Getter @Setter @NoArgsConstructor
public class Belge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tekne_id", nullable = false)
    private Tekne tekne;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "belge_turu_id", nullable = false)
    private BelgeTuru belgeTuru;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String belgeNo;

    @NotNull
    @Column(nullable = false)
    private LocalDate verilisTarihi;

    private LocalDate gecerlilikBitisTarihi;
}
