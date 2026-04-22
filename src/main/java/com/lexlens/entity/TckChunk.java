package com.lexlens.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "tck_chunklar")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TckChunk {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "madde_id", nullable = false)
    private TckMadde madde;

    @Column(name = "chunk_no", nullable = false)
    private Integer chunkNo;

    @Column(name = "icerik", nullable = false, columnDefinition = "TEXT")
    private String icerik;

    @Column(name = "token_sayisi")
    private Integer tokenSayisi;

    // Embedding şimdilik String olarak tutuyoruz
    // Ollama entegrasyonunda vector tipine geçeceğiz
    @Column(name = "embedding", columnDefinition = "TEXT")
    private String embedding;

    @Column(name = "olusturma_tarihi")
    private OffsetDateTime olusturmaTarihi;

    @PrePersist
    void prePersist() {
        this.olusturmaTarihi = OffsetDateTime.now();
    }
}