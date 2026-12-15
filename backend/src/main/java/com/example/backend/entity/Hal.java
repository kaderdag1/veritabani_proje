package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Balık halleri. Tablo: haller */
@Entity
@Table(name = "haller", uniqueConstraints = @UniqueConstraint(columnNames = {"ad", "il"}))
@Getter @Setter @NoArgsConstructor
public class Hal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String ad;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String il;

    @Column(columnDefinition = "TEXT")
    private String adres;
}
