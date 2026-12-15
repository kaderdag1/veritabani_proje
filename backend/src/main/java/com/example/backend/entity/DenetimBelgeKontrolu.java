package com.example.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.backend.entity.enums.BelgeKontrolDurumu;

/** Bir denetimde her belge türünün kontrol sonucu. Tablo: denetim_belge_kontrolleri */
@Entity
@Table(name = "denetim_belge_kontrolleri")
@Getter @Setter @NoArgsConstructor
public class DenetimBelgeKontrolu {

    @EmbeddedId
    private DenetimBelgeKontroluId id = new DenetimBelgeKontroluId();

    @MapsId("denetimId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "denetim_id")
    private LimanDenetimi denetim;

    @MapsId("belgeTuruId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "belge_turu_id")
    private BelgeTuru belgeTuru;

    /** Kontrol edilen belge (belge yoksa boş) */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "belge_id")
    private Belge belge;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private BelgeKontrolDurumu durum;
}
