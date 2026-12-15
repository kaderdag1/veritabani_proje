package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.backend.entity.enums.OdemeDurumu;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Denetim sonucunda kesilen cezalar. Tablo: cezalar */
@Entity
@Table(name = "cezalar")
@Getter @Setter @NoArgsConstructor
public class Ceza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "denetim_id", nullable = false)
    private LimanDenetimi denetim;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ceza_turu_id", nullable = false)
    private CezaTuru cezaTuru;

    @NotNull @PositiveOrZero
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal tutar;

    @Column(columnDefinition = "TEXT")
    private String aciklama;

    private LocalDate sonOdemeTarihi;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private OdemeDurumu odemeDurumu = OdemeDurumu.ODENMEDI;
}
