package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

/**
 * Çalışanın hangi teknede çalıştığı. Tablo: calisan_tekne_atamalari
 * bitisTarihi boş olan kayıt = şu anki teknesi. Tekne değişince eski kayda bitis_tarihi yazılır,
 * yeni kayıt eklenir (geçmiş korunur). "Aynı anda tek aktif tekne" kuralı servis katmanında kontrol edilmeli.
 */
@Entity
@Table(name = "calisan_tekne_atamalari",
        check = @CheckConstraint(name = "chk_atama_tarih",
                constraint = "bitis_tarihi IS NULL OR bitis_tarihi >= baslangic_tarihi"))
@Getter @Setter @NoArgsConstructor
public class CalisanTekneAtamasi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "calisan_id", nullable = false)
    private Calisan calisan;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tekne_id", nullable = false)
    private Tekne tekne;

    @NotNull
    @Column(nullable = false)
    private LocalDate baslangicTarihi;

    private LocalDate bitisTarihi;
}
