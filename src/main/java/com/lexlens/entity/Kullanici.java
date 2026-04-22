package com.lexlens.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "kullanicilar")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Kullanici {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "kullanici_adi", unique = true, nullable = false)
    private String kullaniciAdi;

    @Column(name = "sifre_hash", nullable = false)
    private String sifreHash;

    @Column(name = "ad_soyad")
    private String adSoyad;

    @Column(name = "rol", nullable = false)
    @Enumerated(EnumType.STRING)
    private Rol rol;

    @Column(name = "aktif", nullable = false)
    private boolean aktif = true;

    @Column(name = "olusturma_tarihi")
    private OffsetDateTime olusturmaTarihi;

    @PrePersist
    void prePersist() {
        this.olusturmaTarihi = OffsetDateTime.now();
        if (this.rol == null) this.rol = Rol.KULLANICI;
    }

    public enum Rol {
        ADMIN, KULLANICI
    }
}