package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Teknelerin sahip olması gereken belge türleri. Tablo: belge_turleri */
@Entity
@Table(name = "belge_turleri")
@Getter @Setter @NoArgsConstructor
public class BelgeTuru {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(nullable = false, unique = true, length = 100)
    private String ad;

    @Column(nullable = false)
    private Boolean zorunluMu = true;
}
