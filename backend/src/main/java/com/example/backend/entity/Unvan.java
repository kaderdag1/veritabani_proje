package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Çalışan unvanları (ör. Kaptan, Tayfa, Makinist). Tablo: unvanlar */
@Entity
@Table(name = "unvanlar")
@Getter @Setter @NoArgsConstructor
public class Unvan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(nullable = false, unique = true, length = 50)
    private String ad;
}
