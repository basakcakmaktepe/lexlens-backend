package com.lexlens.repository;

import com.lexlens.entity.TckChunk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface TckChunkRepository extends JpaRepository<TckChunk, UUID> {

    List<TckChunk> findByMaddeIdOrderByChunkNoAsc(UUID maddeId);

    long countByEmbeddingIsNull();
}