package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

/** Teknelerde çalışan personel. Tablo: calisanlar */
@Entity
@Table(name = "calisanlar")
@Getter @Setter @NoArgsConstructor
public class Calisan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String ad;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String soyad;

    @NotBlank
    @Size(min = 11, max = 11)
    @Column(nullable = false, unique = true, length = 11, columnDefinition = "CHAR(11)")
    private String tcKimlikNo;

    @Column(length = 20)
    private String telefon;

    private LocalDate dogumTarihi;

    private LocalDate iseGirisTarihi;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "unvan_id", nullable = false)
    private Unvan unvan;

    /** Sisteme giriş yapabiliyorsa bağlı kullanıcı hesabı (ör. kaptan) */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kullanici_id", unique = true)
    private Kullanici kullanici;

    @Column(nullable = false)
    private Boolean aktifMi = true;
}
