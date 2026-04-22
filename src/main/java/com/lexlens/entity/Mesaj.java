package com.lexlens.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "mesajlar")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Mesaj {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "oturum_id", nullable = false)
    private SohbetOturumu oturum;

    @Column(name = "rol", nullable = false)
    @Enumerated(EnumType.STRING)
    private MesajRol rol;

    @Column(name = "icerik", nullable = false, columnDefinition = "TEXT")
    private String icerik;

    @Column(name = "model_adi")
    private String modelAdi;

    @Column(name = "olusturma_tarihi")
    private OffsetDateTime olusturmaTarihi;

    @PrePersist
    void prePersist() {
        this.olusturmaTarihi = OffsetDateTime.now();
    }

    public enum MesajRol {
        KULLANICI, ASISTAN
    }
}