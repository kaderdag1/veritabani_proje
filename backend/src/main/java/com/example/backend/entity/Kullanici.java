package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.backend.entity.enums.Rol;

import java.util.HashSet;
import java.util.Set;

/**
 * Sisteme giriş yapan kullanıcılar. Tablo: kullanicilar
 * Roller ayrı bir tabloda tutulur (kullanici_rolleri): bir kişi hem KAPTAN hem TEKNE_SAHIBI olabilir.
 */
@Entity
@Table(name = "kullanicilar")
@Getter @Setter @NoArgsConstructor
public class Kullanici {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(nullable = false, unique = true, length = 50)
    private String kullaniciAdi;

    @NotBlank
    @Column(nullable = false, length = 255)
    private String sifreHash;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String ad;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String soyad;

    @Column(length = 20)
    private String telefon;

    @Column(nullable = false)
    private Boolean aktifMi = true;

    /** kullanici_rolleri tablosu (kullanici_id, rol) */
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "kullanici_rolleri", joinColumns = @JoinColumn(name = "kullanici_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "rol", nullable = false, length = 20)
    private Set<Rol> roller = new HashSet<>();
}
