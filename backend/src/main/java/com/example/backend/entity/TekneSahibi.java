package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Tekne sahipleri (kişi veya firma). Tablo: tekne_sahipleri */
@Entity
@Table(name = "tekne_sahipleri")
@Getter @Setter @NoArgsConstructor
public class TekneSahibi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(nullable = false, length = 150)
    private String adSoyadVeyaFirma;

    @NotBlank
    @Size(max = 11)
    @Column(nullable = false, unique = true, length = 11)
    private String tcVeyaVergiNo;

    @Column(length = 20)
    private String telefon;

    @Column(columnDefinition = "TEXT")
    private String adres;

    /** Sisteme giriş yapabiliyorsa bağlı kullanıcı hesabı (opsiyonel) */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kullanici_id", unique = true)
    private Kullanici kullanici;
}
