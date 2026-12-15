package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/** DenetimBelgeKontrolu için birleşik anahtar: (denetim_id, belge_turu_id) */
@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class DenetimBelgeKontroluId implements Serializable {

    private Integer denetimId;

    private Integer belgeTuruId;
}
