package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Limanlar. Tablo: limanlar */
@Entity
@Table(name = "limanlar", uniqueConstraints = @UniqueConstraint(columnNames = {"ad", "il"}))
@Getter @Setter @NoArgsConstructor
public class Liman {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String ad;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String il;

    @Column(length = 50)
    private String ilce;
}
