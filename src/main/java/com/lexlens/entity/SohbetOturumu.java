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
@Table(name = "sohbet_oturumlari")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SohbetOturumu {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kullanici_id", nullable = false)
    private Kullanici kullanici;

    @Column(name = "baslik")
    private String baslik;

    @Column(name = "aktif", nullable = false)
    private boolean aktif = true;

    @Column(name = "olusturma_tarihi")
    private OffsetDateTime olusturmaTarihi;

    @Column(name = "guncelleme_tarihi")
    private OffsetDateTime guncellemeTarihi;

    @OneToMany(mappedBy = "oturum", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @OrderBy("olusturmaTarihi ASC")
    @Builder.Default
    private List<Mesaj> mesajlar = new ArrayList<>();

    @PrePersist
    void prePersist() {
        this.olusturmaTarihi = OffsetDateTime.now();
        this.guncellemeTarihi = OffsetDateTime.now();
    }

    @PreUpdate
    void preUpdate() {
        this.guncellemeTarihi = OffsetDateTime.now();
    }
}