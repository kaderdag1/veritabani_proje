package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/** SevkiyatKalemi için birleşik anahtar: (sevkiyat_id, av_kaydi_id) */
@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class SevkiyatKalemiId implements Serializable {

    private Integer sevkiyatId;

    private Integer avKaydiId;
}
