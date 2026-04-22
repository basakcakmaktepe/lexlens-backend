package com.lexlens.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tck_maddeler")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TckMadde {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "madde_no", nullable = false, unique = true)
    private Integer maddeNo;

    @Column(name = "madde_adi", length = 500)
    private String maddeAdi;

    @Column(name = "kisim", length = 200)
    private String kisim;

    @Column(name = "bolum", length = 200)
    private String bolum;

    @Column(name = "icerik", nullable = false, columnDefinition = "TEXT")
    private String icerik;

    @Column(name = "kaynak")
    private String kaynak;

    @Column(name = "aktif", nullable = false)
    private boolean aktif = true;

    @Column(name = "olusturma_tarihi")
    private OffsetDateTime olusturmaTarihi;

    @OneToMany(mappedBy = "madde", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<TckChunk> chunklar = new ArrayList<>();

    @PrePersist
    void prePersist() {
        this.olusturmaTarihi = OffsetDateTime.now();
        if (this.kaynak == null) this.kaynak = "TCK-5237";
    }
}