package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Haldeki alıcılar. Tablo: musteriler */
@Entity
@Table(name = "musteriler")
@Getter @Setter @NoArgsConstructor
public class Musteri {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(nullable = false, length = 150)
    private String adUnvan;

    @Size(max = 11)
    @Column(unique = true, length = 11)
    private String vergiNo;

    @Column(length = 20)
    private String telefon;

    @Column(columnDefinition = "TEXT")
    private String adres;
}
